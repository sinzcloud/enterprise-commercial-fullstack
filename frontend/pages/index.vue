<script setup lang="ts">
const {get}=useApi()
const banners=ref<any[]>([])
onMounted(async()=>{try{const r:any=await get('/public/banners');banners.value=r.data}catch(e){}})
</script>
<template>
<main>
<section style="background:#0f172a;color:white;padding:120px 8%">
  <h1 style="font-size:52px">{{banners[0]?.title||'专注企业数字化系统建设'}}</h1>
  <p style="font-size:20px;color:#cbd5e1">{{banners[0]?.subtitle||'官网、后台、数据平台、AI 应用一站式开发服务'}}</p>
  <NuxtLink class="btn" to="/contact">免费咨询</NuxtLink>
</section>
<section class="page">
  <div class="container" style="display:grid;grid-template-columns:repeat(3,1fr);gap:24px">
    <div class="card">RBAC 权限后台</div>
    <div class="card">MinIO 文件系统</div>
    <div class="card">AI 客服与数据大屏</div>
  </div>
</section>
</main>
</template>
