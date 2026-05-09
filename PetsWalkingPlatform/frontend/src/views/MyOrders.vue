<template>
  <div class="my-orders">
    <el-card class="main-card" shadow="never">
      <template #header>
        <div class="card-header">
          <el-icon :size="28" color="#66bb6a"><Document /></el-icon>
          <span class="title">我的订单</span>
        </div>
      </template>

      <el-tabs v-model="activeTab" @tab-change="handleTabChange" stretch>
        <el-tab-pane label="我发布的" name="published">
          <div v-loading="loading">
            <el-empty v-if="publishedOrders.length === 0 && !loading" description="暂无发布的订单" />

            <el-row :gutter="24" v-else>
              <el-col v-for="order in publishedOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <div class="pet-info">
                      <div class="pet-avatar" :style="{ background: getPetColor(order.petType) }">
                        <el-icon :size="28" color="#fff"><UserFilled /></el-icon>
                      </div>
                      <div class="pet-details">
                        <h3>{{ order.petName }}</h3>
                        <span class="pet-tag">{{ order.petType }}</span>
                      </div>
                    </div>
                    <el-tag :type="getStatusType(order.orderStatus)" effect="dark">
                      {{ getStatusText(order.orderStatus) }}
                    </el-tag>
                  </div>

                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">日期：</span>
                      <span>{{ order.serviceDate }} {{ order.startTime }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">时长：</span>
                      <span>{{ order.duration }} 分钟</span>
                    </div>
                    <div class="info-item">
                      <span class="label">地址：</span>
                      <span class="address">{{ order.serviceAddress }}</span>
                    </div>
                    <div class="info-item reward-item">
                      <span class="label">酬劳：</span>
                      <span class="reward">¥{{ order.reward }}</span>
                    </div>
                  </div>

                  <div v-if="order.takerNickname" class="taker-info">
                    <el-icon><User /></el-icon>
                    <span>接单者：{{ order.takerNickname }}</span>
                  </div>

                  <div class="order-actions">
                    <el-button
                      v-if="order.orderStatus === 'PENDING'"
                      type="danger"
                      size="small"
                      @click="handleCancelOrder(order)"
                    >
                      取消订单
                    </el-button>
                    <el-button
                      v-if="order.orderStatus === 'IN_PROGRESS'"
                      type="success"
                      size="small"
                      @click="handleCompleteOrder(order)"
                    >
                      完成订单
                    </el-button>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>
        </el-tab-pane>

        <el-tab-pane label="我接单的" name="taken">
          <div v-loading="loading">
            <el-empty v-if="takenOrders.length === 0 && !loading" description="暂无接单的订单" />

            <el-row :gutter="24" v-else>
              <el-col v-for="order in takenOrders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
                <el-card class="order-card" shadow="hover">
                  <div class="order-header">
                    <div class="pet-info">
                      <div class="pet-avatar" :style="{ background: getPetColor(order.petType) }">
                        <el-icon :size="28" color="#fff"><UserFilled /></el-icon>
                      </div>
                      <div class="pet-details">
                        <h3>{{ order.petName }}</h3>
                        <span class="pet-tag">{{ order.petType }}</span>
                      </div>
                    </div>
                    <el-tag :type="getStatusType(order.orderStatus)" effect="dark">
                      {{ getStatusText(order.orderStatus) }}
                    </el-tag>
                  </div>

                  <div class="order-info">
                    <div class="info-item">
                      <span class="label">日期：</span>
                      <span>{{ order.serviceDate }} {{ order.startTime }}</span>
                    </div>
                    <div class="info-item">
                      <span class="label">时长：</span>
                      <span>{{ order.duration }} 分钟</span>
                    </div>
                    <div class="info-item">
                      <span class="label">地址：</span>
                      <span class="address">{{ order.serviceAddress }}</span>
                    </div>
                    <div class="info-item reward-item">
                      <span class="label">酬劳：</span>
                      <span class="reward">¥{{ order.reward }}</span>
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
import { Document, User, UserFilled } from '@element-plus/icons-vue'

const activeTab = ref('published')
const loading = ref(false)
const publishedOrders = ref([])
const takenOrders = ref([])

const getPetColor = (type) => {
  const colors = {
    '狗': 'linear-gradient(135deg, #66bb6a 0%, #43a047 100%)',
    '猫咪': 'linear-gradient(135deg, #ffb74d 0%, #ff9800 100%)',
    '猫': 'linear-gradient(135deg, #ffb74d 0%, #ff9800 100%)'
  }
  return colors[type] || 'linear-gradient(135deg, #90caf9 0%, #42a5f5 100%)'
}

const getStatusType = (status) => {
  const types = {
    'PENDING': 'warning',
    'IN_PROGRESS': 'primary',
    'COMPLETED': 'success',
    'CANCELLED': 'info'
  }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = {
    'PENDING': '待接单',
    'IN_PROGRESS': '进行中',
    'COMPLETED': '已完成',
    'CANCELLED': '已取消'
  }
  return texts[status] || status
}

const loadPublishedOrders = async () => {
  loading.value = true
  try {
    publishedOrders.value = await getMyPublishedOrders()
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const loadTakenOrders = async () => {
  loading.value = true
  try {
    takenOrders.value = await getMyTakenOrders()
  } catch (error) {
    console.error(error)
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
      `确定要取消 ${order.petName} 的遛弯订单吗？`,
      '确认取消',
      {
        confirmButtonText: '确定取消',
        cancelButtonText: '再想想',
        type: 'warning'
      }
    )

    await cancelOrder(order.id)
    ElMessage.success('订单已取消')
    loadPublishedOrders()
  } catch (error) {
    if (error !== 'cancel') {
      console.error(error)
    }
  }
}

const handleCompleteOrder = async (order) => {
  try {
    await ElMessageBox.confirm(
      `确定要完成 ${order.petName} 的遛弯订单吗？`,
      '确认完成',
      {
        confirmButtonText: '确认完成',
        cancelButtonText: '再看看',
        type: 'success'
      }
    )

    await completeOrder(order.id)
    ElMessage.success('订单已完成！')
    loadPublishedOrders()
  } catch (error) {
    if (error !== 'cancel') {
      console.error(error)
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

.order-card {
  margin-bottom: 24px;
  border-radius: 16px;
  border: 1px solid #dcedc8;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f1f8e9;
}

.pet-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.pet-avatar {
  width: 52px;
  height: 52px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.pet-details h3 {
  font-size: 17px;
  margin: 0 0 4px;
  color: #333;
  font-weight: 600;
}

.pet-tag {
  font-size: 12px;
  color: #7cb342;
  background: #f1f8e9;
  padding: 3px 9px;
  border-radius: 8px;
}

.order-info {
  margin-bottom: 12px;
}

.info-item {
  margin: 6px 0;
  font-size: 13px;
  color: #555;
}

.info-item .label {
  color: #888;
}

.address {
  display: inline-block;
  max-width: 160px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  vertical-align: bottom;
}

.reward-item .reward {
  font-size: 18px;
  font-weight: 700;
  color: #43a047;
}

.taker-info, .publisher-info {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 10px 12px;
  background: #f1f8e9;
  border-radius: 10px;
  font-size: 13px;
  color: #666;
  margin-bottom: 12px;
}

.order-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding-top: 12px;
  border-top: 1px solid #f1f8e9;
}
</style>
