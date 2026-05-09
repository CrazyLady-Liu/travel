<template>
  <el-container class="layout-container">
    <el-header class="header">
      <div class="header-content">
        <div class="logo-section">
          <el-icon :size="40" color="#66bb6a"><UserFilled /></el-icon>
          <h1 class="title">宠物遛弯</h1>
          <span class="subtitle">专业宠物服务平台</span>
        </div>
        <el-menu
          :default-active="activeMenu"
          mode="horizontal"
          router
          class="nav-menu"
          background-color="transparent"
          text-color="#555"
          active-text-color="#4caf50"
        >
          <el-menu-item index="/hall">
            <el-icon><Tickets /></el-icon>
            <span>接单大厅</span>
          </el-menu-item>
          <el-menu-item index="/publish">
            <el-icon><Plus /></el-icon>
            <span>发布遛弯</span>
          </el-menu-item>
          <el-menu-item index="/my-orders">
            <el-icon><Document /></el-icon>
            <span>我的订单</span>
          </el-menu-item>
          <el-menu-item index="/profile">
            <el-icon><User /></el-icon>
            <span>个人中心</span>
          </el-menu-item>
        </el-menu>
        <div class="user-section">
          <span class="welcome">欢迎，{{ userStore.userInfo?.nickname || '宠主' }}</span>
          <el-button type="primary" text @click="handleLogout" style="color: #e57373">
            <el-icon><SwitchButton /></el-icon>
            退出
          </el-button>
        </div>
      </div>
    </el-header>
    <el-main class="main-content">
      <div class="content-wrapper">
        <router-view />
      </div>
    </el-main>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { UserFilled, Tickets, Plus, Document, User, SwitchButton } from '@element-plus/icons-vue'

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
.layout-container {
  min-height: 100vh;
}

.header {
  background: linear-gradient(135deg, rgba(255,255,255,0.95) 0%, rgba(248,255,248,0.95) 100%);
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 20px rgba(102, 187, 106, 0.1);
  padding: 0;
  height: 70px;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
  padding: 0 24px;
}

.logo-section {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo-section .title {
  font-size: 22px;
  font-weight: 700;
  color: #43a047;
  margin: 0;
}

.logo-section .subtitle {
  font-size: 12px;
  color: #81c784;
  background: #e8f5e9;
  padding: 4px 10px;
  border-radius: 12px;
  font-weight: 500;
}

.nav-menu {
  flex: 1;
  justify-content: center;
  border-bottom: none;
}

.nav-menu .el-menu-item {
  font-weight: 500;
  transition: all 0.3s ease;
}

.nav-menu .el-menu-item:hover {
  background: rgba(129, 199, 132, 0.1);
}

.user-section {
  display: flex;
  align-items: center;
  gap: 16px;
}

.welcome {
  font-size: 14px;
  color: #666;
}

.main-content {
  padding: 30px 20px;
}

.content-wrapper {
  max-width: 1400px;
  margin: 0 auto;
}
</style>
