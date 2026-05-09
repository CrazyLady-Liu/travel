<template>
  <div class="create-order">
    <el-card>
      <h2>创建回收订单</h2>
      <el-form :model="orderForm" label-width="120px" style="max-width: 600px; margin: 0 auto;">
        <el-form-item label="玩具名称">
          <el-input v-model="orderForm.toyName" placeholder="请输入玩具名称" />
        </el-form-item>
        <el-form-item label="玩具类型">
          <el-select v-model="orderForm.toyType" placeholder="请选择玩具类型" style="width: 100%">
            <el-option label="毛绒熊" value="PLUSH_BEAR" />
            <el-option label="毛绒兔" value="PLUSH_RABBIT" />
            <el-option label="毛绒猫" value="PLUSH_CAT" />
            <el-option label="毛绒狗" value="PLUSH_DOG" />
            <el-option label="其他" value="PLUSH_OTHER" />
          </el-select>
        </el-form-item>
        <el-form-item label="玩具成色">
          <el-select v-model="orderForm.toyCondition" placeholder="请选择玩具成色" style="width: 100%">
            <el-option label="全新" value="NEW" />
            <el-option label="九成新" value="LIKE_NEW" />
            <el-option label="良好" value="GOOD" />
            <el-option label="一般" value="FAIR" />
          </el-select>
        </el-form-item>
        <el-form-item label="使用年限">
          <el-input-number v-model="orderForm.toyAge" :min="0" :max="20" />
          <span style="margin-left: 10px;">年</span>
        </el-form-item>
        <el-form-item label="数量">
          <el-input-number v-model="orderForm.quantity" :min="1" :max="100" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="orderForm.description" type="textarea" :rows="3" placeholder="请描述玩具状况" />
        </el-form-item>
        <el-form-item label="取件地址">
          <el-input v-model="orderForm.pickupAddress" placeholder="请输入取件地址" />
        </el-form-item>
        <el-form-item label="取件时间">
          <el-date-picker
            v-model="orderForm.pickupTime"
            type="datetime"
            placeholder="选择取件时间"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="联系人">
          <el-input v-model="orderForm.contactName" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="orderForm.contactPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">提交订单</el-button>
          <el-button @click="router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createOrder } from '@/api'

const router = useRouter()
const loading = ref(false)

const orderForm = ref({
  toyName: '',
  toyType: '',
  toyCondition: '',
  toyAge: 1,
  quantity: 1,
  description: '',
  pickupAddress: '',
  pickupTime: null,
  contactName: '',
  contactPhone: ''
})

const handleSubmit = async () => {
  try {
    loading.value = true
    const data = {
      ...orderForm.value,
      pickupTime: orderForm.value.pickupTime ? orderForm.value.pickupTime.toISOString() : null
    }
    await createOrder(data)
    ElMessage.success('订单创建成功')
    router.push('/orders')
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.create-order {
  padding: 20px;
}
.create-order h2 {
  margin-bottom: 20px;
}
</style>
