import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import MainLayout from '@/layout/MainLayout.vue'
import Login from '@/views/Login.vue'
import AppointmentCreate from '@/views/AppointmentCreate.vue'
import AppointmentList from '@/views/AppointmentList.vue'
import Profile from '@/views/Profile.vue'
import DoctorManage from '@/views/DoctorManage.vue'
import DataManage from '@/views/DataManage.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: MainLayout,
    redirect: '/appointment',
    children: [
      {
        path: '/appointment',
        name: 'AppointmentCreate',
        component: AppointmentCreate,
        meta: { title: '预约挂号' }
      },
      {
        path: '/appointments',
        name: 'AppointmentList',
        component: AppointmentList,
        meta: { title: '我的预约' }
      },
      {
        path: '/profile',
        name: 'Profile',
        component: Profile,
        meta: { title: '个人中心' }
      },
      {
        path: '/doctor-manage',
        name: 'DoctorManage',
        component: DoctorManage,
        meta: { title: '医生管理', admin: true }
      },
      {
        path: '/data-manage',
        name: 'DataManage',
        component: DataManage,
        meta: { title: '数据管理', admin: true }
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
  } else if (to.meta?.admin && !userStore.isAdmin()) {
    next('/')
  } else {
    next()
  }
})

export default router
