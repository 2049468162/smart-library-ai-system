<template>
  <div class="code-scan-view">
    <CodeScanner />
  </div>
</template>

<script setup>
import CodeScanner from '@/components/library/CodeScanner.vue';
</script>

<style scoped>
.code-scan-view {
  width: 100%;
  min-height: 100vh;
  background-color: var(--el-bg-color-page);
}
</style>
