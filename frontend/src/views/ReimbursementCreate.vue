<template>
  <div class="reimbursement-create">
    <el-card>
      <template #header>
        <span>新建报销申请</span>
      </template>
      <el-form :model="form" label-width="120px" style="max-width: 700px; margin: 0 auto;">
        <el-form-item label="关联加班记录" required>
          <el-select v-model="form.overtimeRecordId" placeholder="请选择已审核通过的加班记录" style="width: 100%;">
            <el-option
              v-for="item in overtimeList"
              :key="item.id"
              :label="`${item.overtimeDate} ${item.startTime}-${item.endTime} (${item.duration}小时)`"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="出租车公司">
          <el-input v-model="form.taxiCompany" placeholder="请输入出租车公司" />
        </el-form-item>
        <el-form-item label="车牌号">
          <el-input v-model="form.taxiNo" placeholder="请输入车牌号" />
        </el-form-item>
        <el-form-item label="起点">
          <el-input v-model="form.startLocation" placeholder="请输入起点" />
        </el-form-item>
        <el-form-item label="终点">
          <el-input v-model="form.endLocation" placeholder="请输入终点" />
        </el-form-item>
        <el-form-item label="乘车时间">
          <el-date-picker
            v-model="form.travelTime"
            type="datetime"
            placeholder="选择时间"
            style="width: 100%;"
            value-format="YYYY-MM-DD HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="报销金额" required>
          <el-input-number v-model="form.amount" :min="0" :precision="2" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input
            v-model="form.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">提交</el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { reimbursementApi, overtimeApi } from '@/api'
import { ElMessage } from 'element-plus'

const router = useRouter()

const form = reactive({
  overtimeRecordId: null,
  taxiCompany: '',
  taxiNo: '',
  startLocation: '',
  endLocation: '',
  travelTime: '',
  amount: 0,
  remark: ''
})

const overtimeList = ref([])
const submitting = ref(false)

const fetchOvertimeList = async () => {
  try {
    const res = await overtimeApi.getApprovedList()
    overtimeList.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleSubmit = async () => {
  if (!form.overtimeRecordId || !form.amount) {
    ElMessage.warning('请填写必填项')
    return
  }
  submitting.value = true
  try {
    const res = await reimbursementApi.create(form)
    ElMessage.success('创建成功')
    router.push(`/reimbursement/${res.data.id}`)
  } catch (error) {
    console.error(error)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchOvertimeList()
})
</script>

<style scoped>
</style>
