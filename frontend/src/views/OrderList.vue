<template>
  <div class="order-list">
    <el-card>
      <h2>我的订单</h2>
      <el-table :data="orders" style="width: 100%" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column prop="toyName" label="玩具名称" width="150" />
        <el-table-column label="玩具类型" width="120">
          <template #default="{ row }">
            {{ getToyTypeName(row.toyType) }}
          </template>
        </el-table-column>
        <el-table-column label="成色" width="100">
          <template #default="{ row }">
            {{ getConditionName(row.toyCondition) }}
          </template>
        </el-table-column>
        <el-table-column prop="estimatedPrice" label="预估价格" width="120">
          <template #default="{ row }">
            ¥{{ row.estimatedPrice }}
          </template>
        </el-table-column>
        <el-table-column prop="finalPrice" label="最终价格" width="120">
          <template #default="{ row }">
            ¥{{ row.finalPrice || '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ getStatusName(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button
              v-if="row.status === 'PENDING'"
              type="danger"
              size="small"
              @click="handleCancel(row.id)"
            >
              取消
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUserOrders, cancelOrder } from '@/api'

const loading = ref(false)
const orders = ref([])

const loadOrders = async () => {
  try {
    loading.value = true
    const res = await getUserOrders()
    orders.value = res.data
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

const handleCancel = async (id) => {
  try {
    await ElMessageBox.confirm('确定要取消该订单吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await cancelOrder(id)
    ElMessage.success('订单已取消')
    loadOrders()
  } catch (e) {
    if (e !== 'cancel') {
      console.error(e)
    }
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

const getConditionName = (condition) => {
  const map = {
    NEW: '全新',
    LIKE_NEW: '九成新',
    GOOD: '良好',
    FAIR: '一般'
  }
  return map[condition] || condition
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
.order-list {
  padding: 20px;
}
.order-list h2 {
  margin-bottom: 20px;
}
</style>
