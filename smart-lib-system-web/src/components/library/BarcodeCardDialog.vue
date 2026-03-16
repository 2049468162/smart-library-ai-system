<template>
  <el-dialog
    v-model="dialogVisible"
    title="图书条形码预览"
    width="800px"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div v-if="loading" style="text-align: center; padding: 40px;">
      <el-icon class="is-loading" style="font-size: 48px;"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <div v-else-if="bookData" ref="cardRef" class="barcode-card">
      <div class="card-header">
        <h2>图书条形码</h2>
        <span class="book-id">ID: {{ bookData.book_id }}</span>
      </div>
      
      <div class="card-body">
        <div class="cover-section">
          <img 
            :src="bookData.book_cover || '/default-book-cover.png'" 
            alt="图书封面"
            class="book-cover"
          />
        </div>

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

      <div class="barcode-section">
        <canvas ref="barcodeCanvas" class="barcode-canvas"></canvas>
        <p class="barcode-label">{{ barcodeContent }}</p>
      </div>
    </div>

    <div v-else-if="error" style="text-align: center; padding: 40px; color: red;">
      <p>{{ error }}</p>
    </div>

    <template #footer>
      <el-button @click="handleClose">关闭</el-button>
      <el-button type="primary" :loading="exporting" @click="handleExport">
        {{ exporting ? '导出中...' : '导出' }}
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, watch } from 'vue';
import { ElMessage } from 'element-plus';
import { Loading } from '@element-plus/icons-vue';
import http from '@/axios';
import JsBarcode from 'jsbarcode';
import html2canvas from 'html2canvas';

const props = defineProps({
  visible: Boolean,
  bookId: Number
});

const emit = defineEmits(['update:visible']);

const dialogVisible = ref(false);
const loading = ref(false);
const exporting = ref(false);
const bookData = ref(null);
const barcodeContent = ref('');
const error = ref('');
const cardRef = ref(null);
const barcodeCanvas = ref(null);

watch(() => props.visible, (val) => {
  dialogVisible.value = val;
  if (val && props.bookId) {
    loadData();
  }
});

watch(dialogVisible, (val) => {
  emit('update:visible', val);
});

watch(barcodeCanvas, (canvas) => {
  if (canvas && barcodeContent.value) {
    try {
      JsBarcode(canvas, barcodeContent.value, {
        format: 'CODE128',
        width: 2,
        height: 80,
        displayValue: true,
        fontSize: 14,
        margin: 10
      });
    } catch (err) {
      console.error('[ERROR] 条形码生成失败:', err);
    }
  }
});

async function loadData() {
  loading.value = true;
  error.value = '';
  bookData.value = null;
  barcodeContent.value = '';
  
  try {
    const response = await http.get(`/api/barcode/${props.bookId}`);
    
    if (response.data && response.data.book_info) {
      bookData.value = response.data.book_info;
      barcodeContent.value = response.data.barcode_content;
    } else {
      error.value = '获取图书信息失败';
    }
  } catch (err) {
    error.value = '加载失败: ' + err.message;
  } finally {
    loading.value = false;
  }
}

async function handleExport() {
  if (!cardRef.value || !bookData.value) {
    ElMessage.warning('没有可导出的内容');
    return;
  }
  
  exporting.value = true;
  
  try {
    const canvas = await html2canvas(cardRef.value, {
      scale: 3,
      useCORS: true,
      backgroundColor: '#ffffff'
    });
    
    const blob = await new Promise((resolve) => {
      canvas.toBlob(resolve, 'image/png');
    });
    
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    const timestamp = new Date().getTime();
    link.href = url;
    link.download = `Barcode_${barcodeContent.value}_${timestamp}.png`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
    
    // 记录导出日志
    await logExport();
    
    ElMessage.success('条形码导出成功');
  } catch (err) {
    console.error('导出失败:', err);
    ElMessage.error('导出失败');
  } finally {
    exporting.value = false;
  }
}

async function logExport() {
  try {
    const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}');
    await http.post('/api/barcode/log-export', {
      book_id: props.bookId,
      operator_id: userInfo.user_id || 1
    });
  } catch (err) {
    console.error('记录导出日志失败:', err);
  }
}

function handleClose() {
  dialogVisible.value = false;
}
</script>

<style scoped>
.barcode-card {
  background: #fff;
  border: 2px solid #67c23a;
  border-radius: 8px;
  padding: 24px;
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
}

.info-item .label {
  width: 100px;
  font-weight: bold;
  color: #606266;
}

.info-item .value {
  flex: 1;
  color: #303133;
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
</style>
