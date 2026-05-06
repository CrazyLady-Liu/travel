<template>
  <div class="login-container">
    <el-card class="login-card">
      <template #header>
        <h2>员工加班打车报销系统</h2>
      </template>
      <el-form :model="loginForm" label-width="80px">
        <el-form-item label="账号">
          <el-input v-model="loginForm.account" placeholder="请输入工号或手机号" />
        </el-form-item>
        <el-form-item label="验证码">
          <el-input v-model="loginForm.code" placeholder="请输入6位验证码" style="width: 200px; margin-right: 10px;" />
          <el-button @click="handleSendCode" :disabled="countdown > 0">
            {{ countdown > 0 ? `${countdown}s后重发` : '发送验证码' }}
          </el-button>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" style="width: 100%;">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="tips">
        <p>测试账号：001 / 002 / 003</p>
        <p>验证码：任意6位数字</p>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { authApi } from '@/api'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const loginForm = reactive({
  account: '',
  code: ''
})

const countdown = ref(0)

const handleSendCode = async () => {
  if (!loginForm.account) {
    ElMessage.warning('请先输入账号')
    return
  }
  try {
    await authApi.sendCode({ phone: loginForm.account })
    ElMessage.success('验证码已发送（测试环境使用任意6位数字）')
    countdown.value = 60
    const timer = setInterval(() => {
      countdown.value--
      if (countdown.value <= 0) {
        clearInterval(timer)
      }
    }, 1000)
  } catch (error) {
    console.error('发送验证码失败', error)
  }
}

const handleLogin = async () => {
  if (!loginForm.account || !loginForm.code) {
    ElMessage.warning('请填写完整信息')
    return
  }
  try {
    const res = await authApi.login(loginForm)
    userStore.setToken(res.data.token)
    userStore.setUser(res.data.user)
    ElMessage.success('登录成功')
    router.push('/')
  } catch (error) {
    console.error('登录失败', error)
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  width: 450px;
}

.login-card h2 {
  text-align: center;
  margin: 0;
}

.tips {
  margin-top: 20px;
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
  font-size: 12px;
  color: #909399;
}

.tips p {
  margin: 5px 0;
}
</style>
