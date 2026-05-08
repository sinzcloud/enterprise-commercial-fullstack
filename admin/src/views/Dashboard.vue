<script setup lang="ts">
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import { getStats } from '../api'
const stats=ref<any>({})
const chartRef=ref()
onMounted(async()=>{
  const r:any=await getStats()
  stats.value=r.data
  echarts.init(chartRef.value).setOption({
    tooltip:{},
    xAxis:{type:'category',data:['咨询','用户','文章','案例','文件','日志']},
    yAxis:{type:'value'},
    series:[{type:'bar',data:[stats.value.inquiries,stats.value.users,stats.value.articles,stats.value.cases,stats.value.files,stats.value.logs]}]
  })
})
</script>
<template>
<div class="page">
  <h2>仪表盘</h2>
  <el-row :gutter="20">
    <el-col :span="4" v-for="(v,k) in stats" :key="k">
      <el-card><div class="num">{{v}}</div><div class="card-title">{{k}}</div></el-card>
    </el-col>
  </el-row>
  <el-card style="margin-top:20px"><div ref="chartRef" style="height:360px"></div></el-card>
</div>
</template>
