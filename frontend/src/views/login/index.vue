<template>
  <div class="login-container">
    <el-card class="login-card" shadow="always">
      <div class="login-header">
        <i class="el-icon-s-platform system-icon"></i>
        <h2 class="system-title">企业人事管理系统</h2>
        <p class="system-subtitle">HR Management System</p>
      </div>
      <el-form
        ref="loginForm"
        :model="loginForm"
        :rules="loginRules"
        class="login-form"
        auto-complete="on"
        label-position="left"
      >
        <el-form-item prop="username">
          <el-input
            ref="username"
            v-model="loginForm.username"
            placeholder="用户名"
            name="username"
            type="text"
            tabindex="1"
            auto-complete="on"
            prefix-icon="el-icon-user"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            :key="passwordType"
            ref="password"
            v-model="loginForm.password"
            :type="passwordType"
            placeholder="密码"
            name="password"
            tabindex="2"
            auto-complete="on"
            prefix-icon="el-icon-lock"
            @keyup.enter.native="handleLogin"
          >
            <i slot="suffix" class="el-icon-view password-eye" @click="showPwd"></i>
          </el-input>
        </el-form-item>

        <el-button
          :loading="loading"
          type="primary"
          style="width:100%;margin-bottom:10px;"
          @click.native.prevent="handleLogin"
        >登录</el-button>

        <div class="tips">
          <span>默认账号: admin</span>
          <span style="margin-left: 20px;">默认密码: 123456</span>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { login } from './api'

export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: '',
        password: ''
      },
      loginRules: {
        username: [{ required: true, trigger: 'blur', message: '请输入用户名' }],
        password: [{ required: true, trigger: 'blur', message: '请输入密码' }]
      },
      loading: false,
      passwordType: 'password',
      redirect: undefined
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  methods: {
    showPwd() {
      if (this.passwordType === 'password') {
        this.passwordType = ''
      } else {
        this.passwordType = 'password'
      }
      this.$nextTick(() => {
        this.$refs.password.focus()
      })
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          login(this.loginForm).then(res => {
            if (res.code === '0000') {
              localStorage.setItem('token', res.data.token)
              localStorage.setItem('username', res.data.username)
              this.$message.success('登录成功')
              this.$router.push({ path: this.redirect || '/dashboard' })
            } else {
              this.$message.error(res.message || '登录失败')
            }
          }).catch(() => {
            this.$message.error('登录请求失败')
          }).finally(() => {
            this.loading = false
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  width: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  overflow: hidden;
}
.login-card {
  width: 420px;
  padding: 20px 30px;
  border-radius: 16px;
}
.login-header {
  text-align: center;
  margin-bottom: 30px;
}
.system-icon {
  font-size: 56px;
  color: #409EFF;
  margin-bottom: 10px;
}
.system-title {
  font-size: 22px;
  color: #303133;
  margin: 0 0 6px 0;
  font-weight: 600;
}
.system-subtitle {
  font-size: 13px;
  color: #909399;
  margin: 0;
}
.login-form {
  margin-top: 20px;
}
.password-eye {
  cursor: pointer;
  color: #909399;
}
.tips {
  font-size: 12px;
  color: #909399;
  text-align: center;
  margin-top: 10px;
}
</style>
