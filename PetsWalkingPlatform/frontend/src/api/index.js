import request from '@/utils/request'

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

export const getProfile = () => request({
  url: '/user/profile',
  method: 'get'
})

export const updateProfile = (data) => request({
  url: '/user/profile',
  method: 'put',
  data
})

export const getMyPets = () => request({
  url: '/pets/my',
  method: 'get'
})

export const createPet = (data) => request({
  url: '/pets',
  method: 'post',
  data
})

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
