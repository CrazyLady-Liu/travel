<template>
  <el-container class="layout-container">
    <el-header class="layout-header">
      <div class="header-left">
        <h2>员工加班打车报销系统</h2>
      </div>
      <div class="header-right">
        <span>欢迎，{{ userStore.user?.name || userStore.user?.employeeNo }}</span>
        <el-button type="text" @click="handleLogout">退出</el-button>
      </div>
    </el-header>
    <el-container>
      <el-aside width="200px">
        <el-menu
          :default-active="$route.path"
          router
          class="el-menu-vertical"
          background-color="#545c64"
          text-color="#fff"
          active-text-color="#ffd04b"
        >
          <el-menu-item index="/overtime">
            <el-icon><Document /></el-icon>
            <span>加班记录</span>
          </el-menu-item>
          <el-menu-item index="/reimbursement">
            <el-icon><Tickets /></el-icon>
            <span>报销申请</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { authApi } from '@/api'
import { Document, Tickets } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const fetchUserInfo = async () => {
  try {
    const res = await authApi.getUserInfo()
    userStore.setUser(res.data)
  } catch (error) {
    console.error('获取用户信息失败', error)
  }
}

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
  ElMessage.success('退出成功')
}

onMounted(() => {
  if (!userStore.user) {
    fetchUserInfo()
  }
})
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.layout-header {
  background-color: #409eff;
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left h2 {
  margin: 0;
  font-size: 20px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 20px;
}

.header-right .el-button {
  color: white;
}

.layout-main {
  background-color: #f0f2f5;
  padding: 20px;
}
</style>
