<template>
  <div class="publish-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>发布订单</span>
        </div>
      </template>
      <el-form :model="orderForm" label-width="120px">
        <el-form-item label="宠物名字" required>
          <el-input v-model="orderForm.petName" placeholder="请输入宠物名字" />
        </el-form-item>
        <el-form-item label="宠物类型" required>
          <el-select v-model="orderForm.petType" placeholder="请选择宠物类型" style="width: 100%">
            <el-option label="狗" value="狗" />
            <el-option label="猫" value="猫" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="品种">
          <el-input v-model="orderForm.petBreed" placeholder="请输入品种" />
        </el-form-item>
        <el-form-item label="年龄">
          <el-input-number v-model="orderForm.petAge" :min="0" placeholder="岁" style="width: 100%" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="orderForm.petGender" placeholder="请选择性别" style="width: 100%">
            <el-option label="公" value="公" />
            <el-option label="母" value="母" />
          </el-select>
        </el-form-item>
        <el-form-item label="体重(kg)">
          <el-input-number v-model="orderForm.petWeight" :min="0" :precision="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="服务地址" required>
          <el-input v-model="orderForm.address" placeholder="请输入服务地址" />
        </el-form-item>
        <el-form-item label="遛狗日期" required>
          <el-date-picker
            v-model="orderForm.walkDate"
            type="date"
            placeholder="选择日期"
            style="width: 100%"
            :disabled-date="disabledDate"
          />
        </el-form-item>
        <el-form-item label="遛狗时间" required>
          <el-input v-model="orderForm.walkTime" placeholder="例如：09:00-10:00" />
        </el-form-item>
        <el-form-item label="时长(分钟)" required>
          <el-input-number v-model="orderForm.duration" :min="15" :step="15" style="width: 100%" />
        </el-form-item>
        <el-form-item label="酬金(元)" required>
          <el-input-number v-model="orderForm.reward" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input
            v-model="orderForm.remark"
            type="textarea"
            :rows="4"
            placeholder="请输入备注信息，例如宠物习性、注意事项等"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handlePublish" :loading="loading">发布订单</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { publishOrder } from '@/api'

const router = useRouter()
const loading = ref(false)

const orderForm = ref({
  petName: '',
  petType: '',
  petBreed: '',
  petAge: null,
  petGender: '',
  petWeight: null,
  address: '',
  walkDate: null,
  walkTime: '',
  duration: 60,
  reward: 50,
  remark: ''
})

const disabledDate = (time) => {
  return time.getTime() < Date.now() - 8.64e7
}

const handlePublish = async () => {
  if (!orderForm.value.petName || !orderForm.value.petType || !orderForm.value.address || 
      !orderForm.value.walkDate || !orderForm.value.walkTime || !orderForm.value.duration || !orderForm.value.reward) {
    ElMessage.warning('请填写必填项')
    return
  }
  loading.value = true
  try {
    await publishOrder(orderForm.value)
    ElMessage.success('发布成功')
    router.push('/my-orders')
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '发布失败')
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
    petWeight: null,
    address: '',
    walkDate: null,
    walkTime: '',
    duration: 60,
    reward: 50,
    remark: ''
  }
}
</script>

<style scoped>
.publish-container {
  max-width: 700px;
  margin: 0 auto;
}
.card-header {
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
</style>
