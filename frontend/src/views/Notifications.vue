<template>
  <div class="notifications-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>消息通知</span>
          <el-button type="primary" size="small" @click="handleMarkAllRead" v-if="unreadCount > 0">全部已读</el-button>
        </div>
      </template>
      <div v-loading="loading" class="notifications-list">
        <el-empty v-if="notifications.length === 0 && !loading" description="暂无消息" />
        <el-timeline>
          <el-timeline-item
            v-for="notification in notifications"
            :key="notification.id"
            :type="notification.isRead ? 'info' : 'primary'"
          >
            <el-card class="notification-card" :class="{ unread: !notification.isRead }" shadow="hover">
              <div class="notification-header">
                <span class="notification-title">{{ notification.title }}</span>
                <span class="notification-time">{{ formatTime(notification.createdAt) }}</span>
              </div>
              <div class="notification-content">{{ notification.content }}</div>
              <div class="notification-footer">
                <el-tag size="small" :type="getTypeTag(notification.type)">{{ notification.type }}</el-tag>
                <el-button v-if="!notification.isRead" type="text" size="small" @click="handleMarkRead(notification.id)">标为已读</el-button>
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
    notifications.value = notificationsRes.data
    unreadCount.value = countRes.data
  } catch (e) {
    ElMessage.error('获取消息失败')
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

const formatTime = (time) => {
  return new Date(time).toLocaleString()
}

const handleMarkRead = async (id) => {
  try {
    await markNotificationRead(id)
    ElMessage.success('已标为已读')
    loadNotifications()
  } catch (e) {
    ElMessage.error('操作失败')
  }
}

const handleMarkAllRead = async () => {
  try {
    await markAllNotificationsRead()
    ElMessage.success('全部已读')
    loadNotifications()
  } catch (e) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  loadNotifications()
})
</script>

<style scoped>
.notifications-container {
  padding: 0 20px;
  max-width: 800px;
  margin: 0 auto;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
.notifications-list {
  min-height: 300px;
}
.notification-card {
  margin-bottom: 10px;
}
.notification-card.unread {
  border-left: 4px solid #409eff;
  background: #f0f9ff;
}
.notification-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.notification-title {
  font-weight: bold;
  color: #333;
}
.notification-time {
  font-size: 12px;
  color: #999;
}
.notification-content {
  color: #666;
  margin-bottom: 8px;
}
.notification-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
