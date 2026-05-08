<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { page, upload } from '../api'
import { ElMessage } from 'element-plus'
const rows=ref<any[]>([])
const q=reactive({page:1,size:10})
const load=async()=>{const r:any=await page('/admin/files',q);rows.value=r.data.records}
const before=async(file:File)=>{await upload(file);ElMessage.success('上传成功');load();return false}
onMounted(load)
</script>
<template>
<div class="page">
  <h2>MinIO 文件管理</h2>
  <div class="toolbar">
    <el-upload :before-upload="before" :show-file-list="false"><el-button type="primary">上传文件</el-button></el-upload>
    <span>文件会上传到 MinIO bucket：website</span>
  </div>
  <el-card>
    <el-table :data="rows" border>
      <el-table-column prop="id" label="ID" width="80"/>
      <el-table-column prop="originalName" label="原文件名"/>
      <el-table-column prop="bucket" label="Bucket"/>
      <el-table-column prop="contentType" label="类型"/>
      <el-table-column prop="sizeBytes" label="大小"/>
      <el-table-column label="访问地址" min-width="260">
        <template #default="{row}"><a :href="row.fileUrl" target="_blank">{{row.fileUrl}}</a></template>
      </el-table-column>
      <el-table-column prop="createdAt" label="上传时间"/>
    </el-table>
  </el-card>
</div>
</template>
