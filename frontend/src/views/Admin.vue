<template>
  <div class="admin">
    <el-card>
      <h2>订单管理</h2>
      <el-table :data="orders" style="width: 100%" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="150" />
        <el-table-column prop="toyName" label="玩具名称" width="120" />
        <el-table-column label="玩具类型" width="100">
          <template #default="{ row }">
            {{ getToyTypeName(row.toyType) }}
          </template>
        </el-table-column>
        <el-table-column prop="estimatedPrice" label="预估价格" width="100">
          <template #default="{ row }">¥{{ row.estimatedPrice }}</template>
        </el-table-column>
        <el-table-column prop="finalPrice" label="最终价格" width="100">
          <template #default="{ row }">¥{{ row.finalPrice || '-' }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ getStatusName(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="170" />
        <el-table-column label="操作" width="400" fixed="right">
          <template #default="{ row }">
            <template v-if="row.status === 'PENDING'">
              <el-input
                v-model="priceMap[row.id]"
                type="number"
                placeholder="最终价格"
                style="width: 100px; margin-right: 10px;"
                size="small"
              />
              <el-button type="primary" size="small" @click="handleSetPrice(row)">估价</el-button>
            </template>
            <template v-else-if="row.status === 'PRICED'">
              <el-input
                v-model="pickupAddressMap[row.id]"
                placeholder="取件地址"
                style="width: 120px; margin-right: 5px;"
                size="small"
              />
              <el-date-picker
                v-model="pickupTimeMap[row.id]"
                type="datetime"
                placeholder="取件时间"
                size="small"
                style="width: 160px; margin-right: 5px;"
              />
              <el-button type="primary" size="small" @click="handleSchedulePickup(row)">预约取件</el-button>
            </template>
            <template v-else-if="row.status === 'PICKUP_SCHEDULED'">
              <el-button type="success" size="small" @click="handleMarkPickedUp(row)">已取件</el-button>
            </template>
            <template v-else-if="row.status === 'PICKED_UP'">
              <el-button type="success" size="small" @click="handleComplete(row)">完成</el-button>
            </template>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { getAllOrders, updateOrderPrice, schedulePickup, markAsPickedUp, completeOrder } from '@/api'

const loading = ref(false)
const orders = ref([])
const priceMap = reactive({})
const pickupAddressMap = reactive({})
const pickupTimeMap = reactive({})

const loadOrders = async () => {
  try {
    loading.value = true
    const res = await getAllOrders()
    orders.value = res.data
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

const handleSetPrice = async (row) => {
  try {
    if (!priceMap[row.id]) {
      ElMessage.warning('请输入最终价格')
      return
    }
    await updateOrderPrice(row.id, { finalPrice: priceMap[row.id] })
    ElMessage.success('估价成功')
    loadOrders()
  } catch (e) {
    console.error(e)
  }
}

const handleSchedulePickup = async (row) => {
  try {
    if (!pickupAddressMap[row.id] || !pickupTimeMap[row.id]) {
      ElMessage.warning('请填写取件地址和时间')
      return
    }
    await schedulePickup(row.id, {
      pickupAddress: pickupAddressMap[row.id],
      pickupTime: pickupTimeMap[row.id].toISOString()
    })
    ElMessage.success('取件预约成功')
    loadOrders()
  } catch (e) {
    console.error(e)
  }
}

const handleMarkPickedUp = async (row) => {
  try {
    await markAsPickedUp(row.id)
    ElMessage.success('已标记为已取件')
    loadOrders()
  } catch (e) {
    console.error(e)
  }
}

const handleComplete = async (row) => {
  try {
    await completeOrder(row.id)
    ElMessage.success('订单已完成')
    loadOrders()
  } catch (e) {
    console.error(e)
  }
}

const getToyTypeName = (type) => {
  const map = {
    PLUSH_BEAR: '毛绒熊',
    PLUSH_RABBIT: '毛绒兔',
    PLUSH_CAT: '毛绒猫',
    PLUSH_DOG: '毛绒狗',
    PLUSH_OTHER: '其他'
  }
  return map[type] || type
}

const getStatusName = (status) => {
  const map = {
    PENDING: '待处理',
    PRICED: '已估价',
    PICKUP_SCHEDULED: '待取件',
    PICKED_UP: '已取件',
    COMPLETED: '已完成',
    CANCELLED: '已取消'
  }
  return map[status] || status
}

const getStatusType = (status) => {
  const map = {
    PENDING: 'warning',
    PRICED: 'primary',
    PICKUP_SCHEDULED: 'info',
    PICKED_UP: 'success',
    COMPLETED: 'success',
    CANCELLED: 'danger'
  }
  return map[status] || ''
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
.admin {
  padding: 20px;
}
.admin h2 {
  margin-bottom: 20px;
}
</style>
