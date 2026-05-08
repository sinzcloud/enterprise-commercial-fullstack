<script setup lang="ts">
import { useRouter } from 'vue-router'
const r=useRouter()
const logout=()=>{localStorage.clear();r.push('/login')}
</script>
<template>
<el-container class="layout">
  <el-aside width="248px" class="aside">
    <div class="logo">Commercial Admin</div>
    <el-menu router background-color="#0f172a" text-color="#cbd5e1" active-text-color="#fff">
      <el-menu-item index="/dashboard">仪表盘</el-menu-item>
      <el-sub-menu index="sys"><template #title>系统管理</template>
        <el-menu-item index="/system/users">用户管理</el-menu-item>
        <el-menu-item index="/system/roles">角色管理</el-menu-item>
        <el-menu-item index="/system/menus">菜单权限</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="cms"><template #title>CMS管理</template>
        <el-menu-item index="/cms/banners">Banner管理</el-menu-item>
        <el-menu-item index="/cms/articles">文章管理</el-menu-item>
        <el-menu-item index="/cms/cases">案例管理</el-menu-item>
      </el-sub-menu>
      <el-menu-item index="/files">MinIO文件</el-menu-item>
      <el-menu-item index="/inquiries">咨询记录</el-menu-item>
      <el-menu-item index="/logs">操作日志</el-menu-item>
      <el-menu-item index="/ai-chat">AI客服</el-menu-item>
      <el-menu-item index="/big-screen">数据大屏</el-menu-item>
    </el-menu>
  </el-aside>
  <el-container>
    <el-header class="header"><b>企业商业增强版后台</b><el-button @click="logout">退出登录</el-button></el-header>
    <el-main><router-view/></el-main>
  </el-container>
</el-container>
</template>
<style scoped>
.layout{min-height:100vh}.aside{background:#0f172a}.logo{height:64px;color:white;font-weight:bold;font-size:20px;display:flex;align-items:center;padding-left:24px}.header{background:white;display:flex;align-items:center;justify-content:space-between;border-bottom:1px solid #ddd}
</style>
