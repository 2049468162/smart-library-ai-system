<template>
  <div class="statistics-container">
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <div class="card-header">
              <span>借阅趋势统计</span>
              <el-radio-group v-model="trendTimeRange" size="small">
                <el-radio-button label="week">周</el-radio-button>
                <el-radio-button label="month">月</el-radio-button>
                <el-radio-button label="year">年</el-radio-button>
              </el-radio-group>
            </div>
          </template>
          <div class="chart-container">
            <borrow-trend :time-range="trendTimeRange" />
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <div class="card-header">
              <span>图书分类统计</span>
            </div>
          </template>
          <div class="chart-container">
            <book-category />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="mt-4">
      <el-col :span="12">
        <el-card class="chart-card" v-loading="loadingToday">
          <template #header>
            <div class="card-header">
              <span>今日人流量趋势</span>
            </div>
          </template>
          <div v-if="todayError" class="error-message">
            {{ todayError }}
          </div>
          <div ref="todayChart" class="chart-container"></div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card class="chart-card" v-loading="loadingWeek">
          <template #header>
            <div class="card-header">
              <span>本周人流量统计</span>
            </div>
          </template>
          <div v-if="weekError" class="error-message">
            {{ weekError }}
          </div>
          <div ref="weekChart" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import * as echarts from 'echarts';
import http from '@/axios';
import { ElMessage } from 'element-plus';
import BorrowTrend from '@/components/charts/BorrowTrend.vue';
import BookCategory from '@/components/charts/BookCategory.vue';

const trendTimeRange = ref('month');

// 人流监控相关
const todayChart = ref(null);
const weekChart = ref(null);
let todayChartInstance = null;
let weekChartInstance = null;
const loadingToday = ref(false);
const loadingWeek = ref(false);
const todayError = ref('');
const weekError = ref('');

// 加载今日数据
const loadTodayData = async () => {
  loadingToday.value = true;
  todayError.value = '';
  
  try {
    const response = await http.get('/api/traffic/today');
    if (response.code === 200 && response.data) {
      renderTodayChart(response.data);
    } else {
      todayError.value = '数据加载失败';
      ElMessage.error('获取今日人流量数据失败');
    }
  } catch (error) {
    todayError.value = '网络连接失败,请检查网络设置';
    ElMessage.error('网络连接失败,请检查网络设置');
    console.error('Error loading today data:', error);
  } finally {
    loadingToday.value = false;
  }
};

// 加载本周数据
const loadWeekData = async () => {
  loadingWeek.value = true;
  weekError.value = '';
  
  try {
    const response = await http.get('/api/traffic/week');
    if (response.code === 200 && response.data) {
      renderWeekChart(response.data);
    } else {
      weekError.value = '数据加载失败';
      ElMessage.error('获取本周人流量数据失败');
    }
  } catch (error) {
    weekError.value = '网络连接失败,请检查网络设置';
    ElMessage.error('网络连接失败,请检查网络设置');
    console.error('Error loading week data:', error);
  } finally {
    loadingWeek.value = false;
  }
};

// 渲染今日图表
const renderTodayChart = (data) => {
  if (!todayChartInstance) {
    todayChartInstance = echarts.init(todayChart.value);
  }
  
  if (!data || data.length === 0) {
    todayError.value = '暂无数据';
    return;
  }
  
  const hours = data.map(item => `${item.hour}:00`);
  const trafficCounts = data.map(item => item.trafficCount);
  
  const option = {
    title: {
      text: '今日人流量趋势',
      left: 'center',
      textStyle: {
        fontSize: 16
      }
    },
    tooltip: {
      trigger: 'axis',
      formatter: '{b}<br/>人流量: {c}'
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: hours,
      name: '小时',
      axisLabel: {
        rotate: 45
      }
    },
    yAxis: {
      type: 'value',
      name: '人流量'
    },
    series: [{
      data: trafficCounts,
      type: 'line',
      smooth: true,
      itemStyle: {
        color: '#409EFF'
      },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: 'rgba(64,158,255,0.3)' },
          { offset: 1, color: 'rgba(64,158,255,0.1)' }
        ])
      }
    }]
  };
  
  todayChartInstance.setOption(option);
};

// 渲染本周图表
const renderWeekChart = (data) => {
  if (!weekChartInstance) {
    weekChartInstance = echarts.init(weekChart.value);
  }
  
  if (!data || data.length === 0) {
    weekError.value = '暂无数据';
    return;
  }
  
  const dayNames = data.map(item => item.dayName);
  const trafficCounts = data.map(item => item.trafficCount);
  
  const option = {
    title: {
      text: '本周人流量统计',
      left: 'center',
      textStyle: {
        fontSize: 16
      }
    },
    tooltip: {
      trigger: 'axis',
      formatter: '{b}<br/>人流量: {c}'
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: dayNames,
      name: '星期'
    },
    yAxis: {
      type: 'value',
      name: '人流量'
    },
    series: [{
      data: trafficCounts,
      type: 'bar',
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: '#67C23A' },
          { offset: 1, color: '#85CE61' }
        ])
      }
    }]
  };
  
  weekChartInstance.setOption(option);
};

// 处理窗口大小调整
const handleResize = () => {
  todayChartInstance?.resize();
  weekChartInstance?.resize();
};

onMounted(() => {
  loadTodayData();
  loadWeekData();
  window.addEventListener('resize', handleResize);
});

onUnmounted(() => {
  window.removeEventListener('resize', handleResize);
  todayChartInstance?.dispose();
  weekChartInstance?.dispose();
});
</script>

<style scoped>
.statistics-container {
  padding: 20px;
  min-height: 100%;
}
.chart-card {
  margin-bottom: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.chart-container {
  height: 300px;
}
.mt-4 {
  margin-top: 20px;
}
.ranking-table-container {
  padding: 10px;
}
.error-message {
  color: #f56c6c;
  text-align: center;
  padding: 20px;
  font-size: 14px;
}

:deep(.el-table) {
  --el-table-header-text-color: #606266;
  --el-table-header-bg-color: #f5f7fa;
}

:deep(.el-table th) {
  font-weight: bold;
}

:deep(.el-table__cell) {
  padding: 8px 0;
}
</style>
