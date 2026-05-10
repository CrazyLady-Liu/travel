<template>
  <div class="order-hall">
    <el-card class="main-card" shadow="never">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <el-icon :size="28" color="#66bb6a"><Tickets /></el-icon>
            <span class="title">接单大厅</span>
            <el-tag type="success" style="margin-left: 12px">发现 {{ orders.length }} 个遛弯订单</el-tag>
          </div>
          <el-button type="primary" @click="loadOrders" :icon="Refresh" :loading="loading" size="large">
            刷新
          </el-button>
        </div>
      </template>

      <div v-loading="loading">
        <el-empty v-if="orders.length === 0 && !loading" description="暂无待接订单" />

        <el-row :gutter="24" v-else>
          <el-col v-for="order in orders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
            <el-card class="order-card" shadow="hover" @click="viewOrder(order)">
              <div class="order-header">
                <div class="pet-info">
                  <div class="pet-avatar" :style="{ background: getPetColor(order.petType) }">
                    <el-icon :size="32" color="#fff">
                      <Guide v-if="order.petType === '狗'" />
                      <Position v-else-if="order.petType === '猫' || order.petType === '猫咪'" />
                      <UserFilled v-else />
                    </el-icon>
                  </div>
                  <div class="pet-details">
                    <h3>{{ order.petName }}</h3>
                    <span class="pet-tag">{{ order.petType }}{{ order.petBreed ? ` · ${order.petBreed}` : '' }}</span>
                  </div>
                </div>
                <el-tag type="warning" effect="dark">待接单</el-tag>
              </div>

              <div class="order-info">
                <div class="info-item">
                  <el-icon color="#81c784"><Calendar /></el-icon>
                  <span>{{ order.serviceDate }} · {{ order.startTime }}</span>
                </div>
                <div class="info-item">
                  <el-icon color="#81c784"><Clock /></el-icon>
                  <span>遛弯时长 {{ order.duration }} 分钟</span>
                </div>
                <div class="info-item">
                  <el-icon color="#81c784"><Location /></el-icon>
                  <span class="address">{{ order.serviceAddress }}</span>
                </div>
              </div>

              <div v-if="order.description" class="order-desc">
                <p>{{ order.description }}</p>
              </div>

              <div class="order-footer">
                <div class="reward">
                  <span class="label">酬劳</span>
                  <span class="amount">¥{{ order.reward }}</span>
                </div>
                <el-button
                  type="primary"
                  size="large"
                  @click.stop="handleTakeOrder(order)"
                  :loading="takingOrderId === order.id"
                  style="background: linear-gradient(135deg, #66bb6a 0%, #43a047 100%); border: none"
                >
                  立即接单
                </el-button>
              </div>

              <div class="publisher-info">
                <el-avatar :size="24" style="background: #e8f5e9; color: #43a047">
                  <el-icon><User /></el-icon>
                </el-avatar>
                <span>发布者：{{ order.publisherNickname }}</span>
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
import { getPendingOrders, takeOrder } from '@/api'
import { useRouter } from 'vue-router'
import { UserFilled, Guide, Position, Refresh, Tickets, Calendar, Clock, Location, User } from '@element-plus/icons-vue'

const router = useRouter()
const loading = ref(false)
const orders = ref([])
const takingOrderId = ref(null)

const getPetColor = (type) => {
  const colors = {
    '狗': 'linear-gradient(135deg, #66bb6a 0%, #43a047 100%)',
    '猫咪': 'linear-gradient(135deg, #ffb74d 0%, #ff9800 100%)',
    '猫': 'linear-gradient(135deg, #ffb74d 0%, #ff9800 100%)'
  }
  return colors[type] || 'linear-gradient(135deg, #90caf9 0%, #42a5f5 100%)'
}



const loadOrders = async () => {
  loading.value = true
  try {
    orders.value = await getPendingOrders()
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const viewOrder = (order) => {
  ElMessage.info(`查看订单：${order.orderTitle}`)
}

const handleTakeOrder = async (order) => {
  try {
    await ElMessageBox.confirm(
      `确定要接 ${order.petName} 的遛弯订单吗？接单后请及时联系宠主哦~`,
      '确认接单',
      {
        confirmButtonText: '确定接单',
        cancelButtonText: '再想想',
        type: 'success',
        confirmButtonClass: 'confirm-btn'
      }
    )

    takingOrderId.value = order.id
    await takeOrder(order.id)
    ElMessage.success('接单成功！快去联系宠主吧~')
    loadOrders()
    router.push('/my-orders')
  } catch (error) {
    if (error !== 'cancel') {
      console.error(error)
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
.order-hall {
  min-height: 100%;
}

.main-card {
  border-radius: 16px;
  border: 1px solid #dcedc8;
  background: rgba(255, 255, 255, 0.95);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left {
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
  cursor: pointer;
  transition: all 0.3s ease;
  overflow: hidden;
}

.order-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 32px rgba(102, 187, 106, 0.15);
  border-color: #a5d6a7;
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
  width: 56px;
  height: 56px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.pet-details h3 {
  font-size: 18px;
  margin: 0 0 4px;
  color: #333;
  font-weight: 600;
}

.pet-tag {
  font-size: 12px;
  color: #7cb342;
  background: #f1f8e9;
  padding: 4px 10px;
  border-radius: 10px;
}

.order-info {
  margin-bottom: 14px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 8px 0;
  font-size: 14px;
  color: #555;
}

.address {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  max-width: 200px;
}

.order-desc {
  padding: 12px 14px;
  background: #f1f8e9;
  border-radius: 10px;
  margin-bottom: 14px;
}

.order-desc p {
  margin: 0;
  font-size: 13px;
  color: #555;
  line-height: 1.6;
}

.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #f1f8e9;
}

.reward {
  display: flex;
  align-items: baseline;
  gap: 8px;
}

.reward .label {
  font-size: 13px;
  color: #81c784;
}

.reward .amount {
  font-size: 26px;
  font-weight: 700;
  color: #43a047;
}

.publisher-info {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 12px;
  padding-top: 12px;
  border-top: 1px solid #f1f8e9;
  font-size: 13px;
  color: #888;
}
</style>
