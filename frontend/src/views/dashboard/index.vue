<template>
  <div class="dashboard-container">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="panel-group">
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <i class="el-icon-user-solid card-panel-icon"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">总员工数</div>
            <div class="card-panel-num">{{ statistics.totalEmployee }}</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-department">
            <i class="el-icon-s-cooperation card-panel-icon"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">部门数量</div>
            <div class="card-panel-num">{{ statistics.totalDepartment }}</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-active">
            <i class="el-icon-check card-panel-icon"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">在职人数</div>
            <div class="card-panel-num">{{ statistics.activeEmployee }}</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-new">
            <i class="el-icon-star-on card-panel-icon"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">本月新入职</div>
            <div class="card-panel-num">{{ statistics.newThisMonth }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>部门人数分布</span>
          </div>
          <div ref="deptChart" class="chart-box"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>性别比例</span>
          </div>
          <div ref="genderChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="24">
        <el-card class="chart-card">
          <div slot="header">
            <span>年度入职趋势</span>
          </div>
          <div ref="trendChart" class="chart-box" style="height: 320px;"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts';
import { searchEmployee } from '@/views/employee/api';

export default {
  name: 'Dashboard',
  data() {
    return {
      statistics: {
        totalEmployee: 0,
        totalDepartment: 4,
        activeEmployee: 0,
        newThisMonth: 0
      },
      employeeList: [],
      deptChart: null,
      genderChart: null,
      trendChart: null
    }
  },
  mounted() {
    this.loadData();
    window.addEventListener('resize', this.handleResize);
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize);
    if (this.deptChart) this.deptChart.dispose();
    if (this.genderChart) this.genderChart.dispose();
    if (this.trendChart) this.trendChart.dispose();
  },
  methods: {
    async loadData() {
      try {
        const res = await searchEmployee({ empId: '', empName: '', department: '' });
        this.employeeList = res.rows || [];
        this.calculateStatistics();
        this.$nextTick(() => {
          this.initDeptChart();
          this.initGenderChart();
          this.initTrendChart();
        });
      } catch (e) {
        console.error('加载数据失败', e);
      }
    },
    calculateStatistics() {
      const list = this.employeeList;
      this.statistics.totalEmployee = list.length;
      this.statistics.activeEmployee = list.filter(e => e.status === '在职').length;
      
      const now = new Date();
      const currentMonth = now.getMonth();
      const currentYear = now.getFullYear();
      this.statistics.newThisMonth = list.filter(e => {
        if (!e.hireDate) return false;
        const d = new Date(e.hireDate);
        return d.getFullYear() === currentYear && d.getMonth() === currentMonth;
      }).length;
    },
    initDeptChart() {
      const deptMap = {};
      this.employeeList.forEach(e => {
        deptMap[e.department] = (deptMap[e.department] || 0) + 1;
      });
      const data = Object.keys(deptMap).map(k => ({ name: k, value: deptMap[k] }));
      
      this.deptChart = echarts.init(this.$refs.deptChart);
      this.deptChart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c}人 ({d}%)' },
        legend: { orient: 'vertical', left: 'left', top: 'center' },
        series: [{
          type: 'pie',
          radius: ['40%', '70%'],
          center: ['60%', '50%'],
          avoidLabelOverlap: false,
          itemStyle: { borderRadius: 8, borderColor: '#fff', borderWidth: 2 },
          label: { show: false },
          emphasis: { label: { show: true, fontSize: 14, fontWeight: 'bold' } },
          data
        }]
      });
    },
    initGenderChart() {
      const genderMap = {};
      this.employeeList.forEach(e => {
        genderMap[e.gender] = (genderMap[e.gender] || 0) + 1;
      });
      const data = Object.keys(genderMap).map(k => ({ name: k, value: genderMap[k] }));
      
      this.genderChart = echarts.init(this.$refs.genderChart);
      this.genderChart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c}人 ({d}%)' },
        legend: { bottom: '5%', left: 'center' },
        color: ['#409EFF', '#F56C6C'],
        series: [{
          type: 'pie',
          radius: '60%',
          data,
          emphasis: {
            itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' }
          }
        }]
      });
    },
    initTrendChart() {
      const yearMap = {};
      this.employeeList.forEach(e => {
        if (e.hireDate) {
          const year = e.hireDate.substring(0, 4);
          yearMap[year] = (yearMap[year] || 0) + 1;
        }
      });
      const years = Object.keys(yearMap).sort();
      const counts = years.map(y => yearMap[y]);
      
      this.trendChart = echarts.init(this.$refs.trendChart);
      this.trendChart.setOption({
        tooltip: { trigger: 'axis' },
        grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
        xAxis: { type: 'category', boundaryGap: false, data: years },
        yAxis: { type: 'value', minInterval: 1 },
        series: [{
          name: '入职人数',
          type: 'line',
          smooth: true,
          lineStyle: { width: 3, color: '#409EFF' },
          areaStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: 'rgba(64, 158, 255, 0.4)' },
              { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
            ])
          },
          data: counts
        }]
      });
    },
    handleResize() {
      if (this.deptChart) this.deptChart.resize();
      if (this.genderChart) this.genderChart.resize();
      if (this.trendChart) this.trendChart.resize();
    }
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 0;
}
.panel-group {
  margin-bottom: 20px;
}
.card-panel {
  height: 108px;
  cursor: pointer;
  font-size: 12px;
  position: relative;
  overflow: hidden;
  color: #666;
  background: #fff;
  box-shadow: 4px 4px 40px rgba(0, 0, 0, 0.05);
  border-radius: 8px;
  display: flex;
  align-items: center;
  padding: 0 20px;
}
.card-panel-icon-wrapper {
  width: 56px;
  height: 56px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}
.card-panel-icon {
  font-size: 32px;
}
.icon-people { background: #ecf5ff; color: #409EFF; }
.icon-department { background: #f0f9eb; color: #67C23A; }
.icon-active { background: #fdf6ec; color: #E6A23C; }
.icon-new { background: #fef0f0; color: #F56C6C; }
.card-panel-text {
  line-height: 18px;
  color: rgba(0, 0, 0, 0.45);
  font-size: 14px;
  margin-bottom: 8px;
}
.card-panel-num {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}
.chart-row {
  margin-bottom: 20px;
}
.chart-card {
  border-radius: 8px;
}
.chart-box {
  width: 100%;
  height: 280px;
}
</style>
