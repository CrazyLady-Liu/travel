<template>
  <div class="profile">
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="title">
            <el-icon><User /></el-icon>
            个人中心
          </span>
        </div>
      </template>
      
      <div class="profile-content">
        <div class="profile-info">
          <div class="user-avatar">
            <el-avatar :size="120">
              <el-icon :size="60"><UserFilled /></el-icon>
            </el-avatar>
            <div class="user-stats">
              <div class="stat-item">
                <span class="stat-value">{{ userStore.userInfo?.rating || '5.0' }}</span>
                <span class="stat-label">评分</span>
              </div>
              <div class="stat-item">
                <span class="stat-value">{{ userStore.userInfo?.totalOrders || 0 }}</span>
                <span class="stat-label">完成订单</span>
              </div>
            </div>
          </div>
          
          <el-form
            :model="profileForm"
            label-position="top"
            label-width="100px"
            style="flex: 1; max-width: 500px;"
          >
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
            
            <el-form-item label="个人简介">
              <el-input
                v-model="profileForm.bio"
                type="textarea"
                :rows="3"
                placeholder="介绍一下自己吧"
              />
            </el-form-item>
            
            <el-form-item>
              <el-button type="primary" size="large" @click="handleUpdate" :loading="loading" style="width: 200px">
                保存修改
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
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
  address: '',
  bio: ''
})

const loadProfile = async () => {
  try {
    const user = await getProfile()
    profileForm.value = {
      phone: user.phone,
      nickname: user.nickname || '',
      gender: user.gender || '',
      address: user.address || '',
      bio: user.bio || ''
    }
  } catch (error) {
    console.error('获取用户信息失败', error)
  }
}

const handleUpdate = async () => {
  loading.value = true
  try {
    const updatedUser = await updateProfile({
      nickname: profileForm.value.nickname,
      gender: profileForm.value.gender,
      address: profileForm.value.address,
      bio: profileForm.value.bio
    })
    userStore.setUserInfo(updatedUser)
    ElMessage.success('修改成功')
  } catch (error) {
    console.error('修改失败', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadProfile()
})
</script>

<style scoped>
.profile {
  min-height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  display: flex;
  align-items: center;
  gap: 8px;
}

.profile-content {
  padding: 20px 0;
}

.profile-info {
  display: flex;
  gap: 60px;
}

.user-avatar {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 24px;
}

.user-stats {
  display: flex;
  gap: 40px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  display: block;
  font-size: 28px;
  font-weight: bold;
  color: #409eff;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #999;
}

@media (max-width: 768px) {
  .profile-info {
    flex-direction: column;
    gap: 40px;
  }
  
  .user-avatar {
    width: 100%;
  }
}
</style>