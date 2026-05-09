<template>
  <div class="order-hall">
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="title">
            <el-icon><List /></el-icon>
            接单大厅
          </span>
          <el-button type="primary" @click="loadOrders" :icon="Refresh" :loading="loading">
            刷新
          </el-button>
        </div>
      </template>
      
      <div v-loading="loading">
        <el-empty v-if="orders.length === 0 && !loading" description="暂无待接订单" />
        
        <el-row :gutter="20" v-else>
          <el-col v-for="order in orders" :key="order.id" :xs="24" :sm="12" :md="8" :lg="6">
            <el-card class="order-card" shadow="hover">
              <div class="order-header">
                <div class="pet-info">
                  <el-avatar :size="48" :icon="order.petType === '猫' ? 'Position' : 'Guide'">
                    <el-icon><Pets /></el-icon>
                  </el-avatar>
                  <div class="pet-details">
                    <h3>{{ order.petName }}</h3>
                    <span class="pet-type">{{ order.petType }}{{ order.petBreed ? ` · ${order.petBreed}` : '' }}</span>
                  </div>
                </div>
                <el-tag type="warning">待接单</el-tag>
              </div>
              
              <div class="order-info">
                <div class="info-item">
                  <el-icon><Calendar /></el-icon>
                  <span>{{ order.serviceDate }}</span>
                </div>
                <div class="info-item">
                  <el-icon><Clock /></el-icon>
                  <span>{{ order.startTime }} · {{ order.duration }}分钟</span>
                </div>
                <div class="info-item">
                  <el-icon><Location /></el-icon>
                  <span>{{ order.address }}</span>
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
                  @click="handleTakeOrder(order)"
                  :loading="takingOrderId === order.id"
                >
                  立即接单
                </el-button>
              </div>
              
              <div class="publisher-info">
                <el-avatar :size="24" :icon="UserFilled" />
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

const router = useRouter()
const loading = ref(false)
const orders = ref([])
const takingOrderId = ref(null)

const loadOrders = async () => {
  loading.value = true
  try {
    orders.value = await getPendingOrders()
  } catch (error) {
    console.error('获取订单失败', error)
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
  } catch (error) {
    if (error !== 'cancel') {
      console.error('接单失败', error)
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
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}

.pet-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.pet-details h3 {
  font-size: 18px;
  margin: 0 0 4px;
  color: #333;
}

.pet-type {
  font-size: 13px;
  color: #999;
}

.order-info {
  margin-bottom: 12px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 8px 0;
  font-size: 14px;
  color: #666;
}

.info-item .el-icon {
  color: #409eff;
}

.order-desc {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 6px;
  margin-bottom: 12px;
}

.order-desc p {
  margin: 0;
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.reward {
  display: flex;
  align-items: baseline;
  gap: 8px;
}

.reward .label {
  font-size: 14px;
  color: #999;
}

.reward .amount {
  font-size: 24px;
  font-weight: bold;
  color: #f56c6c;
}

.publisher-info {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 12px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
  font-size: 13px;
  color: #999;
}
</style>