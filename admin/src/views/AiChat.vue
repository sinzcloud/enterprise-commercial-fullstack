<script setup lang="ts">
import { ref } from 'vue'
import { aiChat } from '../api'
const input=ref('')
const loading=ref(false)
const messages=ref<any[]>([{role:'assistant',content:'你好，我是企业官网 AI 客服，可以介绍服务、报价、项目方案。'}])
const send=async()=>{
  if(!input.value.trim())return
  const text=input.value
  messages.value.push({role:'user',content:text})
  input.value=''
  loading.value=true
  try{
    const r:any=await aiChat(text)
    messages.value.push({role:'assistant',content:r.data})
  }finally{loading.value=false}
}
</script>
<template>
<div class="page">
  <h2>AI 客服</h2>
  <el-card>
    <div style="height:480px;overflow:auto;background:#f8fafc;padding:20px;border-radius:12px">
      <div v-for="(m,i) in messages" :key="i" style="margin-bottom:14px" :style="{textAlign:m.role==='user'?'right':'left'}">
        <span style="display:inline-block;max-width:70%;padding:12px 16px;border-radius:16px" :style="{background:m.role==='user'?'#2563eb':'#fff',color:m.role==='user'?'#fff':'#111827'}">{{m.content}}</span>
      </div>
    </div>
    <div style="display:flex;gap:12px;margin-top:16px">
      <el-input v-model="input" size="large" placeholder="输入客户问题..." @keyup.enter="send"/>
      <el-button type="primary" size="large" :loading="loading" @click="send">发送</el-button>
    </div>
  </el-card>
</div>
</template>
