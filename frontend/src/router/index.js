import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import MainLayout from '@/layout/MainLayout.vue'
import Login from '@/views/Login.vue'
import Home from '@/views/Home.vue'
import CreateOrder from '@/views/CreateOrder.vue'
import OrderList from '@/views/OrderList.vue'
import Messages from '@/views/Messages.vue'
import Admin from '@/views/Admin.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: MainLayout,
    redirect: '/',
    children: [
      {
        path: '/',
        name: 'Home',
        component: Home
      },
      {
        path: '/create-order',
        name: 'CreateOrder',
        component: CreateOrder
      },
      {
        path: '/orders',
        name: 'OrderList',
        component: OrderList
      },
      {
        path: '/messages',
        name: 'Messages',
        component: Messages
      },
      {
        path: '/admin',
        name: 'Admin',
        component: Admin,
        meta: { requiresAdmin: true }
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
  } else if (to.meta.requiresAdmin && !userStore.isAdmin()) {
    next('/')
  } else {
    next()
  }
})

export default router
