<template>
  <div class="visitor-records">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>来访记录列表</span>
        </div>
      </template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="访客姓名">
          <el-input v-model="searchForm.visitorName" placeholder="请输入" clearable />
        </el-form-item>
        <el-form-item label="受访人">
          <el-input v-model="searchForm.visitedPerson" placeholder="请输入" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择" clearable>
            <el-option label="访问中" value="VISITING" />
            <el-option label="已离开" value="LEFT" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
          <el-button @click="handleExport">导出</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="records" style="width: 100%" border>
        <el-table-column prop="visitorName" label="访客姓名" width="120" />
        <el-table-column prop="visitorPhone" label="手机号" width="130" />
        <el-table-column prop="visitorCompany" label="单位" width="150" />
        <el-table-column prop="visitedPerson" label="受访人" width="100" />
        <el-table-column prop="visitedDepartment" label="受访部门" width="120" />
        <el-table-column prop="visitReason" label="事由" show-overflow-tooltip />
        <el-table-column prop="visitTime" label="来访时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.visitTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="leaveTime" label="离开时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.leaveTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'VISITING' ? 'primary' : 'success'">
              {{ row.status === 'VISITING' ? '访问中' : '已离开' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="280" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button
              v-if="row.status === 'VISITING'"
              size="small"
              type="success"
              @click="handleCheckOut(row)"
            >
              签离
            </el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="editDialogVisible" title="编辑记录" width="600px">
      <el-form :model="editForm" ref="editFormRef" label-width="100px">
        <el-form-item label="访客姓名">
          <el-input v-model="editForm.visitorName" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="editForm.visitorPhone" />
        </el-form-item>
        <el-form-item label="身份证号">
          <el-input v-model="editForm.visitorIdCard" />
        </el-form-item>
        <el-form-item label="单位">
          <el-input v-model="editForm.visitorCompany" />
        </el-form-item>
        <el-form-item label="受访人">
          <el-input v-model="editForm.visitedPerson" />
        </el-form-item>
        <el-form-item label="受访部门">
          <el-input v-model="editForm.visitedDepartment" />
        </el-form-item>
        <el-form-item label="事由">
          <el-input v-model="editForm.visitReason" type="textarea" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="editForm.remark" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleEditSubmit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getAllVisitorRecords,
  searchVisitorRecords,
  updateVisitorRecord,
  checkOutVisitor,
  deleteVisitorRecord
} from '@/api'

const records = ref([])
const searchForm = ref({
  visitorName: '',
  visitedPerson: '',
  status: ''
})
const editDialogVisible = ref(false)
const editFormRef = ref(null)
const editForm = ref({})

const loadRecords = async () => {
  try {
    const res = await getAllVisitorRecords()
    records.value = res.data
  } catch (e) {
    ElMessage.error('加载记录失败')
  }
}

const handleSearch = async () => {
  try {
    const res = await searchVisitorRecords(searchForm.value)
    records.value = res.data
  } catch (e) {
    ElMessage.error('搜索失败')
  }
}

const handleReset = () => {
  searchForm.value = {
    visitorName: '',
    visitedPerson: '',
    status: ''
  }
  loadRecords()
}

const handleEdit = (row) => {
  editForm.value = { ...row }
  editDialogVisible.value = true
}

const handleEditSubmit = async () => {
  try {
    await updateVisitorRecord(editForm.value.id, editForm.value)
    ElMessage.success('更新成功')
    editDialogVisible.value = false
    loadRecords()
  } catch (e) {
    ElMessage.error(e.response?.data?.message || '更新失败')
  }
}

const handleCheckOut = async (row) => {
  try {
    await ElMessageBox.confirm('确认访客已离开？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await checkOutVisitor(row.id)
    ElMessage.success('签离成功')
    loadRecords()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '签离失败')
    }
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确认删除该记录？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteVisitorRecord(row.id)
    ElMessage.success('删除成功')
    loadRecords()
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.response?.data?.message || '删除失败')
    }
  }
}

const handleExport = () => {
  let csvContent = 'data:text/csv;charset=utf-8,'
  csvContent += '访客姓名,手机号,单位,受访人,受访部门,事由,来访时间,离开时间,状态,备注\n'
  records.value.forEach(record => {
    const row = [
      record.visitorName,
      record.visitorPhone,
      record.visitorCompany || '',
      record.visitedPerson,
      record.visitedDepartment || '',
      record.visitReason,
      formatDateTime(record.visitTime),
      formatDateTime(record.leaveTime),
      record.status === 'VISITING' ? '访问中' : '已离开',
      record.remark || ''
    ]
    csvContent += row.join(',') + '\n'
  })
  const encodedUri = encodeURI(csvContent)
  const link = document.createElement('a')
  link.setAttribute('href', encodedUri)
  link.setAttribute('download', '来访记录.csv')
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  ElMessage.success('导出成功')
}

const formatDateTime = (date) => {
  if (!date) return '-'
  return new Date(date).toLocaleString('zh-CN')
}

onMounted(() => {
  loadRecords()
})
</script>

<style scoped>
.visitor-records {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.search-form {
  margin-bottom: 20px;
}
</style>
