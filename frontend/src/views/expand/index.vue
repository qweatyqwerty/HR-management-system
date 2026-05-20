<template>
  <div class="expand-container">
    <el-card class="expand-card" shadow="hover">
      <div class="expand-content">
        <i class="el-icon-s-opportunity expand-icon"></i>
        <h2 class="expand-title">模块待拓展</h2>
        <p class="expand-desc">该区域为预留拓展模块，可根据业务需求接入以下功能：</p>
        <div class="expand-tags">
          <el-tag type="primary" effect="plain" size="medium">绩效考核</el-tag>
          <el-tag type="success" effect="plain" size="medium">招聘管理</el-tag>
          <el-tag type="warning" effect="plain" size="medium">薪资管理</el-tag>
          <el-tag type="danger" effect="plain" size="medium">培训发展</el-tag>
          <el-tag type="info" effect="plain" size="medium">审批流程</el-tag>
          <el-tag type="primary" effect="plain" size="medium">考勤统计</el-tag>
        </div>
        <el-divider></el-divider>
        <p class="expand-tip">
          <i class="el-icon-info"></i>
          提示：后续可通过新增路由页面和对应的后端接口快速接入新功能。
        </p>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ExpandPage'
}
</script>

<style scoped>
.expand-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 100px);
}
.expand-card {
  width: 600px;
  border-radius: 12px;
}
.expand-content {
  text-align: center;
  padding: 40px 20px;
}
.expand-icon {
  font-size: 64px;
  color: #409EFF;
  margin-bottom: 20px;
}
.expand-title {
  font-size: 24px;
  color: #303133;
  margin-bottom: 16px;
}
.expand-desc {
  font-size: 14px;
  color: #606266;
  margin-bottom: 24px;
}
.expand-tags {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 12px;
  margin-bottom: 20px;
}
.expand-tip {
  font-size: 13px;
  color: #909399;
}
.expand-tip i {
  margin-right: 4px;
  color: #409EFF;
}
</style>
