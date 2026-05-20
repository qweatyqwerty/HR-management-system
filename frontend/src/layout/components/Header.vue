<template>
  <div class="header-container">
    <div class="left">
      <span class="system-title">🏢 企业人事管理系统</span>
    </div>
    <div class="right">
      <span class="welcome">欢迎您，{{ username || '管理员' }}</span>
      <el-dropdown trigger="click" @command="handleCommand">
        <span class="el-dropdown-link">
          <i class="el-icon-user-solid avatar-icon"></i>
          <i class="el-icon-arrow-down el-icon--right"></i>
        </span>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item command="profile">个人中心</el-dropdown-item>
          <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AppHeader',
  data() {
    return {
      username: localStorage.getItem('username') || '管理员'
    }
  },
  methods: {
    handleCommand(command) {
      if (command === 'logout') {
        this.$confirm('确认退出登录?', '提示', {
          confirmButtonText: '确认',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          localStorage.removeItem('token')
          localStorage.removeItem('username')
          this.$message.success('已退出登录')
          this.$router.push('/login')
        }).catch(() => {})
      } else if (command === 'profile') {
        this.$message.info('个人中心功能待开发')
      }
    }
  }
}
</script>

<style scoped>
.header-container {
  height: 60px;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  position: relative;
  z-index: 10;
}
.system-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  letter-spacing: 1px;
}
.right {
  display: flex;
  align-items: center;
  gap: 16px;
}
.welcome {
  font-size: 14px;
  color: #606266;
}
.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
}
.avatar-icon {
  font-size: 22px;
  color: #409EFF;
}
</style>
