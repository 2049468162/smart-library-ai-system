<template>
  <div class="home">
    <HeaderNav />
    <div class="main-container">
      <SideMenu />
      <div class="content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup>
import HeaderNav from '@/components/layout/HeaderNav.vue';
import SideMenu from '@/components/layout/SideMenu.vue';
</script>

<style scoped>
.home {
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.main-container {
  flex: 1;
  display: flex;
  overflow: hidden;
}

.content {
  flex: 1;
  padding: 24px;
  background: linear-gradient(135deg, #f0f4f8 0%, #e8eef5 100%);
  overflow-y: auto;
  min-height: 100%;
}
</style>
