<template>
  <el-container class="layout">
    <el-header>
      <div class="header-content">
        <div class="logo">🐾 遛狗接单</div>
        <el-menu
          :default-active="activeMenu"
          mode="horizontal"
          :ellipsis="false"
          router
          class="nav-menu"
        >
          <el-menu-item index="/hall">接单大厅</el-menu-item>
          <el-menu-item index="/publish">发布订单</el-menu-item>
          <el-menu-item index="/my-orders">我的订单</el-menu-item>
          <el-menu-item index="/notifications">消息通知</el-menu-item>
          <el-menu-item index="/profile">个人中心</el-menu-item>
        </el-menu>
        <div class="user-info">
          <span class="user-name">{{ userStore.userInfo?.nickname || userStore.userInfo?.phone }}</span>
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
  background: #f0f8ff;
}
.el-header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(33, 150, 243, 0.15);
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
  color: #1976d2;
}
.nav-menu {
  flex: 1;
  border-bottom: none;
}
.user-info {
  margin-left: auto;
  display: flex;
  align-items: center;
  gap: 15px;
}
.user-name {
  color: #1976d2;
  font-weight: 500;
}
.el-main {
  max-width: 1400px;
  margin: 0 auto;
  width: 100%;
  padding: 20px 0;
}
</style>
