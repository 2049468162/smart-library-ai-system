<template>
  <el-menu
    class="sidebar"
    :default-active="activeMenu"
    router
    :collapse="false"
    @select="handleMenuSelect"
  >
    <el-menu-item index="/dashboard">
      <el-icon><HomeFilled /></el-icon>
      <template #title>首页</template>
    </el-menu-item>
    <el-menu-item index="/books">
      <el-icon><Reading /></el-icon>
      <template #title>图书管理</template>
    </el-menu-item>
    <el-menu-item index="/readers">
      <el-icon><User /></el-icon>
      <template #title>学生管理</template>
    </el-menu-item>
    <el-menu-item index="/borrow">
      <el-icon><Box /></el-icon>
      <template #title>借阅管理</template>
    </el-menu-item>
    <el-menu-item index="/code-scan">
      <el-icon><Scan /></el-icon>
      <template #title>扫码识别</template>
    </el-menu-item>
    <el-menu-item index="/borrow-orders">
      <el-icon><List /></el-icon>
      <template #title>借阅订单</template>
    </el-menu-item>
    <el-menu-item index="/statistics">
      <el-icon><TrendCharts /></el-icon>
      <template #title>统计报表</template>
    </el-menu-item>
    
  </el-menu>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import {
  HomeFilled,
  Reading,
  User,
  Box,
  TrendCharts,
  Memo,
  List,
  Scan
} from '@element-plus/icons-vue';

const route = useRoute();
const activeMenu = ref('/dashboard');

// 监听路由变化更新激活菜单
onMounted(() => {
  activeMenu.value = route.path;
});

const handleMenuSelect = (index) => {
  activeMenu.value = index;
};
</script>

<style scoped>
.sidebar {
  width: 200px;
  height: calc(100vh - 60px);
  border-right: none;
  background: linear-gradient(180deg, #1a2332 0%, #2d3e50 100%);
}

:deep(.el-menu) {
  background: transparent;
  border-right: none;
}

:deep(.el-menu-item) {
  color: #b8c5d6 !important;
  margin: 4px 8px;
  border-radius: 8px;
  transition: all 0.3s ease;
}

:deep(.el-menu-item:hover) {
  background: rgba(64, 158, 255, 0.1) !important;
  color: #409EFF !important;
}

:deep(.el-menu-item.is-active) {
  background: linear-gradient(90deg, #409EFF 0%, #66b1ff 100%) !important;
  color: #ffffff !important;
  font-weight: 600;
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.3);
}

:deep(.el-menu-item .el-icon) {
  font-size: 18px;
}
</style>
