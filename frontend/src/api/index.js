import request from '@/utils/request'

export const authApi = {
  login(data) {
    return request({
      url: '/auth/login',
      method: 'post',
      data
    })
  },
  sendCode(data) {
    return request({
      url: '/auth/send-code',
      method: 'post',
      data
    })
  },
  getUserInfo() {
    return request({
      url: '/auth/user-info',
      method: 'get'
    })
  }
}

export const overtimeApi = {
  getList(params) {
    return request({
      url: '/overtime/list',
      method: 'get',
      params
    })
  },
  getApprovedList() {
    return request({
      url: '/overtime/approved',
      method: 'get'
    })
  },
  getDetail(id) {
    return request({
      url: `/overtime/${id}`,
      method: 'get'
    })
  },
  create(data) {
    return request({
      url: '/overtime/create',
      method: 'post',
      data
    })
  }
}

export const reimbursementApi = {
  getList(params) {
    return request({
      url: '/reimbursement/list',
      method: 'get',
      params
    })
  },
  getDetail(id) {
    return request({
      url: `/reimbursement/${id}`,
      method: 'get'
    })
  },
  create(data) {
    return request({
      url: '/reimbursement/create',
      method: 'post',
      data
    })
  },
  upload(id, formData) {
    return request({
      url: `/reimbursement/${id}/upload`,
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },
  cancel(id) {
    return request({
      url: `/reimbursement/${id}/cancel`,
      method: 'post'
    })
  }
}
