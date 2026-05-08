<script setup lang="ts">
const f=reactive({name:'',phone:'',email:'',company:'',requirement:'',source:'官网'})
const msg=ref('')
const err=ref('')
const submit=async()=>{
  msg.value='';err.value=''
  if(!f.name||!f.requirement){err.value='请填写姓名和需求';return}
  try{
    const {post}=useApi()
    await post('/public/contact/submit',f)
    msg.value='提交成功，我们会尽快联系你'
    f.name='';f.phone='';f.email='';f.company='';f.requirement=''
  }catch(e:any){err.value=e.message||'提交失败'}
}
</script>
<template>
<form class="card" style="display:grid;gap:14px" @submit.prevent="submit">
  <input v-model="f.name" placeholder="姓名*"/>
  <input v-model="f.phone" placeholder="电话/微信"/>
  <input v-model="f.email" placeholder="邮箱"/>
  <input v-model="f.company" placeholder="公司"/>
  <textarea v-model="f.requirement" placeholder="需求*" rows="5"></textarea>
  <button class="btn">提交需求</button>
  <p style="color:green" v-if="msg">{{msg}}</p>
  <p style="color:red" v-if="err">{{err}}</p>
</form>
</template>
