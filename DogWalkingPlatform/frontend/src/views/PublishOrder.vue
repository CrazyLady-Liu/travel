<template>
  <div class="publish-order">
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="title">
            <el-icon><Plus /></el-icon>
            发布订单
          </span>
        </div>
      </template>
      
      <el-form
        :model="orderForm"
        label-position="top"
        label-width="100px"
        style="max-width: 700px; margin: 0 auto;"
      >
        <el-divider content-position="left">宠物信息</el-divider>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="宠物名字" required>
              <el-input v-model="orderForm.petName" placeholder="请输入宠物名字" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="宠物类型" required>
              <el-select v-model="orderForm.petType" placeholder="请选择宠物类型" style="width: 100%">
                <el-option label="狗" value="狗" />
                <el-option label="猫" value="猫" />
                <el-option label="其他" value="其他" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="品种">
              <el-input v-model="orderForm.petBreed" placeholder="请输入品种" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="年龄（岁）">
              <el-input-number v-model="orderForm.petAge" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="性别">
              <el-select v-model="orderForm.petGender" placeholder="请选择" style="width: 100%">
                <el-option label="公" value="公" />
                <el-option label="母" value="母" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="性格描述">
          <el-input
            v-model="orderForm.petPersonality"
            type="textarea"
            :rows="2"
            placeholder="请描述宠物的性格特点"
          />
        </el-form-item>
        
        <el-form-item label="特殊需求">
          <el-input
            v-model="orderForm.petSpecialNeeds"
            type="textarea"
            :rows="2"
            placeholder="请描述宠物的特殊需求"
          />
        </el-form-item>
        
        <el-divider content-position="left">服务信息</el-divider>
        
        <el-form-item label="订单标题" required>
          <el-input v-model="orderForm.title" placeholder="请输入订单标题，如：下午遛狗服务" />
        </el-form-item>
        
        <el-form-item label="服务描述">
          <el-input
            v-model="orderForm.description"
            type="textarea"
            :rows="3"
            placeholder="请详细描述服务内容"
          />
        </el-form-item>
        
        <el-form-item label="服务地址" required>
          <el-input v-model="orderForm.address" placeholder="请输入服务地址" />
        </el-form-item>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="服务日期" required>
              <el-date-picker
                v-model="orderForm.serviceDate"
                type="date"
                placeholder="选择日期"
                style="width: 100%"
                :disabled-date="disabledDate"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始时间" required>
              <el-time-picker
                v-model="orderForm.startTime"
                placeholder="选择时间"
                style="width: 100%"
                format="HH:mm"
                value-format="HH:mm"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="服务时长（分钟）" required>
              <el-input-number v-model="orderForm.duration" :min="15" :step="15" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="酬劳（元）" required>
              <el-input-number v-model="orderForm.reward" :min="1" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item>
          <el-button type="primary" size="large" @click="handlePublish" :loading="loading" style="width: 200px">
            发布订单
          </el-button>
          <el-button size="large" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { createOrder } from '@/api'
import { useRouter } from 'vue-router'

const router = useRouter()
const loading = ref(false)

const orderForm = ref({
  petName: '',
  petType: '',
  petBreed: '',
  petAge: null,
  petGender: '',
  petPersonality: '',
  petSpecialNeeds: '',
  title: '',
  description: '',
  address: '',
  serviceDate: '',
  startTime: '',
  duration: 60,
  reward: 50
})

const disabledDate = (time) => {
  return time.getTime() < Date.now() - 8.64e7
}

const handlePublish = async () => {
  const requiredFields = [
    'petName', 'petType', 'title', 'address',
    'serviceDate', 'startTime', 'duration', 'reward'
  ]
  
  const missingFields = requiredFields.filter(field => !orderForm.value[field])
  
  if (missingFields.length > 0) {
    ElMessage.warning('请填写所有必填项')
    return
  }
  
  loading.value = true
  try {
    await createOrder(orderForm.value)
    ElMessage.success('发布成功')
    router.push('/my-orders')
  } catch (error) {
    console.error('发布失败', error)
  } finally {
    loading.value = false
  }
}

const handleReset = () => {
  orderForm.value = {
    petName: '',
    petType: '',
    petBreed: '',
    petAge: null,
    petGender: '',
    petPersonality: '',
    petSpecialNeeds: '',
    title: '',
    description: '',
    address: '',
    serviceDate: '',
    startTime: '',
    duration: 60,
    reward: 50
  }
}
</script>

<style scoped>
.publish-order {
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

:deep(.el-divider__text) {
  font-size: 14px;
  color: #999;
  padding: 0 12px;
}
</style>