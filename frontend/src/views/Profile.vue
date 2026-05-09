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
        <el-form-item label="昵称">
          <el-input v-model="profileForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="profileForm.gender" placeholder="请选择性别" style="width: 100%">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="地址">
          <el-input v-model="profileForm.address" placeholder="请输入地址" />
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
  nickname: '',
  gender: '',
  address: ''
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
      nickname: profileForm.value.nickname,
      gender: profileForm.value.gender,
      address: profileForm.value.address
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
