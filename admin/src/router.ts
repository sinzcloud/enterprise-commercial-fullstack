import { createRouter, createWebHistory } from 'vue-router'
import Login from './views/Login.vue'
import Layout from './views/Layout.vue'
import Dashboard from './views/Dashboard.vue'
import Crud from './views/Crud.vue'
import Files from './views/Files.vue'
import AiChat from './views/AiChat.vue'
import BigScreen from './views/BigScreen.vue'

const configs:any = {
  '/system/users': { title:'用户管理', api:'/admin/system/users', add:'user:add', edit:'user:edit', del:'user:delete', fields:[['username','账号'],['nickname','昵称'],['email','邮箱'],['phone','手机'],['status','状态']] },
  '/system/roles': { title:'角色管理', api:'/admin/system/roles', add:'role:add', edit:'role:edit', del:'role:delete', fields:[['roleCode','角色编码'],['roleName','角色名称'],['status','状态'],['remark','备注']] },
  '/system/menus': { title:'菜单权限', api:'/admin/system/menus', fields:[['parentId','父级ID'],['menuName','菜单名'],['path','路径'],['component','组件'],['permission','权限标识'],['icon','图标'],['menuType','类型1菜单2按钮'],['sort','排序'],['visible','显示']] },
  '/cms/banners': { title:'Banner管理', api:'/admin/cms/banners', fields:[['title','标题'],['subtitle','副标题'],['imageUrl','图片'],['linkUrl','链接'],['sort','排序'],['status','状态']] },
  '/cms/articles': { title:'文章管理', api:'/admin/cms/articles', fields:[['title','标题'],['category','分类'],['summary','摘要'],['coverUrl','封面'],['content','内容'],['sort','排序'],['status','状态']] },
  '/cms/cases': { title:'案例管理', api:'/admin/cms/cases', fields:[['title','标题'],['industry','行业'],['techStack','技术栈'],['coverUrl','封面'],['summary','摘要'],['content','内容'],['sort','排序'],['status','状态']] },
  '/inquiries': { title:'咨询记录', api:'/admin/contact-inquiries', fields:[['name','姓名'],['phone','电话'],['email','邮箱'],['company','公司'],['requirement','需求'],['source','来源'],['status','状态'],['remark','备注']] },
  '/logs': { title:'操作日志', api:'/admin/logs', readonly:true, fields:[['username','操作人'],['operation','操作'],['method','方法'],['uri','接口'],['ip','IP'],['success','成功'],['costMs','耗时ms'],['errorMsg','错误']] }
}

const routes:any[] = [
  { path:'/login', component:Login },
  { path:'/', component:Layout, redirect:'/dashboard', children:[
    { path:'dashboard', component:Dashboard },
    ...Object.keys(configs).map(p => ({ path:p.substring(1), component:Crud, props:configs[p] })),
    { path:'files', component:Files },
    { path:'ai-chat', component:AiChat },
    { path:'big-screen', component:BigScreen }
  ]}
]

const router = createRouter({ history:createWebHistory(), routes })

router.beforeEach(to => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) return '/login'
  if (to.path === '/login' && token) return '/dashboard'
})

export default router
