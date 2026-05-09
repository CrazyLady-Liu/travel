<template>
  <div class="my-orders-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>我的订单</span>
        </div>
      </template>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="我发布的" name="published">
          <div v-loading="loading" class="orders-list">
            <el-empty v-if="publishedOrders.length === 0 && !loading" description="暂无订单" />
            <el-row :gutter="20">
              <el-col v-for="order in publishedOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <span class="pet-name">{{ order.petName }}</span>
                    <el-tag :type="getStatusType(order.status)">{{ getStatusText(order.status) }}</el-tag>
                  </div>
                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">类型：</span>
                      <span>{{ order.petType }}</span>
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
                      <span class="label">地址：</span>
                      <span>{{ order.address }}</span>
                    </div>
                    <div class="info-item reward">
                      <span class="label">酬金：</span>
                      <span class="reward-value">¥{{ order.reward }}</span>
                    </div>
                  </div>
                  <div v-if="order.takerNickname" class="taker-info">
                    <span class="label">接单者：{{ order.takerNickname }}</span>
                  </div>
                  <div class="order-footer">
                    <span class="create-time">{{ formatTime(order.createdAt) }}</span>
                    <div class="actions">
                      <el-button v-if="order.status === 'PENDING'" type="danger" size="small" @click="handleCancelOrder(order)">取消</el-button>
                      <el-button v-if="order.status === 'IN_PROGRESS'" type="success" size="small" @click="handleCompleteOrder(order)">完成</el-button>
                    </div>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>
        </el-tab-pane>
        <el-tab-pane label="我接单的" name="taken">
          <div v-loading="loading" class="orders-list">
            <el-empty v-if="takenOrders.length === 0 && !loading" description="暂无订单" />
            <el-row :gutter="20">
              <el-col v-for="order in takenOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <span class="pet-name">{{ order.petName }}</span>
                    <el-tag :type="getStatusType(order.status)">{{ getStatusText(order.status) }}</el-tag>
                  </div>
                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">类型：</span>
                      <span>{{ order.petType }}</span>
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
                      <span class="label">地址：</span>
                      <span>{{ order.address }}</span>
                    </div>
                    <div class="info-item reward">
                      <span class="label">酬金：</span>
                      <span class="reward-value">¥{{ order.reward }}</span>
                    </div>
                  </div>
                  <div class="publisher-info">
                    <span class="label">发布者：{{ order.publisherNickname }}</span>
                  </div>
                  <div class="order-footer">
                    <span class="create-time">{{ formatTime(order.createdAt) }}</span>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMyPublishedOrders, getMyTakenOrders, completeOrder, cancelOrder } from '@/api'

const activeTab = ref('published')
const loading = ref(false)
const publishedOrders = ref([])
const takenOrders = ref([])

const loadPublishedOrders = async () => {
  loading.value = true
  try {
    const res = await getMyPublishedOrders()
    publishedOrders.value = res.data
  } catch (e) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

const loadTakenOrders = async () => {
  loading.value = true
  try {
    const res = await getMyTakenOrders()
    takenOrders.value = res.data
  } catch (e) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

const getStatusType = (status) => {
  const typeMap = {
    'PENDING': 'warning',
    'IN_PROGRESS': 'primary',
    'COMPLETED': 'success',
    'CANCELLED': 'info'
  }
  return typeMap[status] || 'info'
}

const getStatusText = (status) => {
  const textMap = {
    'PENDING': '待接单',
    'IN_PROGRESS': '进行中',
    'COMPLETED': '已完成',
    'CANCELLED': '已取消'
  }
  return textMap[status] || status
}

const formatTime = (time) => {
  return new Date(time).toLocaleString()
}

const handleCancelOrder = async (order) => {
  try {
    await ElMessageBox.confirm(
      `确定要取消 ${order.petName} 的遛宠订单吗？`,
      '确认取消',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    await cancelOrder(order.id)
    ElMessage.success('取消成功')
    loadPublishedOrders()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '取消失败')
    }
  }
}

const handleCompleteOrder = async (order) => {
  try {
    await ElMessageBox.confirm(
      `确定要完成 ${order.petName} 的遛宠订单吗？`,
      '确认完成',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'success'
      }
    )
    await completeOrder(order.id)
    ElMessage.success('完成成功')
    loadPublishedOrders()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '完成失败')
    }
  }
}

onMounted(() => {
  loadPublishedOrders()
  loadTakenOrders()
})
</script>

<style scoped>
.my-orders-container {
  padding: 0 20px;
}
.card-header {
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
.taker-info, .publisher-info {
  padding: 8px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 10px;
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
.create-time {
  font-size: 12px;
  color: #999;
}
</style>
