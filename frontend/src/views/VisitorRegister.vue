<template>
  <div class="visitor-register">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>来访登记</span>
        </div>
      </template>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-form-item label="访客姓名" prop="visitorName">
          <el-input v-model="form.visitorName" placeholder="请输入访客姓名" />
        </el-form-item>
        <el-form-item label="访客手机号" prop="visitorPhone">
          <el-input v-model="form.visitorPhone" placeholder="请输入访客手机号" />
        </el-form-item>
        <el-form-item label="身份证号" prop="visitorIdCard">
          <el-input v-model="form.visitorIdCard" placeholder="请输入身份证号（选填）" />
        </el-form-item>
        <el-form-item label="访客单位" prop="visitorCompany">
          <el-input v-model="form.visitorCompany" placeholder="请输入访客单位（选填）" />
        </el-form-item>
        <el-form-item label="受访人" prop="visitedPerson">
          <el-input v-model="form.visitedPerson" placeholder="请输入受访人姓名" />
        </el-form-item>
        <el-form-item label="受访部门" prop="visitedDepartment">
          <el-input v-model="form.visitedDepartment" placeholder="请输入受访部门（选填）" />
        </el-form-item>
        <el-form-item label="来访事由" prop="visitReason">
          <el-input v-model="form.visitReason" type="textarea" placeholder="请输入来访事由" />
        </el-form-item>
        <el-form-item label="来访时间" prop="visitTime">
          <el-date-picker
            v-model="form.visitTime"
            type="datetime"
            placeholder="选择来访时间"
            format="YYYY-MM-DD HH:mm:ss"
            value-format="YYYY-MM-DDTHH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="备注（选填）" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">提交登记</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createVisitorRecord } from '@/api'

const router = useRouter()
const formRef = ref(null)

const form = ref({
  visitorName: '',
  visitorPhone: '',
  visitorIdCard: '',
  visitorCompany: '',
  visitedPerson: '',
  visitedDepartment: '',
  visitReason: '',
  visitTime: new Date(),
  remark: ''
})

const rules = {
  visitorName: [{ required: true, message: '请输入访客姓名', trigger: 'blur' }],
  visitorPhone: [{ required: true, message: '请输入访客手机号', trigger: 'blur' }],
  visitedPerson: [{ required: true, message: '请输入受访人姓名', trigger: 'blur' }],
  visitReason: [{ required: true, message: '请输入来访事由', trigger: 'blur' }],
  visitTime: [{ required: true, message: '请选择来访时间', trigger: 'change' }]
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await createVisitorRecord(form.value)
        ElMessage.success('登记成功')
        router.push('/records')
      } catch (e) {
        ElMessage.error(e.response?.data?.message || '登记失败')
      }
    }
  })
}

const handleReset = () => {
  formRef.value?.resetFields()
  form.value.visitTime = new Date()
}
</script>

<style scoped>
.visitor-register {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
