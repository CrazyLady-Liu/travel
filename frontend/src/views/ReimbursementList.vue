<template>
  <div class="reimbursement-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>报销申请列表</span>
          <el-button type="primary" @click="$router.push('/reimbursement/create')">新建报销申请</el-button>
        </div>
      </template>
      <el-table :data="list" v-loading="loading">
        <el-table-column prop="applicationNo" label="报销单号" width="180" />
        <el-table-column prop="amount" label="报销金额" width="120">
          <template #default="{ row }">
            ¥{{ row.amount }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="currentStep" label="当前环节" width="120">
          <template #default="{ row }">
            {{ getStepText(row.currentStep) }}
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="申请时间" width="180" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" link @click="viewDetail(row.id)">查看</el-button>
            <el-button type="danger" link @click="handleCancel(row)" v-if="row.status === 'PENDING'">撤销</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :total="total"
        @current-change="fetchList"
        style="margin-top: 20px; justify-content: flex-end;"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { reimbursementApi } from '@/api'
import { ElMessage, ElMessageBox } from 'element-plus'

const router = useRouter()

const list = ref([])
const loading = ref(false)
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)

const getStatusType = (status) => {
  const typeMap = {
    'PENDING': 'warning',
    'DEPARTMENT_APPROVED': 'primary',
    'FINANCE_APPROVED': 'success',
    'REJECTED': 'danger',
    'CANCELLED': 'info'
  }
  return typeMap[status] || 'info'
}

const getStatusText = (status) => {
  const textMap = {
    'PENDING': '待审批',
    'DEPARTMENT_APPROVED': '部门已批',
    'FINANCE_APPROVED': '财务已批',
    'REJECTED': '已驳回',
    'CANCELLED': '已撤销'
  }
  return textMap[status] || status
}

const getStepText = (step) => {
  const textMap = {
    'DEPARTMENT': '部门审批',
    'FINANCE': '财务审批'
  }
  return textMap[step] || step
}

const fetchList = async () => {
  loading.value = true
  try {
    const res = await reimbursementApi.getList({ pageNum: pageNum.value, pageSize: pageSize.value })
    list.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取列表失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

const viewDetail = (id) => {
  router.push(`/reimbursement/${id}`)
}

const handleCancel = async (row) => {
  try {
    await ElMessageBox.confirm('确定要撤销该申请吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await reimbursementApi.cancel(row.id)
    ElMessage.success('撤销成功')
    fetchList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error(error)
    }
  }
}

onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
