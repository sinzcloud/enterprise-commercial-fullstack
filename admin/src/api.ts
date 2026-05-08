import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from './router'

const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || 'http://localhost:8080/api',
  timeout: 30000
})

api.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

api.interceptors.response.use(
  res => {
    const data = res.data
    if (data && data.code !== 200) {
      ElMessage.error(data.message || '请求失败')
      return Promise.reject(data)
    }
    return data
  },
  err => {
    if (err.response?.status === 401 || err.response?.status === 403) {
      localStorage.removeItem('token')
      router.push('/login')
    }
    ElMessage.error(err.response?.data?.message || err.message || '网络异常')
    return Promise.reject(err)
  }
)

export default api
export const login = (data:any) => api.post('/auth/login', data)
export const getStats = () => api.get('/admin/dashboard/stats')
export const page = (url:string, params:any) => api.get(url, { params })
export const create = (url:string, data:any) => api.post(url, data)
export const update = (url:string, id:number, data:any) => api.put(`${url}/${id}`, data)
export const remove = (url:string, id:number) => api.delete(`${url}/${id}`)
export const upload = (file:File) => {
  const form = new FormData()
  form.append('file', file)
  return api.post('/admin/files/upload', form, { headers: { 'Content-Type': 'multipart/form-data' } })
}
export const aiChat = (message:string) => api.post('/admin/ai/chat', { message })
