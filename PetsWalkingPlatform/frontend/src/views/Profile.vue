<template>
  <div class="profile">
    <el-row :gutter="24">
      <el-col :xs="24" :md="8">
        <el-card class="info-card" shadow="never">
          <div class="user-header">
            <div class="user-avatar">
              <el-avatar :size="120" style="background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%)">
                <el-icon :size="60"><UserFilled /></el-icon>
              </el-avatar>
            </div>
            <div class="user-basic">
              <h2>{{ userStore.userInfo?.nickname || '宠主' }}</h2>
              <p class="phone">{{ userStore.userInfo?.phone }}</p>
            </div>
          </div>

          <div class="user-stats">
            <div class="stat-item">
              <span class="stat-value">{{ userStore.userInfo?.rating || 5.0 }}</span>
              <span class="stat-label">评分</span>
            </div>
            <div class="divider"></div>
            <div class="stat-item">
              <span class="stat-value">{{ userStore.userInfo?.orderCount || 0 }}</span>
              <span class="stat-label">完成订单</span>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :md="16">
        <el-card class="edit-card" shadow="never">
          <template #header>
            <div class="card-header">
              <el-icon :size="26" color="#66bb6a"><Setting /></el-icon>
              <span class="title">个人信息</span>
            </div>
          </template>

          <el-form
            :model="profileForm"
            label-position="top"
            style="max-width: 500px"
            size="large"
          >
            <el-form-item label="手机号">
              <el-input v-model="profileForm.phone" disabled />
            </el-form-item>

            <el-form-item label="昵称">
              <el-input v-model="profileForm.nickname" placeholder="请输入昵称" />
            </el-form-item>

            <el-form-item label="性别">
              <el-radio-group v-model="profileForm.gender">
                <el-radio label="男">小哥哥</el-radio>
                <el-radio label="女">小姐姐</el-radio>
              </el-radio-group>
            </el-form-item>

            <el-form-item label="地址">
              <el-input v-model="profileForm.address" placeholder="请输入您的地址" />
            </el-form-item>

            <el-form-item label="个人简介">
              <el-input
                v-model="profileForm.bio"
                type="textarea"
                :rows="3"
                placeholder="简单介绍一下自己吧"
              />
            </el-form-item>

            <el-form-item>
              <el-button
                type="primary"
                size="large"
                @click="handleUpdate"
                :loading="loading"
                style="background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%); border: none; width: 100%"
              >
                <el-icon><Check /></el-icon>
                保存修改
              </el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="pets-card" shadow="never" style="margin-top: 24px">
      <template #header>
        <div class="card-header">
          <el-icon :size="26" color="#ff9800"><UserFilled /></el-icon>
          <span class="title">我的宠物</span>
          <el-button type="primary" size="small" @click="showAddPetDialog = true" style="background: #ff9800">
            <el-icon><Plus /></el-icon>
            添加宠物
          </el-button>
        </div>
      </template>

      <el-empty v-if="myPets.length === 0" description="还没有添加宠物哦~" />

      <el-row :gutter="20" v-else>
        <el-col v-for="pet in myPets" :key="pet.id" :xs="24" :sm="12" :md="8">
          <el-card class="pet-card" shadow="hover">
            <div class="pet-header">
              <div class="pet-avatar">
                <el-icon :size="36" color="#fff"><UserFilled /></el-icon>
              </div>
              <div class="pet-info">
                <h3>{{ pet.petName }}</h3>
                <p>{{ pet.petType }}{{ pet.breed ? ` · ${pet.breed}` : '' }}</p>
              </div>
            </div>
            <div class="pet-details">
              <span v-if="pet.gender" class="detail-tag">{{ pet.gender === '公' ? '弟弟' : '妹妹' }}</span>
              <span v-if="pet.age" class="detail-tag">{{ pet.age }} 岁</span>
            </div>
            <p v-if="pet.personality" class="pet-personality">{{ pet.personality }}</p>
          </el-card>
        </el-col>
      </el-row>
    </el-card>

    <el-dialog v-model="showAddPetDialog" title="添加宠物" width="480px">
      <el-form :model="newPet" label-position="top" size="large">
        <el-form-item label="宠物名字">
          <el-input v-model="newPet.petName" placeholder="宠物名字" />
        </el-form-item>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="类型">
              <el-select v-model="newPet.petType" placeholder="选择类型" style="width: 100%">
                <el-option label="狗狗" value="狗" />
                <el-option label="猫咪" value="猫" />
                <el-option label="其他" value="其他" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="品种">
              <el-input v-model="newPet.breed" placeholder="品种" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="年龄">
              <el-input-number v-model="newPet.age" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别">
              <el-select v-model="newPet.gender" placeholder="选择性别" style="width: 100%">
                <el-option label="公" value="公" />
                <el-option label="母" value="母" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="性格特点">
          <el-input
            v-model="newPet.personality"
            type="textarea"
            :rows="2"
            placeholder="描述一下宠物的性格"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddPetDialog = false">取消</el-button>
        <el-button type="primary" @click="handleAddPet" style="background: #66bb6a; border: none">
          保存
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { getProfile, updateProfile, getMyPets, createPet } from '@/api'
import { useUserStore } from '@/stores/user'
import { UserFilled, Setting, Check, Plus } from '@element-plus/icons-vue'

const userStore = useUserStore()

const loading = ref(false)
const showAddPetDialog = ref(false)
const myPets = ref([])

const profileForm = ref({
  phone: '',
  nickname: '',
  gender: '',
  address: '',
  bio: ''
})

const newPet = reactive({
  petName: '',
  petType: '',
  breed: '',
  age: null,
  gender: '',
  personality: ''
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
    console.error(error)
  }
}

const handleUpdate = async () => {
  loading.value = true
  try {
    const updatedUser = await updateProfile(profileForm.value)
    userStore.setUserInfo(updatedUser)
    ElMessage.success('保存成功！')
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const loadPets = async () => {
  try {
    myPets.value = await getMyPets()
  } catch (error) {
    console.error(error)
  }
}

const handleAddPet = async () => {
  if (!newPet.petName || !newPet.petType) {
    ElMessage.warning('请填写宠物名字和类型')
    return
  }

  try {
    await createPet(newPet)
    ElMessage.success('添加宠物成功！')
    showAddPetDialog.value = false
    Object.assign(newPet, { petName: '', petType: '', breed: '', age: null, gender: '', personality: '' })
    loadPets()
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadProfile()
  loadPets()
})
</script>

<style scoped>
.profile {
  min-height: 100%;
}

.info-card, .edit-card, .pets-card {
  border-radius: 16px;
  border: 1px solid #dcedc8;
  background: rgba(255, 255, 255, 0.95);
}

.user-header {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding: 20px 0;
}

.user-avatar {
  margin-bottom: 16px;
}

.user-basic h2 {
  font-size: 22px;
  color: #333;
  margin: 0 0 6px;
  font-weight: 700;
}

.user-basic .phone {
  font-size: 13px;
  color: #888;
  margin: 0;
}

.user-stats {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #f1f8e9;
}

.stat-item {
  text-align: center;
  padding: 0 24px;
}

.stat-value {
  display: block;
  font-size: 32px;
  font-weight: 700;
  color: #43a047;
}

.stat-label {
  font-size: 13px;
  color: #888;
}

.divider {
  width: 1px;
  height: 40px;
  background: #dcedc8;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 10px;
}

.title {
  font-size: 19px;
  font-weight: 700;
  color: #2e7d32;
}

.pets-card {
  margin-top: 24px;
}

.pet-card {
  border-radius: 12px;
  border: 1px solid #ffe0b2;
  background: linear-gradient(135deg, #fffde7 0%, #fff8e1 100%);
  margin-bottom: 20px;
}

.pet-header {
  display: flex;
  gap: 12px;
  align-items: center;
}

.pet-avatar {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, #ffb74d 0%, #ff9800 100%);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.pet-info h3 {
  font-size: 18px;
  color: #333;
  margin: 0 0 4px;
  font-weight: 600;
}

.pet-info p {
  font-size: 13px;
  color: #888;
  margin: 0;
}

.pet-personality {
  margin-top: 10px;
  padding: 8px 12px;
  background: #fff9c4;
  border-radius: 8px;
  font-size: 12px;
  color: #ff8f00;
}

.detail-tag {
  display: inline-block;
  background: #f1f8e9;
  padding: 4px 10px;
  border-radius: 8px;
  font-size: 12px;
  color: #689f38;
  margin-right: 8px;
}
</style>
