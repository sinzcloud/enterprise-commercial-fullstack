<script setup lang="ts">
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import { getStats } from '../api'
const barRef=ref()
const pieRef=ref()
const stats=ref<any>({})
onMounted(async()=>{
  const res:any=await getStats()
  stats.value=res.data
  echarts.init(barRef.value).setOption({
    backgroundColor:'#0f172a',
    title:{text:'企业数据大屏',textStyle:{color:'#fff'}},
    tooltip:{},
    xAxis:{type:'category',data:['咨询','用户','文章','案例','文件','日志'],axisLabel:{color:'#cbd5e1'}},
    yAxis:{type:'value',axisLabel:{color:'#cbd5e1'}},
    series:[{type:'bar',data:[stats.value.inquiries,stats.value.users,stats.value.articles,stats.value.cases,stats.value.files,stats.value.logs]}]
  })
  echarts.init(pieRef.value).setOption({
    backgroundColor:'#0f172a',
    tooltip:{},
    series:[{type:'pie',radius:'60%',data:[
      {name:'咨询',value:stats.value.inquiries},
      {name:'文章',value:stats.value.articles},
      {name:'案例',value:stats.value.cases},
      {name:'文件',value:stats.value.files}
    ]}]
  })
})
</script>
<template>
<div style="min-height:calc(100vh - 120px);background:#020617;color:white;padding:24px;border-radius:18px">
  <h1>企业数据大屏</h1>
  <div style="display:grid;grid-template-columns:2fr 1fr;gap:20px">
    <div ref="barRef" style="height:520px"></div>
    <div ref="pieRef" style="height:520px"></div>
  </div>
</div>
</template>
