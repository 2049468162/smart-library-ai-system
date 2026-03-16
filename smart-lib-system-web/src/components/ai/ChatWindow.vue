<template>
  <div class="chat-container">
    <div class="chat-messages" ref="messageContainer">
      <div
        v-for="(msg, index) in messages"
        :key="index"
        :class="['message', msg.type]"
      >
        <template v-if="msg.type === 'ai'">
          <!-- 只在最后一条消息且正在加载且没有内容时显示加载动画 -->
          <template
            v-if="loading && index === messages.length - 1 && !msg.content"
          >
            <div class="loading-container">
              <div class="loading-dots">
                <span></span>
                <span></span>
                <span></span>
              </div>
              <p class="loading-text">正在思考...</p>
            </div>
          </template>
          <!-- 有内容就显示AI头像和回答 -->
          <template v-else>
            <div class="avatar">
              <svg
                t="1772961625382"
                class="icon"
                viewBox="0 0 1024 1024"
                version="1.1"
                xmlns="http://www.w3.org/2000/svg"
                width="30"
                height="30"
              >
                <path
                  d="M511.698154 512.301846m-511.698154 0a511.698154 511.698154 0 1 0 1023.396307 0 511.698154 511.698154 0 1 0-1023.396307 0Z"
                  fill="#056AFF"
                ></path>
                <path
                  d="M300.344568 629.102512C254.453031 629.102512 216.915522 617.939705 216.915522 554.01637 216.915522 490.554675 254.453031 478.930228 300.344568 478.930228v150.172284z"
                  fill="#FFFCFD"
                ></path>
                <path
                  d="M778.615484 588.505938c0 93.496152-76.281958 169.972778-169.538947 169.972778h-192.498621C323.337614 758.473154 247.027846 681.996527 247.027846 588.500376v-48.611325C247.027846 446.398461 323.337614 369.916273 416.577916 369.916273h192.498621c93.256989 0 169.538947 76.482188 169.538947 169.972778v48.611325z"
                  fill="#FFFCFD"
                ></path>
                <path
                  d="M421.03859 673.598003C363.683901 673.598003 317.030378 626.193619 317.030378 567.921211s46.653523-105.676793 104.008212-105.676793h192.454125C670.83628 462.244418 717.489802 509.648803 717.489802 567.921211s-46.653523 105.676793-103.997087 105.676792H421.03859z"
                  fill="#D2EAFF"
                ></path>
                <path
                  d="M439.39298 439.996672c0-48.950603 11.146121-88.990983 75.086142-88.990983C577.924131 351.005689 589.565264 391.04607 589.565264 439.996672H439.39298zM545.069772 256.452769a33.371619 33.371619 0 1 0-66.732113 0.011124A33.371619 33.371619 0 0 0 545.069772 256.452769"
                  fill="#FFFCFD"
                ></path>
                <path
                  d="M535.024915 261.430703c0-17.597967-14.683512-31.842086-32.754244-31.842087-4.549664 0-8.882413 0.901034-12.820263 2.52512A33.182513 33.182513 0 0 1 512.321091 223.081151C530.38626 223.081151 545.069772 237.32527 545.069772 254.923237c0 13.198475-8.253914 24.505892-19.995161 29.339215a31.297016 31.297016 0 0 0 9.950304-22.831749"
                  fill="#D2EAFF"
                ></path>
                <path
                  d="M506.136217 362.129562h22.247746V278.700515h-22.247746z"
                  fill="#FFFCFD"
                ></path>
                <path
                  d="M609.588235 373.253435h-38.388485c77.794805 0 171.73035 76.63236 171.73035 170.306494v48.722563C742.9301 685.951064 660.318658 762.588987 567.317518 762.588987h42.270717C702.594937 762.588987 778.671103 685.956626 778.671103 592.282492v-48.722563C778.671103 449.891357 702.594937 373.253435 609.588235 373.253435"
                  fill="#D2EAFF"
                ></path>
                <path
                  d="M753.291987 478.930228c33.994556 4.672027 58.750735 21.691552 58.750735 72.700071 0 48.277608-22.503595 66.209292-54.062022 71.904714-5.734356 1.040082-10.017048-145.3334-4.688713-144.604785"
                  fill="#D2EAFF"
                ></path>
                <path
                  d="M578.441391 562.359274c0-15.373192 12.475423-27.809682 27.809682-27.809682 15.373192 0 27.809682 12.43649 27.809683 27.809682a27.809682 27.809682 0 0 1-55.619365 0M394.897488 562.359274c0-15.373192 12.43649-27.809682 27.809682-27.809682s27.809682 12.43649 27.809683 27.809682-12.43649 27.809682-27.809683 27.809683-27.809682-12.43649-27.809682-27.809683"
                  fill="#0084FF"
                ></path>
                <path
                  d="M581.111121 719.172511c-2.75872-7.20827-9.488664-12.314127-17.353242-12.314128-10.306268 0-18.688106 8.754488-18.688107 19.522397 0 10.767909 8.381838 19.522397 18.688107 19.522397 8.721116 0 16.051749-6.284988 18.092979-14.750255 71.988144-6.26274 104.186194-16.25754 137.046114-42.53769 0 0 11.457589-14.321986 9.488664-31.703038 0 25.551536-78.846011 67.41067-147.280077 62.260317"
                  fill="#D2EAFF"
                ></path>
              </svg>
            </div>
            <!-- AI回答 -->
            <div class="message-content">
              <p class="ai-answer" v-html="msg.content"></p>
              <span class="time">{{ msg.time }}</span>              
            </div>
          </template>
        </template>
        <template v-else>
          <!-- 用户回答 -->
          <div class="message-content">
            <!-- 显示图片（如果有） -->
            <img v-if="msg.image" :src="msg.image" class="message-image" alt="用户上传的图片" />
            <p v-html="msg.content"></p>
            <span class="time">{{ msg.time }}</span>
          </div>
          <!-- 用户头像 -->
          <div class="avatar">
            <svg
              data-v-d2e47025=""
              xmlns="http://www.w3.org/2000/svg"
              viewBox="0 0 1024 1024"
            >
              <path
                fill="currentColor"
                d="M628.736 528.896A416 416 0 0 1 928 928H96a415.872 415.872 0 0 1 299.264-399.104L512 704zM720 304a208 208 0 1 1-416 0 208 208 0 0 1 416 0"
              ></path>
            </svg>
          </div>
        </template>
      </div>
    </div>
    <div class="input-area">
      <!-- 图像预览区域 -->
      <div v-if="selectedImage" class="image-preview">
        <img :src="selectedImage" alt="预览图" />
        <button class="remove-image" @click="removeImage">×</button>
      </div>
      
      <div class="input-controls">
        <el-input
          v-model="userInput"
          type="textarea"
          :rows="3"
          placeholder="请输入您的问题..."
          @keydown.enter.exact.prevent="sendMessage"
          @keydown.shift.enter.exact.prevent="handleShiftEnter"
          :disabled="loading"
        />
        
        <div class="action-buttons">
          <!-- 图像上传按钮 -->
          <el-button
            class="icon-btn"
            @click="triggerImageUpload"
            :disabled="loading"
            title="上传图片"
          >
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" class="icon">
              <path fill="currentColor" d="M21 19V5c0-1.1-.9-2-2-2H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2zM8.5 13.5l2.5 3.01L14.5 12l4.5 6H5l3.5-4.5z"/>
            </svg>
          </el-button>
          <input
            ref="imageInput"
            type="file"
            accept="image/*"
            style="display: none"
            @change="handleImageUpload"
          />
          
          <!-- 语音输入按钮 -->
          <el-button
            :class="['icon-btn', { recording: isRecording }]"
            @click="toggleVoiceInput"
            :disabled="loading || !browserSupported || permissionState === 'denied'"
            :title="getVoiceButtonTitle()"
          >
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" class="icon">
              <path fill="currentColor" d="M12 14c1.66 0 3-1.34 3-3V5c0-1.66-1.34-3-3-3S9 3.34 9 5v6c0 1.66 1.34 3 3 3z"/>
              <path fill="currentColor" d="M17 11c0 2.76-2.24 5-5 5s-5-2.24-5-5H5c0 3.53 2.61 6.43 6 6.92V21h2v-3.08c3.39-.49 6-3.39 6-6.92h-2z"/>
            </svg>
          </el-button>
          
          <!-- 发送/停止按钮 -->
          <el-button
            v-if="!loading"
            type="primary"
            class="send-btn"
            @click="sendMessage"
          >
            <svg
              xmlns="http://www.w3.org/2000/svg"
              viewBox="0 0 24 24"
              class="send-icon"
            >
              <path
                fill="currentColor"
                d="M2.01 21L23 12L2.01 3L2 10L17 12L2 14L2.01 21Z"
              />
            </svg>
          </el-button>
          <el-button v-else type="danger" class="stop-btn" @click="stopOutput">
            <svg
              xmlns="http://www.w3.org/2000/svg"
              viewBox="0 0 24 24"
              class="stop-icon"
            >
              <path fill="currentColor" d="M6 6h12v12H6z" />
            </svg>
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from "vue";
import { chatWithAI, chatWithAIStream } from "@/api/index";
import { ElMessage, ElMessageBox } from 'element-plus';

const messages = ref([]);
const userInput = ref("");
const messageContainer = ref(null);
const loading = ref(false);
const chatContext = ref([]);
const selectedImage = ref(null);
const imageInput = ref(null);
const isRecording = ref(false);
const useStream = ref(true); // 默认启用流式输出
const permissionState = ref('prompt'); // 麦克风权限状态：'prompt', 'granted', 'denied'
const browserSupported = ref(true); // 浏览器是否支持 Web Speech API
const hasShownGuide = ref(false); // 是否已显示过权限引导
let recognition = null;
let currentEventSource = null;

// 获取当前用户ID（从localStorage或其他地方获取）
const getCurrentUserId = () => {
  // 从localStorage获取用户信息
  const userStr = localStorage.getItem('user');
  if (userStr) {
    try {
      const user = JSON.parse(userStr);
      return user.adminId || user.id || 1001;
    } catch (e) {
      console.error('解析用户信息失败:', e);
      return 1001;
    }
  }
  return 1001;
};

// 获取浏览器类型
const getBrowserType = () => {
  const userAgent = navigator.userAgent.toLowerCase();
  
  if (userAgent.indexOf('edg') > -1) {
    return 'Edge';
  } else if (userAgent.indexOf('chrome') > -1 && userAgent.indexOf('edg') === -1) {
    return 'Chrome';
  } else if (userAgent.indexOf('safari') > -1 && userAgent.indexOf('chrome') === -1) {
    return 'Safari';
  } else if (userAgent.indexOf('firefox') > -1) {
    return 'Firefox';
  } else if (userAgent.indexOf('opera') > -1 || userAgent.indexOf('opr') > -1) {
    return 'Opera';
  } else {
    return 'Unknown';
  }
};

// 根据浏览器类型获取权限设置指引文本
const getPermissionGuideText = () => {
  const browserType = getBrowserType();
  
  const guides = {
    'Chrome': `
      <div style="text-align: left;">
        <p><strong>Chrome 浏览器麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击地址栏左侧的锁形图标或信息图标</li>
          <li>在弹出菜单中找到"麦克风"选项</li>
          <li>将麦克风权限设置为"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
        <p style="margin-top: 10px;">或者通过设置页面：</p>
        <ol>
          <li>点击浏览器右上角的三个点 ⋮</li>
          <li>选择"设置" → "隐私和安全" → "网站设置"</li>
          <li>找到"麦克风"选项</li>
          <li>在"允许"列表中添加本网站</li>
        </ol>
      </div>
    `,
    'Edge': `
      <div style="text-align: left;">
        <p><strong>Edge 浏览器麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击地址栏左侧的锁形图标</li>
          <li>在弹出菜单中找到"麦克风"选项</li>
          <li>将麦克风权限设置为"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
        <p style="margin-top: 10px;">或者通过设置页面：</p>
        <ol>
          <li>点击浏览器右上角的三个点 ⋯</li>
          <li>选择"设置" → "Cookie 和网站权限"</li>
          <li>找到"麦克风"选项</li>
          <li>在"允许"列表中添加本网站</li>
        </ol>
      </div>
    `,
    'Safari': `
      <div style="text-align: left;">
        <p><strong>Safari 浏览器麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击菜单栏中的"Safari" → "设置"（或"偏好设置"）</li>
          <li>选择"网站"标签页</li>
          <li>在左侧列表中找到"麦克风"</li>
          <li>在右侧找到本网站，将权限设置为"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
        <p style="margin-top: 10px; color: #e6a23c;">注意：Safari 的语音识别支持可能有限，建议使用 Chrome 或 Edge 浏览器以获得最佳体验。</p>
      </div>
    `,
    'Firefox': `
      <div style="text-align: left;">
        <p><strong>Firefox 浏览器麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击地址栏左侧的锁形图标或信息图标</li>
          <li>点击"连接安全"旁边的箭头</li>
          <li>点击"更多信息"</li>
          <li>在弹出的窗口中选择"权限"标签页</li>
          <li>找到"使用麦克风"，取消勾选"使用默认设置"</li>
          <li>选择"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
        <p style="margin-top: 10px; color: #e6a23c;">注意：Firefox 对 Web Speech API 的支持可能有限，建议使用 Chrome 或 Edge 浏览器以获得最佳体验。</p>
      </div>
    `,
    'Opera': `
      <div style="text-align: left;">
        <p><strong>Opera 浏览器麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击地址栏左侧的锁形图标</li>
          <li>在弹出菜单中找到"麦克风"选项</li>
          <li>将麦克风权限设置为"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
      </div>
    `,
    'Unknown': `
      <div style="text-align: left;">
        <p><strong>麦克风权限设置步骤：</strong></p>
        <ol>
          <li>点击地址栏左侧的锁形图标或信息图标</li>
          <li>在弹出菜单中找到"麦克风"或"权限"选项</li>
          <li>将麦克风权限设置为"允许"</li>
          <li>刷新页面后重试</li>
        </ol>
        <p style="margin-top: 10px; color: #e6a23c;">建议使用 Chrome 或 Edge 浏览器以获得最佳语音识别体验。</p>
      </div>
    `
  };
  
  return guides[browserType] || guides['Unknown'];
};

// 初始化语音识别
const initSpeechRecognition = () => {
  // 检测浏览器是否支持 Web Speech API
  if ('webkitSpeechRecognition' in window || 'SpeechRecognition' in window) {
    browserSupported.value = true;
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    recognition = new SpeechRecognition();
    recognition.lang = 'zh-CN';
    recognition.continuous = false;
    recognition.interimResults = false;
    
    recognition.onresult = (event) => {
      const transcript = event.results[0][0].transcript;
      userInput.value += transcript;
      isRecording.value = false;
      
      // 语音识别完成后自动发送消息
      // 使用 nextTick 确保 userInput 已更新
      nextTick(() => {
        sendMessage();
      });
    };
    
    recognition.onerror = (event) => {
      console.error('语音识别错误:', event.error);
      if (event.error === 'not-allowed') {
        // 设置权限状态为拒绝
        permissionState.value = 'denied';
        
        // 显示详细的浏览器特定设置指引
        const browserType = getBrowserType();
        ElMessageBox.alert(
          getPermissionGuideText(),
          `麦克风权限被拒绝 - ${browserType} 浏览器`,
          {
            confirmButtonText: '我知道了',
            dangerouslyUseHTMLString: true,
            type: 'warning',
            customClass: 'permission-guide-dialog'
          }
        );
      } else if (event.error === 'no-speech') {
        ElMessage.warning('未检测到语音，请重试');
      } else {
        ElMessage.error('语音识别失败：' + event.error);
      }
      isRecording.value = false;
    };
    
    recognition.onend = () => {
      isRecording.value = false;
    };
  } else {
    // 浏览器不支持 Web Speech API
    browserSupported.value = false;
    console.warn('当前浏览器不支持 Web Speech API');
  }
};

// 获取语音按钮的提示文本
const getVoiceButtonTitle = () => {
  if (!browserSupported.value) {
    return '浏览器不支持语音输入';
  }
  if (permissionState.value === 'denied') {
    return '需要麦克风权限';
  }
  if (loading.value) {
    return '发送中...';
  }
  if (isRecording.value) {
    return '停止录音';
  }
  return '语音输入';
};

// 切换语音输入
const toggleVoiceInput = async () => {
  if (!recognition) {
    ElMessage.warning('您的浏览器不支持语音输入');
    return;
  }
  
  // 如果权限被拒绝，显示详细的设置指引而不是尝试启动
  if (permissionState.value === 'denied') {
    const browserType = getBrowserType();
    ElMessageBox.alert(
      getPermissionGuideText(),
      `麦克风权限被拒绝 - ${browserType} 浏览器`,
      {
        confirmButtonText: '我知道了',
        dangerouslyUseHTMLString: true,
        type: 'warning',
        customClass: 'permission-guide-dialog'
      }
    );
    return;
  }
  
  if (isRecording.value) {
    recognition.stop();
    isRecording.value = false;
  } else {
    // 首次点击时显示权限引导对话框
    if (!hasShownGuide.value) {
      try {
        await ElMessageBox.confirm(
          '语音输入需要访问您的麦克风，用于将您的语音转换为文字。点击确定后，浏览器会请求麦克风权限。',
          '麦克风权限说明',
          {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'info'
          }
        );
        // 用户确认后，设置已显示引导标志
        hasShownGuide.value = true;
      } catch {
        // 用户取消了对话框
        return;
      }
    }
    
    recognition.start();
    isRecording.value = true;
    ElMessage.info('请开始说话...');
  }
};

// 触发图像上传
const triggerImageUpload = () => {
  imageInput.value.click();
};

// 处理图像上传
const handleImageUpload = (event) => {
  const file = event.target.files[0];
  if (!file) return;
  
  // 检查文件大小（限制5MB）
  if (file.size > 5 * 1024 * 1024) {
    ElMessage.error('图片大小不能超过5MB');
    return;
  }
  
  // 检查文件类型
  if (!file.type.startsWith('image/')) {
    ElMessage.error('请上传图片文件');
    return;
  }
  
  // 读取图片并转换为base64
  const reader = new FileReader();
  reader.onload = (e) => {
    selectedImage.value = e.target.result;
    ElMessage.success('图片已添加，请输入问题后发送');
  };
  reader.readAsDataURL(file);
  
  // 清空input，允许重复上传同一文件
  event.target.value = '';
};

// 移除图片
const removeImage = () => {
  selectedImage.value = null;
};

const sendMessage = async () => {
  if (loading.value || (!userInput.value.trim() && !selectedImage.value)) return;

  loading.value = true;

  const now = new Date();
  const timeStr = `${now.getHours()}:${now
    .getMinutes()
    .toString()
    .padStart(2, "0")}`;

  // 构建用户消息内容
  let messageContent = userInput.value;
  if (selectedImage.value) {
    messageContent = `[图片] ${userInput.value || '请分析这张图片'}`;
  }

  // 添加用户消息
  messages.value.push({
    type: "user",
    content: messageContent,
    image: selectedImage.value,
    time: timeStr,
  });

  // 立即添加一个空的AI消息，用于显示加载动画或流式内容
  messages.value.push({
    type: "ai",
    content: "",
    time: timeStr,
  });

  const question = userInput.value;
  const imageData = selectedImage.value;
  userInput.value = "";
  selectedImage.value = null;
  await scrollToBottom();

  try {
    const userId = getCurrentUserId();
    
    // 如果有图像或不使用流式，使用普通接口
    if (imageData || !useStream.value) {
      const response = await chatWithAI({
        userId: userId,
        question: question,
        image: imageData,
        context: chatContext.value
      });

      if (response && response.code === 200) {
        const data = response.data;
        const aiMessage = messages.value[messages.value.length - 1];
        aiMessage.content = data.answer;
        chatContext.value = data.context || [];
      } else {
        throw new Error(response.message || '请求失败');
      }
    } else {
      // 使用流式输出
      const aiMessage = messages.value[messages.value.length - 1];
      let fullContent = '';
      
      currentEventSource = chatWithAIStream(
        {
          userId: userId,
          question: question,
          context: chatContext.value
        },
        // onMessage
        (chunk) => {
          fullContent += chunk;
          aiMessage.content = fullContent;
          scrollToBottom();
        },
        // onComplete
        () => {
          currentEventSource = null;
          loading.value = false;
          // 更新对话上下文
          chatContext.value.push({ role: 'user', content: question });
          chatContext.value.push({ role: 'assistant', content: fullContent });
          // 保持最近10条消息
          if (chatContext.value.length > 20) {
            chatContext.value = chatContext.value.slice(-20);
          }
        },
        // onError
        (error) => {
          currentEventSource = null;
          loading.value = false;
          aiMessage.content = "对不起，系统出现错误，请稍后再试。";
        }
      );
    }
  } catch (error) {
    console.error("AI响应错误:", error);
    const aiMessage = messages.value[messages.value.length - 1];
    aiMessage.content = "对不起，系统出现错误，请稍后再试。";
    loading.value = false;
  } finally {
    // 只在非流式模式下设置loading为false
    if (imageData || !useStream.value) {
      loading.value = false;
    }
    await scrollToBottom();
  }
};

const handleShiftEnter = () => {
  // Shift+Enter 换行
  userInput.value += '\n';
};

const stopOutput = () => {
  // 中断流式输出
  if (currentEventSource) {
    currentEventSource.abort();
    currentEventSource = null;
  }
  loading.value = false;
};

const scrollToBottom = async () => {
  await nextTick();
  if (messageContainer.value) {
    messageContainer.value.scrollTop = messageContainer.value.scrollHeight;
  }
};

onMounted(() => {
  messages.value = [
    {
      type: "ai",
      content: "您好！我是AI助手，有什么可以帮你的吗？",
      time: new Date().toLocaleTimeString([], {
        hour: "2-digit",
        minute: "2-digit",
      }),
    },
  ];
  
  // 初始化语音识别
  initSpeechRecognition();
});
</script>

<style scoped>
.chat-container {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
}

.message {
  display: flex;
  margin-bottom: 20px;
  gap: 10px;
  align-items: flex-start;
}

.message.ai {
  flex-direction: row;
}

.message.user {
  flex-direction: row;
  justify-content: flex-end;
}

.avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #4d6bfe;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-weight: bold;
  position: relative;
  flex-shrink: 0;
}

.message.user .avatar {
  background: #f8f7f7;
  box-shadow: 0 2px 8px rgba(228, 213, 192, 0.3);
  transition: all 0.3s ease;
}

.message.user .avatar svg {
  width: 24px;
  height: 24px;
  color: #1b3152;
  opacity: 0.8;
  transition: all 0.3s ease;
}

.message.user .avatar:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 12px rgba(228, 213, 192, 0.4);
}

.message.user .avatar:hover svg {
  opacity: 1;
}

.message-content {
  position: relative;
  max-width: 70%;
  background: #1b3152;
  padding: 12px;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.ai-answer {
  text-align: left;
}

.message.user .message-content {
  background: #4d6bfe;
}

.message-content p {
  margin: 0;
  color: #fff;
  white-space: pre-wrap;
  word-wrap: break-word;
}

.time {
  font-size: 12px;
  color: #8b9bb4;
  margin-top: 8px;
  align-self: flex-end;
}

.input-area {
  padding: 20px;
  background: #1b3152;
  border-top: 1px solid #284875;
}

.input-controls {
  display: flex;
  gap: 10px;
  align-items: flex-end;
}

.action-buttons {
  display: flex;
  gap: 8px;
  flex-shrink: 0;
}

.input-area :deep(.el-textarea__inner) {
  background: #0a1a2f;
  border: 1px solid #284875;
  color: #fff;
  resize: none;
}

.input-area :deep(.el-textarea__inner:focus) {
  border-color: #4d6bfe;
}

.icon-btn {
  padding: 8px;
  height: 40px;
  width: 40px;
  flex-shrink: 0;
  background: #284875;
  border: none;
  cursor: pointer;
  transition: all 0.3s ease;
}

.icon-btn:hover:not(:disabled) {
  background: #3a5a8f;
  transform: scale(1.05);
}

.icon-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.icon-btn.recording {
  background: #dc3545;
  animation: pulse 1.5s infinite;
}

@keyframes pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.6;
  }
}

.icon {
  width: 20px;
  height: 20px;
}

.send-btn,
.stop-btn {
  padding: 8px;
  height: 40px;
  width: 40px;
  flex-shrink: 0;
}

.send-icon,
.stop-icon {
  width: 20px;
  height: 20px;
}

.image-preview {
  position: relative;
  margin-bottom: 10px;
  display: inline-block;
}

.image-preview img {
  max-width: 200px;
  max-height: 200px;
  border-radius: 8px;
  border: 2px solid #284875;
}

.remove-image {
  position: absolute;
  top: -8px;
  right: -8px;
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background: #dc3545;
  color: white;
  border: none;
  cursor: pointer;
  font-size: 18px;
  line-height: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
}

.remove-image:hover {
  background: #c82333;
  transform: scale(1.1);
}

.message-image {
  max-width: 300px;
  max-height: 300px;
  border-radius: 8px;
  margin-bottom: 8px;
  display: block;
}

/* 加载动画容器样式 */
.loading-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  padding: 12px;
  background: #1b3152;
  border-radius: 12px;
  min-width: 120px;
}

.loading-text {
  color: #8b9bb4;
  font-size: 14px;
  margin: 0;
}

.loading-dots {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}

.loading-dots span {
  width: 6px;
  height: 6px;
  background-color: #4d6bfe;
  border-radius: 50%;
  animation: bounce 0.8s infinite;
}

.loading-dots span:nth-child(2) {
  animation-delay: 0.2s;
}

.loading-dots span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes bounce {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-6px);
  }
}

/* 权限指引对话框样式 */
:deep(.permission-guide-dialog) {
  max-width: 600px;
}

:deep(.permission-guide-dialog .el-message-box__message) {
  line-height: 1.6;
}

:deep(.permission-guide-dialog ol) {
  padding-left: 20px;
  margin: 10px 0;
}

:deep(.permission-guide-dialog li) {
  margin: 8px 0;
}
</style>
