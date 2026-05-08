<script setup lang="ts">
const {get}=useApi();const list=ref<any[]>([])
onMounted(async()=>{const r:any=await get('/public/cases');list.value=r.data})
</script>
<template><main class="page"><div class="container"><h1>客户案例</h1><div style="display:grid;grid-template-columns:repeat(3,1fr);gap:24px"><div class="card" v-for="a in list" :key="a.id"><h2>{{a.title}}</h2><p>{{a.summary}}</p><b>{{a.techStack}}</b></div></div></div></main></template>
