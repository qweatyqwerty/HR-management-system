<template>
  <div class="sidebar-container">
    <div class="logo">
      <span class="logo-text">HR System</span>
    </div>
    <el-menu
      :default-active="activeMenu"
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF"
      router
      class="sidebar-menu"
    >
      <el-menu-item index="/dashboard">
        <i class="el-icon-s-home"></i>
        <span slot="title">首页</span>
      </el-menu-item>
      <el-menu-item index="/employee">
        <i class="el-icon-user-solid"></i>
        <span slot="title">员工管理</span>
      </el-menu-item>
      <el-menu-item index="/department">
        <i class="el-icon-s-cooperation"></i>
        <span slot="title">部门管理</span>
      </el-menu-item>
      <el-menu-item index="/expand">
        <i class="el-icon-plus"></i>
        <span slot="title">待拓展</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script>
export default {
  name: 'Sidebar',
  computed: {
    activeMenu() {
      const route = this.$route;
      const { path } = route;
      return path;
    }
  }
}
</script>

<style scoped>
.sidebar-container {
  width: 210px;
  height: 100%;
  background: #304156;
  position: fixed;
  left: 0;
  top: 0;
  bottom: 0;
  z-index: 20;
  transition: width 0.3s;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
}
.logo-text {
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  letter-spacing: 2px;
}
.sidebar-menu {
  border-right: none;
}
.sidebar-menu .el-menu-item {
  font-size: 14px;
}
.sidebar-menu .el-menu-item i {
  margin-right: 8px;
  font-size: 16px;
}
.sidebar-menu .el-menu-item.is-active {
  background-color: #263445 !important;
}
</style>
