<template>
  <div class="messages">
    <el-card>
      <h2>消息通知</h2>
      <el-timeline>
        <el-timeline-item
          v-for="msg in messages"
          :key="msg.id"
          :type="msg.isRead ? '' : 'primary'"
        >
          <el-card :class="{ 'unread': !msg.isRead }" style="margin-bottom: 10px;">
            <div class="msg-header">
              <h4>{{ msg.title }}</h4>
              <el-tag v-if="!msg.isRead" type="danger" size="small">未读</el-tag>
            </div>
            <p>{{ msg.content }}</p>
            <div class="msg-footer">
              <span>{{ msg.createTime }}</span>
              <el-button v-if="!msg.isRead" type="primary" size="small" @click="handleMarkRead(msg.id)">
                标为已读
              </el-button>
            </div>
          </el-card>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-if="messages.length === 0" description="暂无消息" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getMessages, markAsRead } from '@/api'

const messages = ref([])

const loadMessages = async () => {
  try {
    const res = await getMessages()
    messages.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleMarkRead = async (id) => {
  try {
    await markAsRead(id)
    ElMessage.success('已标为已读')
    loadMessages()
  } catch (e) {
    console.error(e)
  }
}

onMounted(() => {
  loadMessages()
})
</script>

<style scoped>
.messages {
  padding: 20px;
}
.messages h2 {
  margin-bottom: 20px;
}
.msg-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}
.msg-header h4 {
  margin: 0;
}
.msg-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 10px;
  color: #909399;
  font-size: 12px;
}
.unread {
  background: #f0f7ff;
}
</style>
