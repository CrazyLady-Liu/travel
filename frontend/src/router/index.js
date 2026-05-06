import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/',
    component: () => import('@/layout/MainLayout.vue'),
    redirect: '/overtime',
    children: [
      {
        path: 'overtime',
        name: 'Overtime',
        component: () => import('@/views/OvertimeList.vue')
      },
      {
        path: 'overtime/create',
        name: 'OvertimeCreate',
        component: () => import('@/views/OvertimeCreate.vue')
      },
      {
        path: 'reimbursement',
        name: 'Reimbursement',
        component: () => import('@/views/ReimbursementList.vue')
      },
      {
        path: 'reimbursement/create',
        name: 'ReimbursementCreate',
        component: () => import('@/views/ReimbursementCreate.vue')
      },
      {
        path: 'reimbursement/:id',
        name: 'ReimbursementDetail',
        component: () => import('@/views/ReimbursementDetail.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router
