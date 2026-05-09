<template>
  <div class="doctor-manage-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>医生管理</span>
          <el-button type="primary" @click="handleAdd">新增医生</el-button>
        </div>
      </template>
      <el-table :data="doctors" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="departmentName" label="科室" width="120" />
        <el-table-column prop="title" label="职称" width="120" />
        <el-table-column prop="description" label="简介" show-overflow-tooltip />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="success" size="small" @click="handleSchedule(row)">排班</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="doctorDialogVisible" :title="isEdit ? '编辑医生' : '新增医生'" width="500px">
      <el-form :model="doctorForm" label-width="80px">
        <el-form-item label="姓名">
          <el-input v-model="doctorForm.name" placeholder="请输入医生姓名" />
        </el-form-item>
        <el-form-item label="科室">
          <el-select v-model="doctorForm.departmentId" placeholder="请选择科室" style="width: 100%">
            <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="职称">
          <el-input v-model="doctorForm.title" placeholder="请输入职称" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="doctorForm.description" type="textarea" :rows="4" placeholder="请输入医生简介" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="doctorDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSaveDoctor" :loading="saveLoading">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="scheduleDialogVisible" :title="`${currentDoctor?.name || ''} - 排班管理`" width="700px">
      <div class="schedule-header">
        <el-date-picker
          v-model="scheduleDate"
          type="date"
          placeholder="选择日期"
          style="width: 200px"
        />
        <el-button type="primary" @click="handleAddSchedule">添加排班</el-button>
      </div>
      <el-table :data="doctorSchedules" style="width: 100%" v-loading="scheduleLoading">
        <el-table-column prop="date" label="日期" width="120" />
        <el-table-column prop="timeSlot" label="时间段" width="100">
          <template #default="{ row }">
            {{ row.timeSlot === 'MORNING' ? '上午' : '下午' }}
          </template>
        </el-table-column>
        <el-table-column prop="maxPatients" label="最大预约数" width="120" />
        <el-table-column prop="bookedCount" label="已预约数" width="100" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.bookedCount >= row.maxPatients ? 'danger' : 'success'">
              {{ row.bookedCount >= row.maxPatients ? '已满' : '可约' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button type="danger" size="small" @click="handleDeleteSchedule(row)" :disabled="row.bookedCount > 0">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <el-button @click="scheduleDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDepartments, getDoctors, createDoctor, updateDoctor, deleteDoctor, getDoctorSchedules, createSchedule, deleteSchedule } from '@/api'

const loading = ref(false)
const saveLoading = ref(false)
const scheduleLoading = ref(false)
const doctors = ref([])
const departments = ref([])
const doctorDialogVisible = ref(false)
const scheduleDialogVisible = ref(false)
const isEdit = ref(false)
const currentDoctor = ref(null)
const scheduleDate = ref(new Date())

const doctorForm = ref({
  id: null,
  name: '',
  departmentId: null,
  title: '',
  description: ''
})

const doctorSchedules = ref([])

const loadDepartments = async () => {
  try {
    const res = await getDepartments()
    departments.value = res.data
  } catch (e) {
    ElMessage.error('获取科室列表失败')
  }
}

const loadDoctors = async () => {
  loading.value = true
  try {
    const res = await getDoctors()
    doctors.value = res.data
  } catch (e) {
    ElMessage.error('获取医生列表失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  doctorForm.value = {
    id: null,
    name: '',
    departmentId: null,
    title: '',
    description: ''
  }
  doctorDialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  doctorForm.value = { ...row }
  doctorDialogVisible.value = true
}

const handleSaveDoctor = async () => {
  if (!doctorForm.value.name || !doctorForm.value.departmentId) {
    ElMessage.warning('请填写完整信息')
    return
  }
  saveLoading.value = true
  try {
    if (isEdit.value) {
      await updateDoctor(doctorForm.value.id, doctorForm.value)
      ElMessage.success('修改成功')
    } else {
      await createDoctor(doctorForm.value)
      ElMessage.success('添加成功')
    }
    doctorDialogVisible.value = false
    loadDoctors()
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '操作失败')
  } finally {
    saveLoading.value = false
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该医生吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteDoctor(row.id)
    ElMessage.success('删除成功')
    loadDoctors()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '删除失败')
    }
  }
}

const handleSchedule = async (row) => {
  currentDoctor.value = row
  scheduleDialogVisible.value = true
  await loadSchedules(row.id)
}

const loadSchedules = async (doctorId) => {
  scheduleLoading.value = true
  try {
    const res = await getDoctorSchedules(doctorId)
    doctorSchedules.value = res.data
  } catch (e) {
    ElMessage.error('获取排班信息失败')
  } finally {
    scheduleLoading.value = false
  }
}

const handleAddSchedule = async () => {
  if (!currentDoctor.value || !scheduleDate.value) {
    ElMessage.warning('请选择日期')
    return
  }
  const dateStr = formatDate(scheduleDate.value)
  try {
    for (const slot of ['MORNING', 'AFTERNOON']) {
      const existing = doctorSchedules.value.find(s => s.date === dateStr && s.timeSlot === slot)
      if (!existing) {
        await createSchedule({
          doctorId: currentDoctor.value.id,
          date: dateStr,
          timeSlot: slot,
          maxPatients: 10,
          bookedCount: 0
        })
      }
    }
    ElMessage.success('添加排班成功')
    loadSchedules(currentDoctor.value.id)
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '添加失败')
  }
}

const handleDeleteSchedule = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该排班吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteSchedule(row.id)
    ElMessage.success('删除成功')
    loadSchedules(currentDoctor.value.id)
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '删除失败')
    }
  }
}

const formatDate = (date) => {
  const d = new Date(date)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

onMounted(() => {
  loadDepartments()
  loadDoctors()
})
</script>

<style scoped>
.doctor-manage-container {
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
.schedule-header {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}
</style>
