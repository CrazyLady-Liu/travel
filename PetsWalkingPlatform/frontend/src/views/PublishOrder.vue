<template>
  <div class="publish-order">
    <el-card class="main-card" shadow="never">
      <template #header>
        <div class="card-header">
          <el-icon :size="28" color="#66bb6a"><Plus /></el-icon>
          <span class="title">发布遛弯订单</span>
        </div>
      </template>

      <el-form
        :model="orderForm"
        label-position="top"
        label-width="100px"
        style="max-width: 700px; margin: 0 auto"
        size="large"
      >
        <el-divider content-position="left">
          <span class="divider-title">🐾 宠物信息</span>
        </el-divider>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="宠物名字" required>
              <el-input v-model="orderForm.petName" placeholder="请输入宠物名字" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="宠物类型" required>
              <el-select v-model="orderForm.petType" placeholder="请选择" style="width: 100%">
                <el-option label="狗狗 🐕" value="狗" />
                <el-option label="猫咪 🐱" value="猫" />
                <el-option label="其他 🐾" value="其他" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="品种">
              <el-input v-model="orderForm.petBreed" placeholder="如：金毛、布偶" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="年龄（岁）">
              <el-input-number v-model="orderForm.petAge" :min="0" :max="30" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="性别">
              <el-select v-model="orderForm.petGender" placeholder="选择" style="width: 100%">
                <el-option label="弟弟" value="公" />
                <el-option label="妹妹" value="母" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="性格描述">
          <el-input
            v-model="orderForm.petPersonality"
            type="textarea"
            :rows="2"
            placeholder="描述下宠物的性格特点，如：活泼好动、安静粘人等"
          />
        </el-form-item>

        <el-form-item label="特殊需求">
          <el-input
            v-model="orderForm.petSpecialNeeds"
            type="textarea"
            :rows="2"
            placeholder="其他需要说明的特殊需求"
          />
        </el-form-item>

        <el-divider content-position="left">
          <span class="divider-title">📅 服务信息</span>
        </el-divider>

        <el-form-item label="订单标题" required>
          <el-input v-model="orderForm.orderTitle" placeholder="简短描述，如：下午遛弯30分钟" />
        </el-form-item>

        <el-form-item label="详细说明">
          <el-input
            v-model="orderForm.description"
            type="textarea"
            :rows="3"
            placeholder="详细说明遛弯需求，如：小区附近遛弯、需要牵绳等"
          />
        </el-form-item>

        <el-form-item label="服务地址" required>
          <el-input v-model="orderForm.serviceAddress" placeholder="请输入详细地址" />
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
              <el-select v-model="orderForm.duration" placeholder="选择时长" style="width: 100%">
                <el-option label="30 分钟" :value="30" />
                <el-option label="45 分钟" :value="45" />
                <el-option label="60 分钟" :value="60" />
                <el-option label="90 分钟" :value="90" />
                <el-option label="120 分钟" :value="120" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="酬劳（元）" required>
              <el-input-number v-model="orderForm.reward" :min="10" :precision="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="备注">
          <el-input
            v-model="orderForm.publishRemark"
            type="textarea"
            :rows="2"
            placeholder="其他备注信息"
          />
        </el-form-item>

        <el-form-item>
          <div class="button-group">
            <el-button type="primary" size="large" @click="handlePublish" :loading="loading" class="submit-btn">
              <el-icon><Promotion /></el-icon>
              发布订单
            </el-button>
            <el-button size="large" @click="handleReset">
              重置
            </el-button>
          </div>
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
import { Plus, Promotion } from '@element-plus/icons-vue'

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
  orderTitle: '',
  description: '',
  serviceAddress: '',
  serviceDate: '',
  startTime: '',
  duration: 60,
  reward: 50,
  publishRemark: ''
})

const disabledDate = (time) => {
  return time.getTime() < Date.now() - 8.64e7
}

const handlePublish = async () => {
  const requiredFields = ['petName', 'petType', 'orderTitle', 'serviceAddress', 'serviceDate', 'startTime', 'duration', 'reward']
  const missing = requiredFields.filter(f => !orderForm.value[f])

  if (missing.length > 0) {
    ElMessage.warning('请填写所有必填项哦~')
    return
  }

  loading.value = true
  try {
    await createOrder(orderForm.value)
    ElMessage.success('订单发布成功！等待接单~')
    router.push('/my-orders')
  } catch (error) {
    console.error(error)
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
    orderTitle: '',
    description: '',
    serviceAddress: '',
    serviceDate: '',
    startTime: '',
    duration: 60,
    reward: 50,
    publishRemark: ''
  }
}
</script>

<style scoped>
.publish-order {
  min-height: 100%;
}

.main-card {
  border-radius: 16px;
  border: 1px solid #dcedc8;
  background: rgba(255, 255, 255, 0.95);
}

.card-header {
  display: flex;
  align-items: center;
  gap: 10px;
}

.title {
  font-size: 20px;
  font-weight: 700;
  color: #2e7d32;
}

.divider-title {
  font-size: 15px;
  font-weight: 600;
  color: #43a047;
}

.button-group {
  display: flex;
  gap: 16px;
  justify-content: center;
  padding-top: 20px;
}

.submit-btn {
  background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%);
  border: none;
  min-width: 180px;
}
</style>
