<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../api'
const router=useRouter()
const username=ref('admin')
const password=ref('admin123')
const loading=ref(false)
const submit=async()=>{
  loading.value=true
  try{
    const r:any=await login({username:username.value,password:password.value})
    localStorage.setItem('token', r.data.token)
    localStorage.setItem('user', JSON.stringify(r.data.user))
    localStorage.setItem('permissions', JSON.stringify(r.data.permissions || []))
    ElMessage.success('登录成功')
    router.push('/dashboard')
  }finally{loading.value=false}
}
</script>
<template>
<div class="login">
  <div class="box">
    <h1>商业增强后台</h1>
    <p>JWT · RBAC · 审计日志 · MinIO · AI客服 · 数据大屏</p>
    <el-input v-model="username" size="large" placeholder="账号"/>
    <el-input v-model="password" size="large" type="password" show-password placeholder="密码" style="margin-top:16px"/>
    <el-button type="primary" size="large" style="width:100%;margin-top:20px" :loading="loading" @click="submit">登录</el-button>
    <div class="tips">默认账号：admin / admin123</div>
  </div>
</div>
</template>
<style scoped>
.login{min-height:100vh;display:flex;align-items:center;justify-content:center;background:linear-gradient(135deg,#0f172a,#2563eb)}
.box{width:460px;padding:38px;background:white;border-radius:22px;box-shadow:0 30px 80px #0004}
h1{margin:0}.tips,p{color:#64748b}.tips{text-align:center;margin-top:16px}
</style>
