<template>
  <div class="overtime-create">
    <el-card>
      <template #header>
        <span>新建加班记录</span>
      </template>
      <el-form :model="form" label-width="100px" style="max-width: 600px; margin: 0 auto;">
        <el-form-item label="加班日期" required>
          <el-date-picker
            v-model="form.overtimeDate"
            type="date"
            placeholder="选择日期"
            style="width: 100%;"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="开始时间" required>
          <el-time-picker
            v-model="form.startTime"
            placeholder="选择时间"
            style="width: 100%;"
            value-format="HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="结束时间" required>
          <el-time-picker
            v-model="form.endTime"
            placeholder="选择时间"
            style="width: 100%;"
            value-format="HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="加班原因">
          <el-input
            v-model="form.reason"
            type="textarea"
            :rows="4"
            placeholder="请输入加班原因"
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
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { overtimeApi } from '@/api'
import { ElMessage } from 'element-plus'

const router = useRouter()

const form = reactive({
  overtimeDate: '',
  startTime: '',
  endTime: '',
  reason: ''
})

const submitting = ref(false)

const handleSubmit = async () => {
  if (!form.overtimeDate || !form.startTime || !form.endTime) {
    ElMessage.warning('请填写必填项')
    return
  }
  submitting.value = true
  try {
    await overtimeApi.create(form)
    ElMessage.success('创建成功')
    router.push('/overtime')
  } catch (error) {
    console.error(error)
  } finally {
    submitting.value = false
  }
}
</script>

<style scoped>
</style>
