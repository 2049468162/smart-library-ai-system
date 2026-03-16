<template>
  <el-dialog
    v-model="dialogVisible"
    title="借阅证预览"
    width="800px"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div v-if="loading" style="text-align: center; padding: 40px;">
      <el-icon class="is-loading" style="font-size: 48px;"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <div v-else-if="studentData" ref="cardRef" style="padding: 20px;">
      <h3>{{ studentData.real_name }}</h3>
      <p>学号: {{ studentData.studentno }}</p>
      <p>班级: {{ studentData.classes }}</p>
      <p>入学年份: {{ studentData.Yearofadmission }}</p>
      
      <div style="margin-top: 20px; text-align: center;">
        <canvas ref="qrcodeCanvas"></canvas>
        <p>扫码查询</p>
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
import QRCode from 'qrcode';

const props = defineProps({
  visible: Boolean,
  studentId: Number
});

const emit = defineEmits(['update:visible']);

const dialogVisible = ref(false);
const loading = ref(false);
const studentData = ref(null);
const qrCodeContent = ref('');
const error = ref('');
const cardRef = ref(null);
const qrcodeCanvas = ref(null);

watch(() => props.visible, (val) => {
  dialogVisible.value = val;
  if (val && props.studentId) {
    loadData();
  }
});

watch(dialogVisible, (val) => {
  emit('update:visible', val);
});

watch(qrcodeCanvas, async (canvas) => {
  console.log('[WATCH] qrcodeCanvas changed:', canvas, 'content:', qrCodeContent.value);
  if (canvas && qrCodeContent.value) {
    try {
      await QRCode.toCanvas(canvas, qrCodeContent.value, {
        errorCorrectionLevel: 'M',
        width: 150,
        margin: 1
      });
      console.log('[SUCCESS] 二维码生成成功');
    } catch (err) {
      console.error('[ERROR] 二维码生成失败:', err);
    }
  }
});

async function loadData() {
  console.log('[START] loadData, studentId:', props.studentId);
  loading.value = true;
  error.value = '';
  studentData.value = null;
  qrCodeContent.value = '';
  
  try {
    const response = await http.get(`/api/library-card/${props.studentId}`);
    console.log('[RESPONSE] 完整响应:', response);
    console.log('[RESPONSE] response.data:', response.data);
    
    if (response.data && response.data.code === 200) {
      studentData.value = response.data.data.student_info;
      qrCodeContent.value = response.data.data.qr_code_content;
      console.log('[SUCCESS] 数据加载成功');
      console.log('[DATA] studentData:', studentData.value);
      console.log('[DATA] qrCodeContent:', qrCodeContent.value);
    } else {
      error.value = '获取学生信息失败';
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
