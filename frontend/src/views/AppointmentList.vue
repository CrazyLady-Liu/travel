<template>
  <div class="appointment-list-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>我的预约</span>
          <el-button type="primary" @click="$router.push('/appointment/create')">新增预约</el-button>
        </div>
      </template>
      <el-table :data="appointments" style="width: 100%" v-loading="loading">
        <el-table-column prop="appointmentDate" label="就诊日期" width="120">
          <template #default="{ row }">
            {{ formatDate(row.appointmentDate) }}
          </template>
        </el-table-column>
        <el-table-column prop="timeSlot" label="时间段" width="100">
          <template #default="{ row }">
            {{ row.timeSlot === 'MORNING' ? '上午' : '下午' }}
          </template>
        </el-table-column>
        <el-table-column prop="departmentName" label="科室" width="120" />
        <el-table-column prop="doctorName" label="医生" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleView(row)">查看详情</el-button>
            <el-button 
              type="danger" 
              size="small" 
              @click="handleCancel(row)"
              :disabled="row.status === 'CANCELLED' || row.status === 'COMPLETED'"
            >取消</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-if="appointments.length === 0 && !loading" description="暂无预约记录" />
    </el-card>

    <el-dialog v-model="detailVisible" title="预约详情" width="500px">
      <div v-if="currentAppointment" class="detail-content">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="预约编号">{{ currentAppointment.id }}</el-descriptions-item>
          <el-descriptions-item label="就诊日期">{{ formatDate(currentAppointment.appointmentDate) }}</el-descriptions-item>
          <el-descriptions-item label="时间段">{{ currentAppointment.timeSlot === 'MORNING' ? '上午' : '下午' }}</el-descriptions-item>
          <el-descriptions-item label="科室">{{ currentAppointment.departmentName }}</el-descriptions-item>
          <el-descriptions-item label="医生">{{ currentAppointment.doctorName }}</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="getStatusType(currentAppointment.status)">
              {{ getStatusText(currentAppointment.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="预约时间">{{ formatDateTime(currentAppointment.createdAt) }}</el-descriptions-item>
          <el-descriptions-item label="备注" v-if="currentAppointment.remark">
            {{ currentAppointment.remark }}
          </el-descriptions-item>
        </el-descriptions>
      </div>
      <template #footer>
        <el-button @click="detailVisible = false">关闭</el-button>
        <el-button 
          type="danger" 
          @click="handleCancel(currentAppointment)"
          :disabled="!currentAppointment || currentAppointment.status === 'CANCELLED' || currentAppointment.status === 'COMPLETED'"
        >取消预约</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMyAppointments, cancelAppointment } from '@/api'

const loading = ref(false)
const appointments = ref([])
const detailVisible = ref(false)
const currentAppointment = ref(null)

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

const formatDateTime = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN')
}

const getStatusType = (status) => {
  const map = {
    PENDING: 'warning',
    CONFIRMED: 'primary',
    CANCELLED: 'info',
    COMPLETED: 'success'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    PENDING: '待确认',
    CONFIRMED: '已确认',
    CANCELLED: '已取消',
    COMPLETED: '已完成'
  }
  return map[status] || status
}

const loadAppointments = async () => {
  loading.value = true
  try {
    const res = await getMyAppointments()
    appointments.value = res.data
  } catch (e) {
    ElMessage.error('获取预约列表失败')
  } finally {
    loading.value = false
  }
}

const handleView = (row) => {
  currentAppointment.value = row
  detailVisible.value = true
}

const handleCancel = async (row) => {
  try {
    await ElMessageBox.confirm('确定要取消该预约吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await cancelAppointment(row.id)
    ElMessage.success('取消成功')
    detailVisible.value = false
    loadAppointments()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '取消失败')
    }
  }
}

onMounted(() => {
  loadAppointments()
})
</script>

<style scoped>
.appointment-list-container {
  max-width: 1000px;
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
.detail-content {
  padding: 10px 0;
}
</style>
