<template>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <div class="logo-icon">
          <el-icon :size="72" color="#66bb6a"><UserFilled /></el-icon>
        </div>
        <h1>宠物遛弯</h1>
        <p>专业宠物服务平台 · 让爱宠无忧出行</p>
      </div>

      <el-tabs v-model="activeTab" class="login-tabs" stretch>
        <el-tab-pane label="登录" name="login">
          <el-form :model="loginForm" label-position="top" size="large">
            <el-form-item label="手机号">
              <el-input
                v-model="loginForm.phone"
                placeholder="请输入手机号"
                prefix-icon="Phone"
                maxlength="11"
              />
            </el-form-item>
            <el-form-item label="密码">
              <el-input
                v-model="loginForm.password"
                type="password"
                placeholder="请输入密码"
                prefix-icon="Lock"
                show-password
                @keyup.enter="handleLogin"
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                @click="handleLogin"
                :loading="loading"
                style="width: 100%; background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%); border: none"
              >
                登 录
              </el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>

        <el-tab-pane label="注册" name="register">
          <el-form :model="registerForm" label-position="top" size="large">
            <el-form-item label="手机号">
              <el-input
                v-model="registerForm.phone"
                placeholder="请输入手机号"
                prefix-icon="Phone"
                maxlength="11"
              />
            </el-form-item>
            <el-form-item label="密码">
              <el-input
                v-model="registerForm.password"
                type="password"
                placeholder="请设置密码"
                prefix-icon="Lock"
                show-password
              />
            </el-form-item>
            <el-form-item label="昵称">
              <el-input
                v-model="registerForm.nickname"
                placeholder="给您起个昵称"
                prefix-icon="User"
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                @click="handleRegister"
                :loading="loading"
                style="width: 100%; background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%); border: none"
              >
                注 册
              </el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>

      <div class="test-accounts">
        <p class="title"><el-icon><InfoFilled /></el-icon> 测试账号</p>
        <div class="account-list">
          <div class="account-item">
            <span class="label">账号1：</span>
            <span class="value">13900000001 / 123456</span>
          </div>
          <div class="account-item">
            <span class="label">账号2：</span>
            <span class="value">13900000002 / 123456</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login, register } from '@/api'
import { useUserStore } from '@/stores/user'
import { UserFilled, InfoFilled, Phone, Lock, User } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()

const activeTab = ref('login')
const loading = ref(false)

const loginForm = ref({
  phone: '',
  password: ''
})

const registerForm = ref({
  phone: '',
  password: '',
  nickname: ''
})

const handleLogin = async () => {
  if (!loginForm.value.phone || !loginForm.value.password) {
    ElMessage.warning('请填写完整信息')
    return
  }

  loading.value = true
  try {
    const res = await login(loginForm.value)
    userStore.setToken(res.token)
    userStore.setUserInfo(res.userInfo)
    ElMessage.success('登录成功，欢迎回到宠物遛弯！')
    router.push('/')
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleRegister = async () => {
  if (!registerForm.value.phone || !registerForm.value.password || !registerForm.value.nickname) {
    ElMessage.warning('请填写完整信息')
    return
  }

  loading.value = true
  try {
    const res = await register(registerForm.value)
    userStore.setToken(res.token)
    userStore.setUserInfo(res.userInfo)
    ElMessage.success('注册成功，欢迎加入宠物遛弯！')
    router.push('/')
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #e8f5e9 0%, #fff8e1 50%, #fce4ec 100%);
  padding: 20px;
}

.login-card {
  background: rgba(255, 255, 255, 0.98);
  border-radius: 24px;
  box-shadow: 0 20px 60px rgba(102, 187, 106, 0.15);
  padding: 48px 40px;
  width: 100%;
  max-width: 420px;
}

.login-header {
  text-align: center;
  margin-bottom: 32px;
}

.logo-icon {
  width: 100px;
  height: 100px;
  background: linear-gradient(135deg, #e8f5e9 0%, #c8e6c9 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  box-shadow: 0 8px 24px rgba(102, 187, 106, 0.2);
}

.login-header h1 {
  font-size: 26px;
  color: #43a047;
  margin: 0 0 8px;
  font-weight: 700;
}

.login-header p {
  font-size: 14px;
  color: #81c784;
  margin: 0;
}

.login-tabs {
  margin-bottom: 8px;
}

.login-tabs :deep(.el-tabs__item.is-active) {
  color: #43a047;
  font-weight: 600;
}

.login-tabs :deep(.el-tabs__active-bar) {
  background: #43a047;
}

.test-accounts {
  margin-top: 32px;
  padding: 20px;
  background: linear-gradient(135deg, #f1f8e9 0%, #fffde7 100%);
  border-radius: 12px;
  border: 1px solid #dcedc8;
}

.test-accounts .title {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #689f38;
  margin: 0 0 12px;
  font-weight: 600;
}

.account-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.account-item {
  font-size: 12px;
  color: #555;
}

.account-item .label {
  color: #7cb342;
  font-weight: 500;
}

.account-item .value {
  color: #333;
  font-family: monospace;
}
</style>
