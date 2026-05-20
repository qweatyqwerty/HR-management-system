<template>
  <div class="app-wrapper">
    <Sidebar />
    <div class="main-container">
      <AppHeader />
      <div class="app-main">
        <transition name="fade-transform" mode="out-in">
          <router-view />
        </transition>
      </div>
    </div>
  </div>
</template>

<script>
import Sidebar from './components/Sidebar.vue';
import AppHeader from './components/Header.vue';

export default {
  name: 'Layout',
  components: {
    Sidebar,
    AppHeader
  }
}
</script>

<style scoped>
.app-wrapper {
  position: relative;
  height: 100vh;
  width: 100%;
}
.main-container {
  min-height: 100%;
  margin-left: 210px;
  transition: margin-left 0.3s;
  background: #f0f2f5;
}
.app-main {
  min-height: calc(100vh - 60px);
  padding: 20px;
  box-sizing: border-box;
}
.fade-transform-leave-active,
.fade-transform-enter-active {
  transition: all 0.3s;
}
.fade-transform-enter {
  opacity: 0;
  transform: translateX(-20px);
}
.fade-transform-leave-to {
  opacity: 0;
  transform: translateX(20px);
}
</style>
