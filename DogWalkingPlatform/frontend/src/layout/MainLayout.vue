<template>
  <el-container class="layout-container">
    <el-header>
      <div class="header-content">
        <div class="logo">
          <el-icon :size="32" color="#409eff"><Pets /></el-icon>
          <span>遛狗接单平台</span>
        </div>
        <el-menu
          :default-active="activeMenu"
          mode="horizontal"
          :ellipsis="false"
          router
          class="nav-menu"
          background-color="transparent"
          text-color="#333"
          active-text-color="#409eff"
        >
          <el-menu-item index="/hall">
            <el-icon><List /></el-icon>
            <span>接单大厅</span>
          </el-menu-item>
          <el-menu-item index="/publish">
            <el-icon><Plus /></el-icon>
            <span>发布订单</span>
          </el-menu-item>
          <el-menu-item index="/my-orders">
            <el-icon><Document /></el-icon>
            <span>我的订单</span>
          </el-menu-item>
          <el-menu-item index="/notifications">
            <el-icon><Bell /></el-icon>
            <span>消息通知</span>
            <el-badge v-if="unreadCount > 0" :value="unreadCount" class="notification-badge" />
          </el-menu-item>
          <el-menu-item index="/profile">
            <el-icon><User /></el-icon>
            <span>个人中心</span>
          </el-menu-item>
        </el-menu>
        <div class="user-info">
          <span>{{ userStore.userInfo?.nickname || userStore.userInfo?.phone }}</span>
          <el-button type="primary" text @click="handleLogout">退出</el-button>
        </div>
      </div>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { getUnreadCount } from '@/api'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)
const unreadCount = ref(0)

const loadUnreadCount = async () => {
  try {
    unreadCount.value = await getUnreadCount()
  } catch (error) {
    console.error('获取未读消息数失败', error)
  }
}

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
}

onMounted(() => {
  loadUnreadCount()
})
</script>

<style scoped>
.layout-container {
  min-height: 100vh;
  background: #f5f7fa;
}

.el-header {
  background: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0;
  height: 64px;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  height: 100%;
  padding: 0 20px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 20px;
  font-weight: bold;
  color: #409eff;
  margin-right: 40px;
}

.nav-menu {
  flex: 1;
  border-bottom: none;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 16px;
  color: #666;
}

.notification-badge {
  margin-left: 4px;
}

.el-main {
  max-width: 1400px;
  margin: 0 auto;
  width: 100%;
  padding: 24px 20px;
}
</style>