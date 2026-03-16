<template>
  <el-dialog
    v-model="dialogVisible"
    title="图书条形码预览"
    width="800px"
    class="barcode-card-dialog"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-icon class="is-loading"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <!-- 条形码卡片内容 -->
    <div v-else-if="bookData" ref="cardRef" class="barcode-card">
      <div class="card-header">
        <h2>图书条形码</h2>
        <span class="book-id">ID: {{ bookData.book_id }}</span>
      </div>
      
      <div class="card-body">
        <!-- 左侧封面区域 -->
        <div class="cover-section">
          <img 
            :src="bookData.book_cover || '/default-book-cover.png'" 
            alt="图书封面"
            class="book-cover"
          />
        </div>

        <!-- 右侧信息区域 -->
        <div class="info-section">
          <div class="info-item">
            <span class="label">书名:</span>
            <span class="value">{{ bookData.title }}</span>
          </div>
          <div class="info-item">
            <span class="label">作者:</span>
            <span class="value">{{ bookData.author }}</span>
          </div>
          <div class="info-item">
            <span class="label">ISBN:</span>
            <span class="value">{{ bookData.isbn || '无' }}</span>
          </div>
          <div class="info-item">
            <span class="label">出版社:</span>
            <span class="value">{{ bookData.publisher }}</span>
          </div>
          <div class="info-item">
            <span class="label">出版日期:</span>
            <span class="value">{{ bookData.publish_date }}</span>
          </div>
        </div>
      </div>

      <!-- 条形码区域 -->
      <div class="barcode-section">
        <canvas 
          ref="barcodeCanvas" 
          class="barcode-canvas"
          role="img"
          aria-label="图书条形码"
        ></canvas>
        <p class="barcode-label">{{ barcodeContent }}</p>
      </div>
    </div>

    <!-- 错误提示 -->
    <div v-else-if="error" class="error-container">
      <el-icon><CircleClose /></el-icon>
      <p>{{ error }}</p>
    </div>

    <!-- 底部按钮 -->
    <template #footer>
      <span class="dialog-footer">
        <el-button 
          @click="handleClose"
          aria-label="关闭条形码预览对话框"
          title="关闭对话框"
        >
          关闭
        </el-button>
        <el-button 
          type="primary" 
          :loading="exporting"
          @click="handleExport"
          aria-label="导出条形码为PNG图片"
          title="将条形码导出为PNG图片文件"
        >
          {{ exporting ? '导出中...' : '打印条形码' }}
        </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { Loading, CircleClose } from '@element-plus/icons-vue';
import http from '@/axios';
import JsBarcode from 'jsbarcode';
import { exportToPng, generateBarcodeFilename } from '@/services/PngExportService.js';

// Props
const props = defineProps({
  visible: {
    type: Boolean,
    required: true
  },
  bookId: {
    type: Number,
    default: null
  }
});

// Emits
const emit = defineEmits(['update:visible', 'export-success', 'export-error']);

// 响应式数据
const dialogVisible = ref(false);
const loading = ref(false);
const exporting = ref(false);
const bookData = ref(null);
const barcodeContent = ref('');
const error = ref('');
const cardRef = ref(null);
const barcodeCanvas = ref(null);

// 监听visible变化
watch(() => props.visible, (newVal) => {
  dialogVisible.value = newVal;
  if (newVal && props.bookId) {
    loadBookData();
  }
});

// 监听dialogVisible变化
watch(dialogVisible, (newVal) => {
  emit('update:visible', newVal);
});

// 监听barcodeCanvas，当它存在时生成条形码
watch(barcodeCanvas, (canvas) => {
  console.log('barcodeCanvas watch触发, canvas:', canvas, 'content:', barcodeContent.value);
  if (canvas && barcodeContent.value) {
    generateBarcode();
  }
});

// 加载图书数据
async function loadBookData() {
  console.log('=== loadBookData 开始, bookId:', props.bookId);
  
  loading.value = true;
  error.value = '';
  bookData.value = null;
  barcodeContent.value = '';
  
  try {
    const response = await http.get(`/api/barcode/${props.bookId}`);
    console.log('API响应:', response.data);
    
    if (response.data.code === 200) {
      bookData.value = response.data.data.book_info;
      barcodeContent.value = response.data.data.barcode_content;
      console.log('数据设置成功');
    } else {
      error.value = response.data.msg || '获取图书信息失败';
      ElMessage.error(error.value);
    }
  } catch (err) {
    console.error('加载图书数据异常:', err);
    error.value = '加载失败: ' + (err.message || '未知错误');
    ElMessage.error(error.value);
  } finally {
    loading.value = false;
  }
}

// 生成条形码
function generateBarcode() {
  console.log('generateBarcode 被调用');
  try {
    if (!barcodeCanvas.value) {
      console.error('Canvas元素不存在');
      return;
    }
    
    if (!barcodeContent.value) {
      console.error('条形码内容为空');
      return;
    }
    
    console.log('开始生成条形码, content:', barcodeContent.value);
    
    JsBarcode(barcodeCanvas.value, barcodeContent.value, {
      format: 'CODE128',
      width: 2,
      height: 80,
      displayValue: true,
      fontSize: 14,
      margin: 10,
      background: '#FFFFFF',
      lineColor: '#000000'
    });
    
    console.log('条形码生成成功');
  } catch (err) {
    console.error('生成条形码失败:', err);
    ElMessage.error('生成条形码失败');
  }
}

// 导出为PNG
async function handleExport() {
  if (!cardRef.value || !bookData.value) {
    ElMessage.warning('没有可导出的内容');
    return;
  }
  
  exporting.value = true;
  
  try {
    const filename = generateBarcodeFilename(barcodeContent.value);
    await exportToPng(cardRef.value, filename);
    
    // 记录导出日志
    await logExport();
    
    ElMessage.success('条形码导出成功');
    emit('export-success');
  } catch (err) {
    console.error('导出失败:', err);
    ElMessage.error('导出失败: ' + (err.message || '未知错误'));
    emit('export-error', err);
  } finally {
    exporting.value = false;
  }
}

// 记录导出日志
async function logExport() {
  try {
    const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}');
    const operatorId = userInfo.user_id || 1;
    
    await http.post('/api/barcode/log-export', {
      book_id: props.bookId,
      operator_id: operatorId
    });
  } catch (err) {
    console.error('记录导出日志失败:', err);
  }
}

// 关闭对话框
function handleClose() {
  dialogVisible.value = false;
  bookData.value = null;
  barcodeContent.value = '';
  error.value = '';
}
</script>

<style scoped>
.barcode-card-dialog {
  .loading-container,
  .error-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 60px 20px;
    color: #909399;
  }
  
  .loading-container .el-icon {
    font-size: 48px;
    margin-bottom: 16px;
  }
  
  .error-container .el-icon {
    font-size: 48px;
    margin-bottom: 16px;
    color: #f56c6c;
  }
}

.barcode-card {
  background: #fff;
  border: 2px solid #67c23a;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 2px solid #67c23a;
  padding-bottom: 16px;
  margin-bottom: 24px;
}

.card-header h2 {
  margin: 0;
  font-size: 24px;
  color: #303133;
}

.book-id {
  font-size: 14px;
  color: #909399;
  font-weight: bold;
}

.card-body {
  display: flex;
  gap: 24px;
  margin-bottom: 24px;
}

.cover-section {
  flex-shrink: 0;
}

.book-cover {
  width: 120px;
  height: 160px;
  object-fit: cover;
  border: 2px solid #dcdfe6;
  border-radius: 4px;
}

.info-section {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.info-item {
  display: flex;
  align-items: flex-start;
}

.info-item .label {
  width: 100px;
  font-weight: bold;
  color: #606266;
  flex-shrink: 0;
}

.info-item .value {
  flex: 1;
  color: #303133;
  word-break: break-all;
}

.barcode-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  padding: 16px;
  background: #f5f7fa;
  border-radius: 4px;
}

.barcode-canvas {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background: #fff;
}

.barcode-label {
  margin: 0;
  font-size: 14px;
  color: #606266;
  font-weight: bold;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>
