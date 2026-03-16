<template>
  <el-header class="header">
    <div class="logo">
      AI智能图书馆管理系统
    </div>
    <div class="user-info">
      <el-dropdown>
        <span class="welcome">
          <el-avatar :size="40" :src="adminAvatar" />
          欢迎, {{ adminName }}
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item>个人设置</el-dropdown-item>
            <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </el-header>
</template>

<script setup>
import { ref,onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { useRouter } from 'vue-router';

const router = useRouter();
const adminName = ref('管理员');
//本地图片路径
const adminAvatar = ref(require('@/assets/library.jpg')); // 替换为实际的图片路径

const handleLogout = () => {
  localStorage.clear();
  ElMessage({
    message: "退出登录",
    type: "success",
  });
  router.push("/login");
};

onMounted(() => {
  const userInfo = JSON.parse(localStorage.getItem('user'));
  if (userInfo) {
    adminName.value = userInfo.username || '管理员';
  }
});

</script>

<style scoped>
.header {
  background: linear-gradient(90deg, #1a2332 0%, #2d3e50 100%);
  height: 60px;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #ffffff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.logo {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: bold;
  color: #ffffff;
}

.logo-img {
  width: 40px;
  height: 40px;
  object-fit: contain;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 20px;
}

.welcome {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 6px 12px;
  border-radius: 8px;
  transition: all 0.3s ease;
  font-weight: 500;
  color: #ffffff;
}

.welcome:hover {
  background: rgba(255, 255, 255, 0.1);
}

:deep(.el-dropdown-menu__item) {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
}

:deep(.el-dropdown-menu__item:hover) {
  background-color: #f0f7ff;
  color: #409EFF;
}

:deep(.el-avatar) {
  border: 2px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

:deep(.el-dropdown) {
  outline: none;
}

:deep(.el-popper) {
  outline: none;
}

:deep(.el-dropdown:focus-visible) {
  outline: none;
}

:deep(.el-dropdown *) {
  outline: none !important;
}

:deep(.el-dropdown-menu) {
  background: #ffffff;
  border: 1px solid #e4e7ed;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
}

:deep(.el-dropdown-menu__item:hover) {
  background: #f0f7ff;
  color: #409EFF;
}
</style>