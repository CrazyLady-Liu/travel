<template>
  <div class="data-manage-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>预约数据管理</span>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="用户">
          <el-input v-model="searchForm.userName" placeholder="请输入用户姓名" clearable />
        </el-form-item>
        <el-form-item label="科室">
          <el-select v-model="searchForm.departmentId" placeholder="请选择科室" clearable style="width: 150px">
            <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="医生">
          <el-select v-model="searchForm.doctorId" placeholder="请选择医生" clearable style="width: 150px">
            <el-option v-for="doc in doctors" :key="doc.id" :label="doc.name" :value="doc.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable style="width: 120px">
            <el-option label="全部" :value="null" />
            <el-option label="待确认" value="PENDING" />
            <el-option label="已确认" value="CONFIRMED" />
            <el-option label="已取消" value="CANCELLED" />
            <el-option label="已完成" value="COMPLETED" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期范围">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="appointments" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="预约编号" width="100" />
        <el-table-column prop="userName" label="患者姓名" width="120" />
        <el-table-column prop="departmentName" label="科室" width="120" />
        <el-table-column prop="doctorName" label="医生" width="100" />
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
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="预约时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.createdAt) }}
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleView(row)">详情</el-button>
            <el-dropdown @command="(cmd) => handleStatusChange(row, cmd)" v-if="row.status !== 'CANCELLED' && row.status !== 'COMPLETED'">
              <el-button type="success" size="small">
                状态变更<el-icon class="el-icon--right"><arrow-down /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="CONFIRMED" v-if="row.status === 'PENDING'">确认</el-dropdown-item>
                  <el-dropdown-item command="COMPLETED" v-if="row.status === 'CONFIRMED'">完成</el-dropdown-item>
                  <el-dropdown-item command="CANCELLED">取消</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="detailVisible" title="预约详情" width="500px">
      <div v-if="currentAppointment" class="detail-content">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="预约编号">{{ currentAppointment.id }}</el-descriptions-item>
          <el-descriptions-item label="患者姓名">{{ currentAppointment.userName }}</el-descriptions-item>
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
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { ArrowDown } from '@element-plus/icons-vue'
import { getDepartments, getDoctors, getAllAppointments } from '@/api'

const loading = ref(false)
const appointments = ref([])
const departments = ref([])
const doctors = ref([])
const dateRange = ref([])
const detailVisible = ref(false)
const currentAppointment = ref(null)

const searchForm = ref({
  userName: '',
  departmentId: null,
  doctorId: null,
  status: null
})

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

const loadDepartments = async () => {
  try {
    const res = await getDepartments()
    departments.value = res.data
  } catch (e) {
    ElMessage.error('获取科室列表失败')
  }
}

const loadDoctors = async () => {
  try {
    const res = await getDoctors()
    doctors.value = res.data
  } catch (e) {
    ElMessage.error('获取医生列表失败')
  }
}

const loadAppointments = async () => {
  loading.value = true
  try {
    const params = {
      ...searchForm.value,
      startDate: dateRange.value?.[0] || null,
      endDate: dateRange.value?.[1] || null
    }
    const res = await getAllAppointments(params)
    appointments.value = res.data
  } catch (e) {
    ElMessage.error('获取预约列表失败')
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  loadAppointments()
}

const handleReset = () => {
  searchForm.value = {
    userName: '',
    departmentId: null,
    doctorId: null,
    status: null
  }
  dateRange.value = []
  loadAppointments()
}

const handleView = (row) => {
  currentAppointment.value = row
  detailVisible.value = true
}

const handleStatusChange = (row, status) => {
  ElMessage.success('状态变更功能需要后端接口支持')
}

onMounted(() => {
  loadDepartments()
  loadDoctors()
  loadAppointments()
})
</script>

<style scoped>
.data-manage-container {
  max-width: 1200px;
  margin: 0 auto;
}
.card-header {
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
.search-form {
  margin-bottom: 20px;
}
.detail-content {
  padding: 10px 0;
}
</style>
