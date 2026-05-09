<template>
  <el-container class="layout">
    <el-header>
      <div class="header-content">
        <div class="logo">🏢 物业外来人员来访登记系统</div>
        <el-menu
          :default-active="activeMenu"
          mode="horizontal"
          :ellipsis="false"
          router
        >
          <el-menu-item index="/register">来访登记</el-menu-item>
          <el-menu-item index="/records">来访记录</el-menu-item>
        </el-menu>
        <div class="user-info">
          <span>{{ userStore.userInfo?.name }}</span>
          <el-button type="text" @click="handleLogout">退出</el-button>
        </div>
      </div>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
}
.el-header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0;
}
.header-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  height: 100%;
}
.logo {
  font-size: 20px;
  font-weight: bold;
  margin-right: 40px;
}
.user-info {
  margin-left: auto;
  display: flex;
  align-items: center;
  gap: 15px;
}
.el-main {
  max-width: 1400px;
  margin: 0 auto;
  width: 100%;
}
</style>
