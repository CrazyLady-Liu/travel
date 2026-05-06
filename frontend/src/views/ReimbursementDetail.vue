<template>
  <div class="reimbursement-detail">
    <el-page-header @back="() => $router.back()" content="报销申请详情" />
    <el-card style="margin-top: 20px;">
      <el-descriptions :column="2" border v-loading="loading">
        <el-descriptions-item label="报销单号">{{ detail.applicationNo }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(detail.status)">{{ getStatusText(detail.status) }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="当前环节">{{ getStepText(detail.currentStep) }}</el-descriptions-item>
        <el-descriptions-item label="报销金额">¥{{ detail.amount }}</el-descriptions-item>
        <el-descriptions-item label="出租车公司">{{ detail.taxiCompany || '-' }}</el-descriptions-item>
        <el-descriptions-item label="车牌号">{{ detail.taxiNo || '-' }}</el-descriptions-item>
        <el-descriptions-item label="起点">{{ detail.startLocation || '-' }}</el-descriptions-item>
        <el-descriptions-item label="终点">{{ detail.endLocation || '-' }}</el-descriptions-item>
        <el-descriptions-item label="乘车时间">{{ detail.travelTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="备注">{{ detail.remark || '-' }}</el-descriptions-item>
        <el-descriptions-item label="申请时间">{{ detail.createdAt }}</el-descriptions-item>
      </el-descriptions>

      <el-divider>凭证</el-divider>
      <div v-if="receiptUrls.length > 0" class="receipt-list">
        <div v-for="(url, index) in receiptUrls" :key="index" class="receipt-item">
          <img :src="url" alt="凭证" class="receipt-img" />
        </div>
      </div>
      <div v-else class="empty-receipt">
        <el-empty description="暂无凭证" />
      </div>

      <el-upload
        v-if="detail.status === 'PENDING' || detail.status === 'DEPARTMENT_APPROVED'"
        class="upload-receipt"
        :action="uploadUrl"
        :headers="uploadHeaders"
        :on-success="handleUploadSuccess"
        multiple
        :limit="10"
      >
        <el-button type="primary">上传凭证</el-button>
        <template #tip>
          <div class="el-upload__tip">
            支持jpg/png格式，最多上传10张
          </div>
        </template>
      </el-upload>

      <div v-if="detail.departmentRejectionReason" style="margin-top: 20px;">
        <el-alert
          title="部门驳回原因"
          :description="detail.departmentRejectionReason"
          type="warning"
          :closable="false"
        />
      </div>
      <div v-if="detail.financeRejectionReason" style="margin-top: 20px;">
        <el-alert
          title="财务驳回原因"
          :description="detail.financeRejectionReason"
          type="warning"
          :closable="false"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { reimbursementApi } from '@/api'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const route = useRoute()
const userStore = useUserStore()

const detail = ref({})
const loading = ref(false)

const receiptUrls = computed(() => {
  if (!detail.value.receiptUrls) return []
  return detail.value.receiptUrls.split(',').filter(url => url)
})

const uploadUrl = computed(() => {
  return `/api/reimbursement/${route.params.id}/upload`
})

const uploadHeaders = computed(() => {
  return {
    Authorization: `Bearer ${userStore.token}`
  }
})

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

const fetchDetail = async () => {
  loading.value = true
  try {
    const res = await reimbursementApi.getDetail(route.params.id)
    detail.value = res.data
  } catch (error) {
    ElMessage.error('获取详情失败')
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    ElMessage.success('上传成功')
    fetchDetail()
  } else {
    ElMessage.error(response.message || '上传失败')
  }
}

onMounted(() => {
  fetchDetail()
})
</script>

<style scoped>
.receipt-list {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.receipt-item {
  width: 200px;
  height: 200px;
  border: 1px solid #ddd;
  border-radius: 4px;
  overflow: hidden;
}

.receipt-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.empty-receipt {
  padding: 20px 0;
}

.upload-receipt {
  margin-top: 20px;
}
</style>
