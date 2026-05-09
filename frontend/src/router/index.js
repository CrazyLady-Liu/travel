import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import MainLayout from '@/layout/MainLayout.vue'
import Login from '@/views/Login.vue'
import PublishOrder from '@/views/PublishOrder.vue'
import OrderHall from '@/views/OrderHall.vue'
import MyOrders from '@/views/MyOrders.vue'
import Profile from '@/views/Profile.vue'
import Notifications from '@/views/Notifications.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: MainLayout,
    redirect: '/hall',
    children: [
      {
        path: '/hall',
        name: 'OrderHall',
        component: OrderHall,
        meta: { title: '接单大厅' }
      },
      {
        path: '/publish',
        name: 'PublishOrder',
        component: PublishOrder,
        meta: { title: '发布订单' }
      },
      {
        path: '/my-orders',
        name: 'MyOrders',
        component: MyOrders,
        meta: { title: '我的订单' }
      },
      {
        path: '/notifications',
        name: 'Notifications',
        component: Notifications,
        meta: { title: '消息通知' }
      },
      {
        path: '/profile',
        name: 'Profile',
        component: Profile,
        meta: { title: '个人中心' }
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
