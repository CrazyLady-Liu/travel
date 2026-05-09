<template>
  <div class="appointment-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>预约挂号</span>
        </div>
      </template>
      <el-form :model="appointmentForm" label-width="100px">
        <el-form-item label="选择科室">
          <el-select v-model="appointmentForm.departmentId" placeholder="请选择科室" @change="handleDepartmentChange" style="width: 100%">
            <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="选择医生">
          <el-select v-model="appointmentForm.doctorId" placeholder="请选择医生" @change="handleDoctorChange" style="width: 100%" :disabled="!appointmentForm.departmentId">
            <el-option v-for="doc in doctors" :key="doc.id" :label="`${doc.name} - ${doc.title || '医师'}`" :value="doc.id">
              <div class="doctor-option">
                <span>{{ doc.name }} - {{ doc.title || '医师' }}</span>
                <span v-if="doc.description" class="doctor-desc">{{ doc.description }}</span>
              </div>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item v-if="selectedDoctor" label="医生简介">
          <div class="doctor-info">
            <el-avatar :size="60">{{ selectedDoctor.name.charAt(0) }}</el-avatar>
            <div class="doctor-detail">
              <p class="doctor-name">{{ selectedDoctor.name }}</p>
              <p class="doctor-title">{{ selectedDoctor.title || '医师' }}</p>
              <p v-if="selectedDoctor.description" class="doctor-desc">{{ selectedDoctor.description }}</p>
            </div>
          </div>
        </el-form-item>
        <el-form-item label="选择时间">
          <el-calendar v-model="selectedDate" @change="handleDateChange">
            <template #date-cell="{ data }">
              <div :class="['calendar-cell', { disabled: !isDateAvailable(data.day), selected: isSameDay(data.day, selectedDate) }]">
                <span>{{ data.day.split('-').slice(2).join('') }}</span>
                <div v-if="getDayScheduleCount(data.day) > 0" class="schedule-dot"></div>
              </div>
            </template>
          </el-calendar>
        </el-form-item>
        <el-form-item label="时间段" v-if="availableSlots.length > 0">
          <el-radio-group v-model="appointmentForm.scheduleId">
            <el-radio-button v-for="slot in availableSlots" :key="slot.id" :value="slot.id" :disabled="slot.bookedCount >= slot.maxPatients">
              {{ slot.timeSlot === 'MORNING' ? '上午' : '下午' }} ({{ slot.bookedCount }}/{{ slot.maxPatients }})
            </el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="appointmentForm.remark" type="textarea" :rows="3" placeholder="请输入备注信息（可选）" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading" :disabled="!canSubmit">确认预约</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getDepartments, getDoctorsByDepartment, getDoctorSchedules, createAppointment } from '@/api'

const router = useRouter()
const loading = ref(false)
const departments = ref([])
const doctors = ref([])
const schedules = ref([])
const selectedDate = ref(new Date())

const appointmentForm = ref({
  departmentId: null,
  doctorId: null,
  scheduleId: null,
  appointmentDate: '',
  timeSlot: '',
  remark: ''
})

const selectedDoctor = computed(() => {
  return doctors.value.find(d => d.id === appointmentForm.value.doctorId)
})

const availableSlots = computed(() => {
  if (!selectedDate.value || !appointmentForm.value.doctorId) return []
  const dateStr = formatDate(selectedDate.value)
  return schedules.value.filter(s => s.date === dateStr)
})

const canSubmit = computed(() => {
  return appointmentForm.value.departmentId &&
         appointmentForm.value.doctorId &&
         appointmentForm.value.scheduleId
})

const formatDate = (date) => {
  const d = new Date(date)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

const isSameDay = (day1, day2) => {
  return formatDate(day1) === formatDate(day2)
}

const getDayScheduleCount = (day) => {
  const dateStr = formatDate(day)
  return schedules.value.filter(s => s.date === dateStr).length
}

const isDateAvailable = (day) => {
  const dateStr = formatDate(day)
  const today = formatDate(new Date())
  if (dateStr < today) return false
  return schedules.value.some(s => s.date === dateStr && s.bookedCount < s.maxPatients)
}

const loadDepartments = async () => {
  try {
    const res = await getDepartments()
    departments.value = res.data
  } catch (e) {
    ElMessage.error('获取科室列表失败')
  }
}

const handleDepartmentChange = async () => {
  appointmentForm.value.doctorId = null
  appointmentForm.value.scheduleId = null
  schedules.value = []
  try {
    const res = await getDoctorsByDepartment(appointmentForm.value.departmentId)
    doctors.value = res.data
  } catch (e) {
    ElMessage.error('获取医生列表失败')
  }
}

const handleDoctorChange = async () => {
  appointmentForm.value.scheduleId = null
  try {
    const res = await getDoctorSchedules(appointmentForm.value.doctorId)
    schedules.value = res.data
    if (schedules.value.length > 0) {
      const firstAvailable = schedules.value.find(s => s.bookedCount < s.maxPatients)
      if (firstAvailable) {
        selectedDate.value = new Date(firstAvailable.date)
      }
    }
  } catch (e) {
    ElMessage.error('获取排班信息失败')
  }
}

const handleDateChange = () => {
  appointmentForm.value.scheduleId = null
}

const handleSubmit = async () => {
  const selectedSlot = schedules.value.find(s => s.id === appointmentForm.value.scheduleId)
  if (!selectedSlot) {
    ElMessage.warning('请选择就诊时间')
    return
  }
  loading.value = true
  try {
    await createAppointment({
      doctorId: appointmentForm.value.doctorId,
      departmentId: appointmentForm.value.departmentId,
      scheduleId: appointmentForm.value.scheduleId,
      appointmentDate: selectedSlot.date,
      timeSlot: selectedSlot.timeSlot,
      remark: appointmentForm.value.remark
    })
    ElMessage.success('预约成功')
    router.push('/appointments')
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '预约失败')
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  appointmentForm.value = {
    departmentId: null,
    doctorId: null,
    scheduleId: null,
    appointmentDate: '',
    timeSlot: '',
    remark: ''
  }
  doctors.value = []
  schedules.value = []
  selectedDate.value = new Date()
}

onMounted(() => {
  loadDepartments()
})
</script>

<style scoped>
.appointment-container {
  max-width: 800px;
  margin: 0 auto;
}
.card-header {
  font-size: 18px;
  font-weight: bold;
  color: #1976d2;
}
.doctor-option {
  display: flex;
  flex-direction: column;
}
.doctor-desc {
  font-size: 12px;
  color: #90a4ae;
}
.doctor-info {
  display: flex;
  align-items: center;
  padding: 15px;
  background: #f5f9ff;
  border-radius: 8px;
}
.doctor-detail {
  margin-left: 15px;
}
.doctor-name {
  font-size: 16px;
  font-weight: bold;
  margin: 0 0 5px 0;
}
.doctor-title {
  font-size: 14px;
  color: #1976d2;
  margin: 0 0 5px 0;
}
.doctor-info .doctor-desc {
  font-size: 13px;
  color: #546e7a;
  margin: 0;
}
.calendar-cell {
  padding: 8px;
  cursor: pointer;
  border-radius: 4px;
}
.calendar-cell:hover {
  background: #e3f2fd;
}
.calendar-cell.disabled {
  color: #cfd8dc;
  cursor: not-allowed;
}
.calendar-cell.selected {
  background: #1976d2;
  color: white;
}
.schedule-dot {
  width: 6px;
  height: 6px;
  background: #4caf50;
  border-radius: 50%;
  margin: 4px auto 0;
}
</style>
