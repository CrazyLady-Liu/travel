import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/api/user/login',
    method: 'post',
    data
  })
}

export function register(data) {
  return request({
    url: '/api/user/register',
    method: 'post',
    data
  })
}

export function getProfile() {
  return request({
    url: '/api/user/profile',
    method: 'get'
  })
}

export function updateProfile(data) {
  return request({
    url: '/api/user/profile',
    method: 'put',
    data
  })
}

export function getPendingOrders() {
  return request({
    url: '/api/order/pending',
    method: 'get'
  })
}

export function getMyPublishedOrders() {
  return request({
    url: '/api/order/my-published',
    method: 'get'
  })
}

export function getMyTakenOrders() {
  return request({
    url: '/api/order/my-taken',
    method: 'get'
  })
}

export function getOrderDetail(id) {
  return request({
    url: `/api/order/${id}`,
    method: 'get'
  })
}

export function publishOrder(data) {
  return request({
    url: '/api/order/publish',
    method: 'post',
    data
  })
}

export function takeOrder(id) {
  return request({
    url: `/api/order/${id}/take`,
    method: 'post'
  })
}

export function completeOrder(id) {
  return request({
    url: `/api/order/${id}/complete`,
    method: 'post'
  })
}

export function cancelOrder(id) {
  return request({
    url: `/api/order/${id}/cancel`,
    method: 'post'
  })
}

export function getMyNotifications() {
  return request({
    url: '/api/notification/my',
    method: 'get'
  })
}

export function getUnreadCount() {
  return request({
    url: '/api/notification/unread-count',
    method: 'get'
  })
}

export function markNotificationRead(id) {
  return request({
    url: `/api/notification/${id}/read`,
    method: 'post'
  })
}

export function markAllNotificationsRead() {
  return request({
    url: '/api/notification/read-all',
    method: 'post'
  })
}
