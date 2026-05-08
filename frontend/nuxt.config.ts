export default defineNuxtConfig({
  compatibilityDate: '2026-05-04',
  modules: ['@nuxtjs/tailwindcss'],
  css: ['~/assets/css/main.css'],
  runtimeConfig: { public: { apiBase: process.env.NUXT_PUBLIC_API_BASE || 'http://localhost:8080/api' } },
  app: {
    head: {
      title: '企业数字化官网',
      meta: [{ charset:'utf-8' }, { name:'viewport', content:'width=device-width, initial-scale=1' }]
    }
  }
})
