import request from '@/utils/request'

// 认证相关
export const login = (data) => request({
  url: '/auth/login',
  method: 'post',
  data
})

export const register = (data) => request({
  url: '/auth/register',
  method: 'post',
  data
})

// 用户相关
export const getProfile = () => request({
  url: '/user/profile',
  method: 'get'
})

export const updateProfile = (data) => request({
  url: '/user/profile',
  method: 'put',
  data
})

// 宠物相关
export const getMyPets = () => request({
  url: '/pets/my',
  method: 'get'
})

export const getPetById = (id) => request({
  url: `/pets/${id}`,
  method: 'get'
})

export const createPet = (data) => request({
  url: '/pets',
  method: 'post',
  data
})

export const updatePet = (id, data) => request({
  url: `/pets/${id}`,
  method: 'put',
  data
})

export const deletePet = (id) => request({
  url: `/pets/${id}`,
  method: 'delete'
})

// 订单相关
export const getPendingOrders = () => request({
  url: '/orders/pending',
  method: 'get'
})

export const getMyPublishedOrders = () => request({
  url: '/orders/my-published',
  method: 'get'
})

export const getMyTakenOrders = () => request({
  url: '/orders/my-taken',
  method: 'get'
})

export const getOrderById = (id) => request({
  url: `/orders/${id}`,
  method: 'get'
})

export const createOrder = (data) => request({
  url: '/orders',
  method: 'post',
  data
})

export const takeOrder = (id) => request({
  url: `/orders/${id}/take`,
  method: 'post'
})

export const completeOrder = (id) => request({
  url: `/orders/${id}/complete`,
  method: 'post'
})

export const cancelOrder = (id) => request({
  url: `/orders/${id}/cancel`,
  method: 'post'
})

// 通知相关
export const getMyNotifications = () => request({
  url: '/notifications/my',
  method: 'get'
})

export const getUnreadCount = () => request({
  url: '/notifications/unread-count',
  method: 'get'
})

export const markNotificationRead = (id) => request({
  url: `/notifications/${id}/read`,
  method: 'post'
})

export const markAllNotificationsRead = () => request({
  url: '/notifications/read-all',
  method: 'post'
})