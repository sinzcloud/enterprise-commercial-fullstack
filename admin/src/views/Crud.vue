<script setup lang="ts">
import { onMounted, reactive, ref, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { page, create, update, remove } from '../api'
import { hasPerm } from '../perm'
const props=defineProps<{title:string;api:string;fields:any[];readonly?:boolean;add?:string;edit?:string;del?:string}>()
const rows=ref<any[]>([])
const total=ref(0)
const q=reactive({page:1,size:10,keyword:''})
const visible=ref(false)
const form=ref<any>({})
const id=ref<any>(null)
const load=async()=>{const r:any=await page(props.api,q);rows.value=r.data.records;total.value=r.data.total}
watch(()=>props.api,()=>{q.page=1;load()})
const canAdd=()=>!props.readonly && (!props.add || hasPerm(props.add))
const canEdit=()=>!props.readonly && (!props.edit || hasPerm(props.edit))
const canDel=()=>!props.readonly && (!props.del || hasPerm(props.del))
const add=()=>{id.value=null;form.value={};visible.value=true}
const edit=(row:any)=>{id.value=row.id;form.value={...row};visible.value=true}
const save=async()=>{id.value?await update(props.api,id.value,form.value):await create(props.api,form.value);ElMessage.success('保存成功');visible.value=false;load()}
const delRow=async(row:any)=>{await ElMessageBox.confirm('确定删除吗？','提示');await remove(props.api,row.id);ElMessage.success('删除成功');load()}
onMounted(load)
</script>
<template>
<div class="page">
  <h2>{{title}}</h2>
  <div class="toolbar">
    <el-input v-model="q.keyword" clearable placeholder="关键词" style="width:260px"/>
    <el-button type="primary" @click="q.page=1;load()">查询</el-button>
    <el-button v-if="canAdd()" type="success" @click="add">新增</el-button>
  </div>
  <el-card>
    <el-table :data="rows" border>
      <el-table-column prop="id" label="ID" width="80"/>
      <el-table-column v-for="f in fields" :key="f[0]" :prop="f[0]" :label="f[1]" min-width="130" show-overflow-tooltip/>
      <el-table-column label="操作" width="180" fixed="right" v-if="canEdit() || canDel()">
        <template #default="{row}">
          <el-button v-if="canEdit()" size="small" @click="edit(row)">编辑</el-button>
          <el-button v-if="canDel()" size="small" type="danger" @click="delRow(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div style="margin-top:16px;display:flex;justify-content:flex-end">
      <el-pagination v-model:current-page="q.page" v-model:page-size="q.size" :total="total" layout="total,prev,pager,next" @current-change="load"/>
    </div>
  </el-card>
  <el-dialog v-model="visible" title="编辑" width="760px">
    <el-form label-width="110px">
      <el-form-item v-for="f in fields" :key="f[0]" :label="f[1]">
        <el-input v-if="['content','summary','remark','requirement','params','errorMsg'].includes(f[0])" v-model="form[f[0]]" type="textarea" rows="4"/>
        <el-input-number v-else-if="['status','sort','visible','parentId','menuType','success'].includes(f[0])" v-model="form[f[0]]" style="width:100%"/>
        <el-input v-else v-model="form[f[0]]"/>
      </el-form-item>
    </el-form>
    <template #footer><el-button @click="visible=false">取消</el-button><el-button type="primary" @click="save">保存</el-button></template>
  </el-dialog>
</div>
</template>
