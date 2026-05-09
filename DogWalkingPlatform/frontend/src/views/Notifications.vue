<template>
  <div class="notifications">
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="title">
            <el-icon><Bell /></el-icon>
            消息通知
          </span>
          <el-button
            v-if="unreadCount > 0"
            type="primary"
            size="small"
            @click="handleMarkAllRead"
            :loading="loading"
          >
            全部标为已读
          </el-button>
        </div>
      </template>
      
      <div v-loading="loading">
        <el-empty v-if="notifications.length === 0 && !loading" description="暂无消息" />
        
        <el-timeline v-else>
          <el-timeline-item
            v-for="notification in notifications"
            :key="notification.id"
            :type="notification.isRead ? 'info' : 'primary'"
            :timestamp="formatTime(notification.createdAt)"
            placement="top"
          >
            <el-card
              class="notification-card"
              :class="{ unread: !notification.isRead }"
              shadow="hover"
            >
              <div class="notification-header">
                <div class="notification-type">
                  <el-tag size="small" :type="getTypeTag(notification.type)">
                    {{ getTypeText(notification.type) }}
                  </el-tag>
                  <span class="title">{{ notification.title }}</span>
                </div>
                <el-button
                  v-if="!notification.isRead"
                  type="primary"
                  text
                  size="small"
                  @click="handleMarkRead(notification.id)"
                >
                  标为已读
                </el-button>
              </div>
              
              <div class="notification-content">
                <p>{{ notification.content }}</p>
              </div>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getMyNotifications, getUnreadCount, markNotificationRead, markAllNotificationsRead } from '@/api'

const loading = ref(false)
const notifications = ref([])
const unreadCount = ref(0)

const loadNotifications = async () => {
  loading.value = true
  try {
    const [notificationsRes, countRes] = await Promise.all([
      getMyNotifications(),
      getUnreadCount()
    ])
    notifications.value = notificationsRes
    unreadCount.value = countRes
  } catch (error) {
    console.error('获取消息失败', error)
  } finally {
    loading.value = false
  }
}

const getTypeTag = (type) => {
  const typeMap = {
    'ORDER_TAKEN': 'success',
    'ORDER_COMPLETED': 'primary',
    'ORDER_CANCELLED': 'warning'
  }
  return typeMap[type] || 'info'
}

const getTypeText = (type) => {
  const textMap = {
    'ORDER_TAKEN': '订单接单',
    'ORDER_COMPLETED': '订单完成',
    'ORDER_CANCELLED': '订单取消'
  }
  return textMap[type] || '系统通知'
}

const formatTime = (time) => {
  return new Date(time).toLocaleString('zh-CN')
}

const handleMarkRead = async (id) => {
  try {
    await markNotificationRead(id)
    ElMessage.success('已标为已读')
    loadNotifications()
  } catch (error) {
    console.error('操作失败', error)
  }
}

const handleMarkAllRead = async () => {
  try {
    await markAllNotificationsRead()
    ElMessage.success('全部已标为已读')
    loadNotifications()
  } catch (error) {
    console.error('操作失败', error)
  }
}

onMounted(() => {
  loadNotifications()
})
</script>

<style scoped>
.notifications {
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

.notification-card {
  margin-bottom: 16px;
}

.notification-card.unread {
  border-left: 4px solid #409eff;
  background: #ecf5ff;
}

.notification-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.notification-type {
  display: flex;
  align-items: center;
  gap: 10px;
}

.notification-type .title {
  font-size: 15px;
  font-weight: 600;
  color: #333;
}

.notification-content p {
  margin: 0;
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

:deep(.el-timeline-item__timestamp) {
  color: #999;
  font-size: 12px;
}
</style>