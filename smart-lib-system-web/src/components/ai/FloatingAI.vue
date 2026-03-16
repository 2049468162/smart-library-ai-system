<template>
  <div>
    <!-- AI彩球 -->
    <div
      v-show="!showWindow"
      class="ai-ball"
      :style="{
        right: ballPosition.x + 'px',
        bottom: ballPosition.y + 'px',
      }"
      @mousedown.stop="handleMouseDown"      
      @dblclick.stop="handleBallDblClick"
      title="双击打开AI客服"
    >
      <span class="icon-container">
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
      </span>
    </div>

    <!-- AI浮动窗口 -->
    <transition name="fade-scale">
      <div
        v-show="showWindow"
        class="ai-window"
        :style="{
          right: windowPosition.x + 'px',
          bottom: windowPosition.y + 'px',
        }"
        @mousedown.stop="startDragWindow"
      >
        <div class="window-header">
          <span>AI客服</span>
          <el-button type="text" @click="closeWindow">
            <el-icon><Close /></el-icon>
          </el-button>
        </div>
        <div class="window-content">
          <ChatWindow />
        </div>
      </div>
    </transition>
    <!-- 音频标签 -->
    <audio id="scanAudioTip" controls="controls" hidden :src="audioTip" ref="refaudio"></audio>
  </div>
</template>

<script setup>
import { ref, computed } from "vue";
import { Close } from "@element-plus/icons-vue";
import ChatWindow from './ChatWindow.vue';

// 响应式数据
const showWindow = ref(false);
const ballPosition = ref({ x: 100, y: 100 });
const windowPosition = ref({ x: 100, y: 110 }); // 默认在彩球上方
let isDraggingBall = false;
let isDraggingWindow = false;
let startX = 0;
let startY = 0;
let initialX = 0;
let initialY = 0;
const audioTip = ref(new URL('@/assets/media/ai.wav', import.meta.url).href);
const refaudio = ref(null); // 添加在响应式数据区域

// 处理鼠标按下事件
const handleMouseDown = (e) => {
  e.preventDefault();
  isDraggingBall = true;
  initialX = ballPosition.value.x;
  initialY = ballPosition.value.y;
  startX = e.clientX;
  startY = e.clientY;

  document.addEventListener("mousemove", handleDragBall);
  document.addEventListener("mouseup", stopDragBall);
};

// 移除原有的handleBallClick
// 添加双击处理事件
const handleBallDblClick = (e) => {
  showWindow.value = true;
  // 设置窗口位置在彩球正上方
  windowPosition.value = {
    x: ballPosition.value.x,
    y: ballPosition.value.y + 60,
  };
  // 播放音频
  playTip();
};

//播放音频提示
const playTip = () => {
    refaudio.value.currentTime = 0;
    refaudio.value.play();
}

// 优化拖动彩球
const handleDragBall = (e) => {
  if (!isDraggingBall) return;

  // 使用 requestAnimationFrame 优化性能
  requestAnimationFrame(() => {
    const dx = startX - e.clientX;
    const dy = startY - e.clientY;

    const newX = initialX + dx;
    const newY = initialY + dy;

    ballPosition.value = {
      x: Math.max(20, Math.min(newX, window.innerWidth - 70)),
      y: Math.max(20, Math.min(newY, window.innerHeight - 70)),
    };
  });
};

// 停止拖动彩球
const stopDragBall = () => {
  if (!isDraggingBall) return;
  isDraggingBall = false;
  document.removeEventListener("mousemove", handleDragBall);
  document.removeEventListener("mouseup", stopDragBall);
};

// 开始拖动窗口
const startDragWindow = (e) => {
  if (e.target.tagName === "BUTTON" || e.target.tagName === "I") return;
  isDraggingWindow = true;
  initialX = windowPosition.value.x;
  initialY = windowPosition.value.y;
  startX = e.clientX;
  startY = e.clientY;

  document.addEventListener("mousemove", handleDragWindow);
  document.addEventListener("mouseup", stopDragWindow);
};

// 拖动窗口
const handleDragWindow = (e) => {
  if (!isDraggingWindow) return;

  const dx = startX - e.clientX;
  const dy = startY - e.clientY;

  const newX = initialX + dx;
  const newY = initialY + dy;

  windowPosition.value = {
    x: Math.max(20, Math.min(newX, window.innerWidth - 620)), // 调整边界
    y: Math.max(20, Math.min(newY, window.innerHeight - 600)), // 调整边界
  };
};

// 停止拖动窗口
const stopDragWindow = () => {
  isDraggingWindow = false;
  document.removeEventListener("mousemove", handleDragWindow);
  document.removeEventListener("mouseup", stopDragWindow);
};

// 关闭窗口
const closeWindow = () => {
  showWindow.value = false;
};
</script>

<style scoped>
.ai-ball {
  position: fixed;
  width: 50px;
  height: 50px;
  background: radial-gradient(
      circle at 30% 30%,
      rgba(255, 255, 255, 0.8) 0%,
      rgba(255, 255, 255, 0.1) 20%,
      transparent 60%
    ),
    linear-gradient(45deg, #3351cb, #4d6bfe, #5f7ffe, #7290ff);
  background-size: 100% 100%, 200% 200%;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #4d6bfe; /* 设置图标颜色 */
  cursor: move; /* 修改光标样式为移动 */
  user-select: none;
  z-index: 999;
  box-shadow: inset -3px -3px 10px rgba(0, 0, 0, 0.3),
    inset 3px 3px 10px rgba(255, 255, 255, 0.4), 0 2px 8px rgba(0, 0, 0, 0.2),
    0 8px 20px rgba(0, 0, 0, 0.3);
  animation: rainbow 10s ease infinite;
  font-weight: bold;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.5);
  will-change: right, bottom;
  transition: all 0.05s ease-out;
}

.icon-container {
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.icon-container svg {
  width: 100%;
  height: 100%;
  transform: scale(0.8); /* 稍微缩小一点以适应容器 */
}

.ai-ball span {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 100%;
}

.ai-ball svg {
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.2));
}

.ai-ball:hover {
  transform: scale(1.1);
  box-shadow: inset -3px -3px 10px rgba(10, 26, 47, 0.3),
    inset 3px 3px 10px rgba(255, 255, 255, 0.2),
    0 5px 15px rgba(10, 26, 47, 0.4), 0 12px 24px rgba(10, 26, 47, 0.3);
  will-change: transform, box-shadow;
}

.ai-ball:not(:active) {
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.ai-ball:active {
  transform: scale(0.95);
  transition: transform 0.1s ease-out;
  box-shadow: inset -2px -2px 8px rgba(0, 0, 0, 0.4),
    inset 2px 2px 8px rgba(255, 255, 255, 0.3), 0 1px 4px rgba(0, 0, 0, 0.2);
}

.ai-window {
  position: fixed;
  width: 600px;
  background: #0a1a2f;
  border: 1px solid #284875;
  border-radius: 16px;
  box-shadow: 0 4px 30px rgba(10, 26, 47, 0.3);
  z-index: 1000;
  user-select: none;
  transform-origin: bottom right;
  color: #fff;
}

/* 过渡动画 */
.fade-scale-enter-active,
.fade-scale-leave-active {
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.fade-scale-enter-from,
.fade-scale-leave-to {
  opacity: 0;
  transform: scale(0.8);
}

.window-header {
  padding: 12px 16px;
  background: #1b3152;
  border-bottom: 1px solid #284875;
  border-radius: 16px 16px 0 0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  cursor: move;
  user-select: none;
  color: #fff;
}

.window-content {
  padding: 0; /* 修改padding为0 */
  height: 500px; /* 设定固定高度 */
  background: linear-gradient(180deg, #0a1a2f 0%, #1b3152 100%);
  border-radius: 0 0 16px 16px;
  color: #e5e7eb;
  overflow: hidden; /* 添加overflow:hidden */
}

@keyframes rainbow {
  0% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
  100% {
    background-position: 0% 50%;
  }
}
</style>
