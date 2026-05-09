import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import MainLayout from '@/layout/MainLayout.vue'
import Login from '@/views/Login.vue'
import VisitorRegister from '@/views/VisitorRegister.vue'
import VisitorRecords from '@/views/VisitorRecords.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: MainLayout,
    redirect: '/register',
    children: [
      {
        path: '/register',
        name: 'VisitorRegister',
        component: VisitorRegister
      },
      {
        path: '/records',
        name: 'VisitorRecords',
        component: VisitorRecords
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()

  if (to.path !== '/login' && !userStore.token) {
    next('/login')
  } else {
    next()
  }
})

export default router
