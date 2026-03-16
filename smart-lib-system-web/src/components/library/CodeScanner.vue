<template>
  <div class="code-scanner-container">
    <!-- 扫描区域 -->
    <el-card class="scanner-card">
      <template #header>
        <div class="card-header">
          <el-icon><Scan /></el-icon>
          <span>扫码识别</span>
        </div>
      </template>

      <!-- 上传区域 -->
      <div 
        class="upload-area"
        :class="{ 'drag-over': isDragOver }"
        @drop.prevent="handleDrop"
        @dragover.prevent="handleDragOver"
        @dragleave.prevent="handleDragLeave"
      >
        <div v-if="!uploadedImage" class="upload-placeholder">
          <el-icon class="upload-icon"><Upload /></el-icon>
          <p class="upload-text">拖拽图片到此处,或点击选择文件</p>
          <p class="upload-hint">支持 PNG, JPG, JPEG, GIF, BMP 格式,最大 10MB</p>
          <p v-if="browserSupport.clipboard" class="upload-hint">也可以使用 Ctrl+V 粘贴图片</p>
          <el-button 
            type="primary" 
            @click="triggerFileSelect"
            aria-label="选择要扫描的图片文件"
            title="点击选择包含二维码或条形码的图片"
          >
            选择图片
          </el-button>
          <input 
            ref="fileInput" 
            type="file" 
            accept="image/*" 
            style="display: none"
            @change="handleFileSelect"
            aria-label="文件选择输入框"
          />
        </div>

        <!-- 图片预览 -->
        <div v-else class="image-preview">
          <img :src="uploadedImage" alt="上传的图片" />
          <div class="preview-actions">
            <el-button 
              type="danger" 
              @click="clearImage"
              aria-label="清除当前上传的图片"
              title="清除图片并重新上传"
            >
              清除图片
            </el-button>
            <el-button 
              type="primary" 
              @click="scanImage" 
              :loading="isScanning"
              aria-label="开始识别图片中的二维码或条形码"
              title="扫描图片中的二维码或条形码"
            >
              {{ isScanning ? '识别中...' : '开始识别' }}
            </el-button>
          </div>
        </div>
      </div>

      <!-- 扫描状态 -->
      <div v-if="isScanning" class="scanning-status">
        <el-icon class="is-loading"><Loading /></el-icon>
        <span>正在识别二维码或条形码...</span>
      </div>
    </el-card>

    <!-- 结果展示区域 -->
    <transition name="fade">
      <el-card v-if="scanResult" class="result-card">
        <template #header>
          <div class="card-header">
            <el-icon><Document /></el-icon>
            <span>识别结果</span>
          </div>
        </template>

        <!-- 学生借阅信息 -->
        <div v-if="scanResult.code_type === 'STUDENT_CODE' && borrowInfo" class="student-info">
          <div class="info-header">
            <img 
              :src="borrowInfo.student_info.photo || '/default-avatar.png'" 
              alt="学生照片"
              class="student-photo"
            />
            <div class="student-details">
              <h3>{{ borrowInfo.student_info.real_name }}</h3>
              <p>学号: {{ borrowInfo.student_info.student_no }}</p>
              <p>班级: {{ borrowInfo.student_info.classes }}</p>
            </div>
          </div>

          <el-divider />

          <div class="borrow-statistics">
            <el-statistic title="历史借阅" :value="borrowInfo.statistics.total_borrows" />
            <el-statistic title="当前借阅" :value="borrowInfo.statistics.current_borrows" />
            <el-statistic 
              title="逾期数量" 
              :value="borrowInfo.statistics.overdue_count"
              :value-style="{ color: borrowInfo.statistics.overdue_count > 0 ? '#f56c6c' : '#67c23a' }"
            />
            <el-statistic title="可借配额" :value="borrowInfo.statistics.available_quota" />
          </div>

          <el-divider />

          <div class="borrow-records">
            <h4>未归还图书</h4>
            <el-empty v-if="borrowInfo.borrow_records.length === 0" description="暂无未归还图书" />
            <el-table v-else :data="borrowInfo.borrow_records" style="width: 100%">
              <el-table-column prop="book_name" label="书名" width="200" />
              <el-table-column prop="borrow_time" label="借阅日期" width="180" />
              <el-table-column prop="due_time" label="应还日期" width="180">
                <template #default="{ row }">
                  <span :class="{ 'overdue-text': row.borrow_status === '2' }">
                    {{ row.due_time }}
                  </span>
                </template>
              </el-table-column>
              <el-table-column label="状态" width="100">
                <template #default="{ row }">
                  <el-tag :type="row.borrow_status === '2' ? 'danger' : 'success'">
                    {{ row.borrow_status === '2' ? '逾期' : '正常' }}
                  </el-tag>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>

        <!-- 图书借阅信息 -->
        <div v-else-if="scanResult.code_type === 'BOOK_CODE' && borrowInfo" class="book-info">
          <div class="info-header">
            <img 
              :src="borrowInfo.book_info.book_img || '/default-book-cover.png'" 
              alt="图书封面"
              class="book-cover"
            />
            <div class="book-details">
              <h3>{{ borrowInfo.book_info.book_name }}</h3>
              <p>作者: {{ borrowInfo.book_info.author }}</p>
              <p>ISBN: {{ borrowInfo.book_info.isbn || '无' }}</p>
              <p>出版社: {{ borrowInfo.book_info.publisher }}</p>
            </div>
          </div>

          <el-divider />

          <div class="borrow-statistics">
            <el-statistic title="历史借阅" :value="borrowInfo.statistics.total_borrows" />
            <el-statistic title="当前借阅" :value="borrowInfo.statistics.current_borrows" />
            <el-statistic 
              title="逾期数量" 
              :value="borrowInfo.statistics.overdue_count"
              :value-style="{ color: borrowInfo.statistics.overdue_count > 0 ? '#f56c6c' : '#67c23a' }"
            />
          </div>

          <el-divider />

          <div class="borrow-records">
            <h4>未归还借阅记录</h4>
            <el-empty v-if="borrowInfo.borrow_records.length === 0" description="当前可借阅" />
            <el-table v-else :data="borrowInfo.borrow_records" style="width: 100%">
              <el-table-column prop="user_name" label="借阅人" width="120" />
              <el-table-column prop="student_no" label="学号" width="150" />
              <el-table-column prop="borrow_time" label="借阅日期" width="180" />
              <el-table-column prop="due_time" label="应还日期" width="180">
                <template #default="{ row }">
                  <span :class="{ 'overdue-text': row.borrow_status === '2' }">
                    {{ row.due_time }}
                  </span>
                </template>
              </el-table-column>
              <el-table-column label="状态" width="100">
                <template #default="{ row }">
                  <el-tag :type="row.borrow_status === '2' ? 'danger' : 'success'">
                    {{ row.borrow_status === '2' ? '逾期' : '正常' }}
                  </el-tag>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </el-card>
    </transition>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { checkBrowserSupport, isFullySupported, getUnsupportedFeatures } from '@/services/BrowserCompatibility.js';
import { Scan, Upload, Loading, Document } from '@element-plus/icons-vue';
import http from '@/axios';
import { decode } from '@/services/CodeDecoder.js';
import { handleFileSelect as handleFileSelectUtil, handleDrop as handleDropUtil, handlePaste as handlePasteUtil } from '@/services/ImageUploadHandler.js';

// 响应式数据
const uploadedImage = ref(null);
const isScanning = ref(false);
const isDragOver = ref(false);
const scanResult = ref(null);
const borrowInfo = ref(null);
const fileInput = ref(null);
const browserSupport = ref(checkBrowserSupport());

// 触发文件选择
const triggerFileSelect = () => {
  fileInput.value?.click();
};

// 处理文件选择
const handleFileSelect = async (event) => {
  try {
    const dataUrl = await handleFileSelectUtil(event);
    if (dataUrl) {
      uploadedImage.value = dataUrl;
      // 自动开始扫描
      await scanImage();
    }
  } catch (error) {
    ElMessage.error(error.message || '图片上传失败');
  }
};

// 处理拖拽
const handleDragOver = () => {
  isDragOver.value = true;
};

const handleDragLeave = () => {
  isDragOver.value = false;
};

const handleDrop = async (event) => {
  isDragOver.value = false;
  try {
    const dataUrl = await handleDropUtil(event);
    if (dataUrl) {
      uploadedImage.value = dataUrl;
      // 自动开始扫描
      await scanImage();
    }
  } catch (error) {
    ElMessage.error(error.message || '图片上传失败');
  }
};

// 处理粘贴
const handlePaste = async (event) => {
  try {
    const dataUrl = await handlePasteUtil(event);
    if (dataUrl) {
      uploadedImage.value = dataUrl;
      ElMessage.success('图片粘贴成功');
      // 自动开始扫描
      await scanImage();
    }
  } catch (error) {
    ElMessage.error(error.message || '粘贴失败: ' + error.message);
  }
};

// 清除图片
const clearImage = () => {
  uploadedImage.value = null;
  scanResult.value = null;
  borrowInfo.value = null;
};

// 扫描图片
const scanImage = async () => {
  if (!uploadedImage.value) {
    ElMessage.warning('请先上传图片');
    return;
  }

  isScanning.value = true;
  scanResult.value = null;
  borrowInfo.value = null;

  try {
    // 1. 解码图片
    const decodeResult = await decode(uploadedImage.value, 3000);
    
    if (!decodeResult.success) {
      // 解码失败，提示用户
      ElMessage.error(decodeResult.error || '无法识别二维码或条形码');
      ElMessage.info('提示：当前仅支持二维码识别，如需识别条形码，请使用摄像头扫描功能');
      return; // 直接返回，不继续执行
    }

    console.log('解码成功:', decodeResult.content);

    // 2. 判断码类型
    const typeResponse = await http.post('/api/code-scan/detect-type', {
      content: decodeResult.content
    });

    console.log('码类型检测响应:', typeResponse);

    if (typeResponse.code !== 200) {
      throw new Error(typeResponse.msg || '识别码类型失败');
    }

    scanResult.value = typeResponse.data;

    // 3. 根据类型获取借阅信息
    if (scanResult.value.code_type === 'STUDENT_CODE') {
      await fetchStudentBorrowInfo(scanResult.value.entity_id);
    } else if (scanResult.value.code_type === 'BOOK_CODE') {
      await fetchBookBorrowInfo(scanResult.value.entity_id);
    } else {
      throw new Error('无法识别的码类型');
    }

    // 4. 记录扫描日志
    await logScan(decodeResult.content, scanResult.value.code_type);

    ElMessage.success('识别成功');
  } catch (error) {
    console.error('扫描失败:', error);
    ElMessage.error(error.message || '扫描失败');
  } finally {
    isScanning.value = false;
  }
};

// 获取学生借阅信息
const fetchStudentBorrowInfo = async (studentId) => {
  try {
    const response = await http.get(`/api/code-scan/student-borrows/${studentId}`);
    console.log('学生借阅信息完整响应:', response);
    console.log('response.code:', response.code);
    console.log('response.data:', response.data);
    
    if (response.code === 200) {
      borrowInfo.value = response.data;
    } else {
      throw new Error(response.msg || '获取学生借阅信息失败');
    }
  } catch (error) {
    console.error('获取学生借阅信息失败:', error);
    console.error('错误详情:', error.response || error);
    throw error;
  }
};

// 获取图书借阅信息
const fetchBookBorrowInfo = async (bookId) => {
  try {
    const response = await http.get(`/api/code-scan/book-borrows/${bookId}`);
    console.log('图书借阅信息完整响应:', response);
    console.log('response.code:', response.code);
    console.log('response.data:', response.data);
    
    if (response.code === 200) {
      borrowInfo.value = response.data;
    } else {
      throw new Error(response.msg || '获取图书借阅信息失败');
    }
  } catch (error) {
    console.error('获取图书借阅信息失败:', error);
    console.error('错误详情:', error.response || error);
    throw error;
  }
};

// 记录扫描日志
const logScan = async (content, codeType) => {
  try {
    // 获取当前登录用户ID
    const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}');
    const operatorId = userInfo.user_id || 1;

    await http.post('/api/code-scan/log-scan', {
      scan_content: content,
      code_type: codeType,
      operator_id: operatorId
    });
  } catch (error) {
    console.error('记录扫描日志失败:', error);
    // 不影响主流程
  }
};

// 组件挂载时监听粘贴事件
onMounted(() => {
  // 检查浏览器兼容性
  if (!isFullySupported()) {
    const unsupported = getUnsupportedFeatures();
    ElMessageBox.alert(
      `您的浏览器不支持以下功能: ${unsupported.join(', ')}。建议使用最新版本的Chrome、Firefox、Edge或Safari浏览器。`,
      '浏览器兼容性提示',
      {
        confirmButtonText: '我知道了',
        type: 'warning'
      }
    );
  }
  
  document.addEventListener('paste', handlePaste);
});

// 组件卸载时移除监听
onUnmounted(() => {
  document.removeEventListener('paste', handlePaste);
});
</script>

<style scoped>
.code-scanner-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.scanner-card,
.result-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: 600;
}

.upload-area {
  min-height: 400px;
  border: 2px dashed var(--el-border-color);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s;
  background-color: var(--el-fill-color-lighter);
}

.upload-area.drag-over {
  border-color: var(--el-color-primary);
  background-color: var(--el-color-primary-light-9);
}

.upload-placeholder {
  text-align: center;
  padding: 40px;
}

.upload-icon {
  font-size: 64px;
  color: var(--el-text-color-secondary);
  margin-bottom: 16px;
}

.upload-text {
  font-size: 16px;
  color: var(--el-text-color-primary);
  margin-bottom: 8px;
}

.upload-hint {
  font-size: 14px;
  color: var(--el-text-color-secondary);
  margin-bottom: 8px;
}

.image-preview {
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
}

.image-preview img {
  max-width: 100%;
  max-height: 500px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.preview-actions {
  display: flex;
  gap: 12px;
}

.scanning-status {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 16px;
  color: var(--el-color-primary);
  font-size: 16px;
}

.scanning-status .el-icon {
  font-size: 24px;
}

.info-header {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.student-photo,
.book-cover {
  width: 120px;
  height: 160px;
  object-fit: cover;
  border-radius: 8px;
  border: 2px solid var(--el-border-color);
}

.student-details,
.book-details {
  flex: 1;
}

.student-details h3,
.book-details h3 {
  margin: 0 0 12px 0;
  font-size: 24px;
  color: var(--el-text-color-primary);
}

.student-details p,
.book-details p {
  margin: 8px 0;
  font-size: 14px;
  color: var(--el-text-color-regular);
}

.borrow-statistics {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 20px;
  margin: 20px 0;
}

.borrow-records h4 {
  margin: 0 0 16px 0;
  font-size: 16px;
  color: var(--el-text-color-primary);
}

.overdue-text {
  color: var(--el-color-danger);
  font-weight: bold;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
