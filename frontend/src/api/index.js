import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/api/auth/login',
    method: 'post',
    data
  })
}

export function register(data) {
  return request({
    url: '/api/auth/register',
    method: 'post',
    data
  })
}

export function createOrder(data) {
  return request({
    url: '/api/orders',
    method: 'post',
    data
  })
}

export function getUserOrders() {
  return request({
    url: '/api/orders',
    method: 'get'
  })
}

export function cancelOrder(id) {
  return request({
    url: `/api/orders/${id}/cancel`,
    method: 'post'
  })
}

export function getMessages() {
  return request({
    url: '/api/messages',
    method: 'get'
  })
}

export function getUnreadCount() {
  return request({
    url: '/api/messages/unread-count',
    method: 'get'
  })
}

export function markAsRead(id) {
  return request({
    url: `/api/messages/${id}/read`,
    method: 'post'
  })
}

export function getAllOrders() {
  return request({
    url: '/api/orders/admin/all',
    method: 'get'
  })
}

export function updateOrderPrice(id, data) {
  return request({
    url: `/api/orders/admin/${id}/price`,
    method: 'post',
    data
  })
}

export function schedulePickup(id, data) {
  return request({
    url: `/api/orders/admin/${id}/pickup`,
    method: 'post',
    data
  })
}

export function markAsPickedUp(id) {
  return request({
    url: `/api/orders/admin/${id}/picked-up`,
    method: 'post'
  })
}

export function completeOrder(id) {
  return request({
    url: `/api/orders/admin/${id}/complete`,
    method: 'post'
  })
}
