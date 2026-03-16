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

    <div v-else-if="bookData" ref="cardRef" style="padding: 20px;">
      <h3>{{ bookData.title }}</h3>
      <p>作者: {{ bookData.author }}</p>
      <p>ISBN: {{ bookData.isbn }}</p>
      <p>出版社: {{ bookData.publisher }}</p>
      
      <div style="margin-top: 20px; text-align: center;">
        <canvas ref="barcodeCanvas"></canvas>
        <p>{{ barcodeContent }}</p>
      </div>
    </div>

    <div v-else-if="error" style="text-align: center; padding: 40px; color: red;">
      <p>{{ error }}</p>
    </div>

    <template #footer>
      <el-button @click="handleClose">关闭</el-button>
      <el-button type="primary" @click="handleExport">导出</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, watch } from 'vue';
import { ElMessage } from 'element-plus';
import { Loading } from '@element-plus/icons-vue';
import http from '@/axios';
import JsBarcode from 'jsbarcode';

const props = defineProps({
  visible: Boolean,
  bookId: Number
});

const emit = defineEmits(['update:visible']);

const dialogVisible = ref(false);
const loading = ref(false);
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
  console.log('[WATCH] barcodeCanvas changed:', canvas, 'content:', barcodeContent.value);
  if (canvas && barcodeContent.value) {
    try {
      JsBarcode(canvas, barcodeContent.value, {
        format: 'CODE128',
        width: 2,
        height: 80,
        displayValue: true
      });
      console.log('[SUCCESS] 条形码生成成功');
    } catch (err) {
      console.error('[ERROR] 条形码生成失败:', err);
    }
  }
});

async function loadData() {
  console.log('[START] loadData, bookId:', props.bookId);
  loading.value = true;
  error.value = '';
  bookData.value = null;
  barcodeContent.value = '';
  
  try {
    const response = await http.get(`/api/barcode/${props.bookId}`);
    console.log('[RESPONSE] 完整响应:', response);
    console.log('[RESPONSE] response.data:', response.data);
    
    if (response.data && response.data.code === 200) {
      bookData.value = response.data.data.book_info;
      barcodeContent.value = response.data.data.barcode_content;
      console.log('[SUCCESS] 数据加载成功');
      console.log('[DATA] bookData:', bookData.value);
      console.log('[DATA] barcodeContent:', barcodeContent.value);
    } else {
      error.value = '获取图书信息失败';
      console.error('[ERROR] API返回错误:', response.data);
    }
  } catch (err) {
    error.value = '加载失败: ' + err.message;
    console.error('[ERROR] 请求异常:', err);
  } finally {
    loading.value = false;
    console.log('[END] loadData完成');
  }
}

function handleClose() {
  dialogVisible.value = false;
}

function handleExport() {
  ElMessage.info('导出功能');
}
</script>
