<template>
  <div class="my-orders">
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="title">
            <el-icon><Document /></el-icon>
            我的订单
          </span>
        </div>
      </template>
      
      <el-tabs v-model="activeTab" @tab-change="handleTabChange">
        <el-tab-pane label="我发布的" name="published">
          <div v-loading="loading">
            <el-empty v-if="publishedOrders.length === 0 && !loading" description="暂无订单" />
            
            <el-row :gutter="20" v-else>
              <el-col v-for="order in publishedOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <div class="pet-info">
                      <el-avatar :size="40" :icon="Pets" />
                      <div class="pet-details">
                        <h3>{{ order.petName }}</h3>
                        <span class="pet-type">{{ order.petType }}</span>
                      </div>
                    </div>
                    <el-tag :type="getStatusType(order.status)">
                      {{ getStatusText(order.status) }}
                    </el-tag>
                  </div>
                  
                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">日期：</span>
                      <span>{{ order.serviceDate }} {{ order.startTime }}</span>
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
                      <span class="label">酬劳：</span>
                      <span class="amount">¥{{ order.reward }}</span>
                    </div>
                  </div>
                  
                  <div v-if="order.takerNickname" class="taker-info">
                    <el-icon><User /></el-icon>
                    <span>接单者：{{ order.takerNickname }}</span>
                  </div>
                  
                  <div class="order-actions">
                    <el-button
                      v-if="order.status === 'PENDING'"
                      type="danger"
                      size="small"
                      @click="handleCancelOrder(order)"
                    >
                      取消
                    </el-button>
                    <el-button
                      v-if="order.status === 'IN_PROGRESS'"
                      type="success"
                      size="small"
                      @click="handleCompleteOrder(order)"
                    >
                      完成
                    </el-button>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>
        </el-tab-pane>
        
        <el-tab-pane label="我接单的" name="taken">
          <div v-loading="loading">
            <el-empty v-if="takenOrders.length === 0 && !loading" description="暂无订单" />
            
            <el-row :gutter="20" v-else>
              <el-col v-for="order in takenOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <div class="pet-info">
                      <el-avatar :size="40" :icon="Pets" />
                      <div class="pet-details">
                        <h3>{{ order.petName }}</h3>
                        <span class="pet-type">{{ order.petType }}</span>
                      </div>
                    </div>
                    <el-tag :type="getStatusType(order.status)">
                      {{ getStatusText(order.status) }}
                    </el-tag>
                  </div>
                  
                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">日期：</span>
                      <span>{{ order.serviceDate }} {{ order.startTime }}</span>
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
                      <span class="label">酬劳：</span>
                      <span class="amount">¥{{ order.reward }}</span>
                    </div>
                  </div>
                  
                  <div class="publisher-info">
                    <el-icon><User /></el-icon>
                    <span>发布者：{{ order.publisherNickname }}</span>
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

const loadPublishedOrders = async () => {
  loading.value = true
  try {
    publishedOrders.value = await getMyPublishedOrders()
  } catch (error) {
    console.error('获取订单失败', error)
  } finally {
    loading.value = false
  }
}

const loadTakenOrders = async () => {
  loading.value = true
  try {
    takenOrders.value = await getMyTakenOrders()
  } catch (error) {
    console.error('获取订单失败', error)
  } finally {
    loading.value = false
  }
}

const handleTabChange = (tab) => {
  if (tab === 'published') {
    loadPublishedOrders()
  } else {
    loadTakenOrders()
  }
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
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消失败', error)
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
  } catch (error) {
    if (error !== 'cancel') {
      console.error('完成失败', error)
    }
  }
}

onMounted(() => {
  loadPublishedOrders()
})
</script>

<style scoped>
.my-orders {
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

.order-card {
  margin-bottom: 20px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 12px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}

.pet-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.pet-details h3 {
  font-size: 16px;
  margin: 0 0 2px;
  color: #333;
}

.pet-type {
  font-size: 12px;
  color: #999;
}

.order-info {
  margin-bottom: 12px;
}

.info-item {
  margin: 6px 0;
  font-size: 13px;
  color: #666;
}

.info-item .label {
  color: #999;
}

.reward .amount {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}

.taker-info,
.publisher-info {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 12px;
  background: #f5f7fa;
  border-radius: 6px;
  font-size: 13px;
  color: #666;
  margin-bottom: 12px;
}

.order-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}
</style>