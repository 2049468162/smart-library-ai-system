<template>
  <router-view v-wechat-title="$route.meta.title"/>
</template>

<style>
@font-face {
  font-family: 'CustomFont';
  src: url('~@/Version/GRtNyti5T81e/HMgRruJpQa36.woff2') format('woff2'),
       url('~@/Version/GRtNyti5T81e/HMgRruJpQa36.woff') format('woff');
  font-weight: normal;
  font-style: normal;
  font-display: swap;
}

#app {
  font-family: 'CustomFont', Avenir, Helvetica, Arial, sans-serif !important;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}
*{
  margin: 0;
  padding: 0;
  list-style-type: none;
  font-family: 'CustomFont', Avenir, Helvetica, Arial, sans-serif !important;
}

/* 确保Element Plus组件也使用自定义字体 */
.el-button,
.el-input,
.el-table,
.el-menu,
.el-dialog,
.el-form,
.el-card,
.el-select,
.el-pagination {
  font-family: 'CustomFont', Avenir, Helvetica, Arial, sans-serif !important;
}
</style>
