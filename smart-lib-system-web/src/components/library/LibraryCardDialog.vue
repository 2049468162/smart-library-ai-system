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

    <div v-else-if="studentData" ref="cardRef" class="library-card">
      <div class="card-header">
        <h2>图书馆借阅证</h2>
        <span class="card-no">No.{{ studentData.studentno }}</span>
      </div>
      
      <div class="card-body">
        <div class="photo-section">
          <img 
            :src="studentData.student_img || '/default-avatar.png'" 
            alt="学生照片"
            class="student-photo"
          />
        </div>

        <div class="info-section">
          <div class="info-item">
            <span class="label">姓名:</span>
            <span class="value">{{ studentData.real_name }}</span>
          </div>
          <div class="info-item">
            <span class="label">学号:</span>
            <span class="value">{{ studentData.studentno }}</span>
          </div>
          <div class="info-item">
            <span class="label">班级:</span>
            <span class="value">{{ studentData.classes }}</span>
          </div>
          <div class="info-item">
            <span class="label">入学年份:</span>
            <span class="value">{{ studentData.Yearofadmission }}</span>
          </div>
        </div>

        <div class="qrcode-section">
          <canvas ref="qrcodeCanvas" class="qrcode-canvas"></canvas>
          <p class="qrcode-label">扫码查询</p>
        </div>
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
import QRCode from 'qrcode';
import html2canvas from 'html2canvas';

const props = defineProps({
  visible: Boolean,
  studentId: Number
});

const emit = defineEmits(['update:visible']);

const dialogVisible = ref(false);
const loading = ref(false);
const exporting = ref(false);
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
  if (canvas && qrCodeContent.value) {
    try {
      await QRCode.toCanvas(canvas, qrCodeContent.value, {
        errorCorrectionLevel: 'M',
        width: 150,
        margin: 1
      });
    } catch (err) {
      console.error('[ERROR] 二维码生成失败:', err);
    }
  }
});

async function loadData() {
  loading.value = true;
  error.value = '';
  studentData.value = null;
  qrCodeContent.value = '';
  
  try {
    const response = await http.get(`/api/library-card/${props.studentId}`);
    
    if (response.data && response.data.student_info) {
      studentData.value = response.data.student_info;
      qrCodeContent.value = response.data.qr_code_content;
    } else {
      error.value = '获取学生信息失败';
    }
  } catch (err) {
    error.value = '加载失败: ' + err.message;
  } finally {
    loading.value = false;
  }
}

async function handleExport() {
  if (!cardRef.value || !studentData.value) {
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
    link.download = `LibraryCard_${studentData.value.studentno}_${timestamp}.png`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
    
    // 记录导出日志
    await logExport();
    
    ElMessage.success('借阅证导出成功');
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
    await http.post('/api/library-card/log-export', {
      student_id: props.studentId,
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
.library-card {
  background: #fff;
  border: 2px solid #409eff;
  border-radius: 8px;
  padding: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 2px solid #409eff;
  padding-bottom: 16px;
  margin-bottom: 24px;
}

.card-header h2 {
  margin: 0;
  font-size: 24px;
  color: #303133;
}

.card-no {
  font-size: 14px;
  color: #909399;
  font-weight: bold;
}

.card-body {
  display: flex;
  gap: 24px;
}

.photo-section {
  flex-shrink: 0;
}

.student-photo {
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
  gap: 16px;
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

.qrcode-section {
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.qrcode-canvas {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.qrcode-label {
  margin: 0;
  font-size: 12px;
  color: #909399;
}
</style>
