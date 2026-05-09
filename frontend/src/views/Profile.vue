<template>
  <div class="profile-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>个人中心</span>
        </div>
      </template>
      <el-form :model="profileForm" label-width="100px">
        <el-form-item label="手机号">
          <el-input v-model="profileForm.phone" disabled />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="profileForm.name" />
        </el-form-item>
        <el-form-item label="身份证号">
          <el-input v-model="profileForm.idCard" />
        </el-form-item>
        <el-form-item label="角色">
          <el-tag :type="profileForm.role === 'ADMIN' ? 'danger' : 'primary'">
            {{ profileForm.role === 'ADMIN' ? '管理员' : '普通用户' }}
          </el-tag>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleUpdate" :loading="loading">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getProfile, updateProfile } from '@/api'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const loading = ref(false)

const profileForm = ref({
  phone: '',
  name: '',
  idCard: '',
  role: ''
})

const loadProfile = async () => {
  try {
    const res = await getProfile()
    profileForm.value = { ...res.data }
  } catch (e) {
    ElMessage.error('获取用户信息失败')
  }
}

const handleUpdate = async () => {
  loading.value = true
  try {
    const res = await updateProfile({
      name: profileForm.value.name,
      idCard: profileForm.value.idCard
    })
    userStore.setUserInfo(res.data)
    ElMessage.success('修改成功')
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '修改失败')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadProfile()
})
</script>

<style scoped>
.profile-container {
  max-width: 600px;
  margin: 0 auto;
}
.card-header {
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
</style>
