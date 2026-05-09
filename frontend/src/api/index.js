import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/api/property/login',
    method: 'post',
    data
  })
}

export function createVisitorRecord(data) {
  return request({
    url: '/api/visitor',
    method: 'post',
    data
  })
}

export function updateVisitorRecord(id, data) {
  return request({
    url: `/api/visitor/${id}`,
    method: 'put',
    data
  })
}

export function checkOutVisitor(id) {
  return request({
    url: `/api/visitor/${id}/checkout`,
    method: 'post'
  })
}

export function deleteVisitorRecord(id) {
  return request({
    url: `/api/visitor/${id}`,
    method: 'delete'
  })
}

export function getVisitorRecord(id) {
  return request({
    url: `/api/visitor/${id}`,
    method: 'get'
  })
}

export function getAllVisitorRecords() {
  return request({
    url: '/api/visitor',
    method: 'get'
  })
}

export function searchVisitorRecords(params) {
  return request({
    url: '/api/visitor/search',
    method: 'get',
    params
  })
}
