<template>
  <div class="hall-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>接单大厅</span>
          <el-button type="primary" @click="loadOrders" :icon="Refresh">刷新</el-button>
        </div>
      </template>
      <div v-loading="loading" class="orders-list">
        <el-empty v-if="orders.length === 0 && !loading" description="暂无待接订单" />
        <el-row :gutter="20">
          <el-col v-for="order in orders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
            <el-card class="order-card" shadow="hover">
              <div class="order-header">
                <span class="pet-name">{{ order.petName }}</span>
                <el-tag type="warning">待接单</el-tag>
              </div>
              <div class="order-info">
                <div class="info-item">
                  <span class="label">类型：</span>
                  <span>{{ order.petType }}</span>
                </div>
                <div v-if="order.petBreed" class="info-item">
                  <span class="label">品种：</span>
                  <span>{{ order.petBreed }}</span>
                </div>
                <div v-if="order.petAge" class="info-item">
                  <span class="label">年龄：</span>
                  <span>{{ order.petAge }}岁</span>
                </div>
                <div class="info-item">
                  <span class="label">日期：</span>
                  <span>{{ order.walkDate }}</span>
                </div>
                <div class="info-item">
                  <span class="label">时间：</span>
                  <span>{{ order.walkTime }}</span>
                </div>
                <div class="info-item">
                  <span class="label">时长：</span>
                  <span>{{ order.duration }}分钟</span>
                </div>
                <div class="info-item">
                  <span class="label">地址：</span>
                  <span>{{ order.address }}</span>
                </div>
                <div class="info-item reward">
                  <span class="label">酬金：</span>
                  <span class="reward-value">¥{{ order.reward }}</span>
                </div>
              </div>
              <div v-if="order.remark" class="order-remark">
                <span class="label">备注：{{ order.remark }}</span>
              </div>
              <div class="order-footer">
                <span class="publisher">发布者：{{ order.publisherNickname }}</span>
                <el-button type="primary" size="small" @click="handleTakeOrder(order)" :loading="takingOrderId === order.id">立即接单</el-button>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Refresh } from '@element-plus/icons-vue'
import { getPendingOrders, takeOrder } from '@/api'
import { useRouter } from 'vue-router'

const router = useRouter()
const loading = ref(false)
const orders = ref([])
const takingOrderId = ref(null)

const loadOrders = async () => {
  loading.value = true
  try {
    const res = await getPendingOrders()
    orders.value = res.data
  } catch (e) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

const handleTakeOrder = async (order) => {
  try {
    await ElMessageBox.confirm(
      `确定要接 ${order.petName} 的遛宠订单吗？`,
      '确认接单',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    takingOrderId.value = order.id
    await takeOrder(order.id)
    ElMessage.success('接单成功')
    loadOrders()
    router.push('/my-orders')
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '接单失败')
    }
  } finally {
    takingOrderId.value = null
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
.hall-container {
  padding: 0 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
.orders-list {
  min-height: 300px;
}
.order-card {
  margin-bottom: 20px;
}
.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e0e0e0;
}
.pet-name {
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
.order-info {
  margin-bottom: 10px;
}
.info-item {
  margin: 6px 0;
  font-size: 14px;
  color: #666;
}
.info-item .label {
  color: #999;
}
.reward {
  margin-top: 10px;
}
.reward-value {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
}
.order-remark {
  padding: 10px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 15px;
  font-size: 13px;
  color: #666;
}
.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 10px;
  border-top: 1px solid #e0e0e0;
}
.publisher {
  font-size: 13px;
  color: #999;
}
</style>
