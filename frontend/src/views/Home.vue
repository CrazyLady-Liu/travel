<template>
  <div class="home">
    <el-card class="welcome-card">
      <h1>欢迎来到毛绒玩具回收平台</h1>
      <p>让闲置的毛绒玩具焕发新生</p>
      <el-button type="primary" size="large" @click="router.push('/create-order')">
        立即回收
      </el-button>
    </el-card>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()
</script>

<style scoped>
.home {
  padding: 40px;
}
.welcome-card {
  text-align: center;
  padding: 60px;
}
.welcome-card h1 {
  font-size: 32px;
  margin-bottom: 20px;
}
.welcome-card p {
  font-size: 18px;
  color: #606266;
  margin-bottom: 30px;
}
</style>
