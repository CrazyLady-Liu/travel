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

export function getDepartments() {
  return request({
    url: '/api/department',
    method: 'get'
  })
}

export function getDoctors() {
  return request({
    url: '/api/doctor',
    method: 'get'
  })
}

export function getDoctorsByDepartment(departmentId) {
  return request({
    url: `/api/doctor/department/${departmentId}`,
    method: 'get'
  })
}

export function getDoctorSchedules(doctorId) {
  return request({
    url: `/api/schedule/doctor/${doctorId}`,
    method: 'get'
  })
}

export function createAppointment(data) {
  return request({
    url: '/api/appointment',
    method: 'post',
    data
  })
}

export function getMyAppointments() {
  return request({
    url: '/api/appointment/my',
    method: 'get'
  })
}

export function cancelAppointment(id) {
  return request({
    url: `/api/appointment/${id}/cancel`,
    method: 'put'
  })
}

export function getAppointmentDetail(id) {
  return request({
    url: `/api/appointment/${id}`,
    method: 'get'
  })
}

export function getAllAppointments(params) {
  return request({
    url: '/api/appointment',
    method: 'get',
    params
  })
}

export function createDoctor(data) {
  return request({
    url: '/api/doctor',
    method: 'post',
    data
  })
}

export function updateDoctor(id, data) {
  return request({
    url: `/api/doctor/${id}`,
    method: 'put',
    data
  })
}

export function deleteDoctor(id) {
  return request({
    url: `/api/doctor/${id}`,
    method: 'delete'
  })
}

export function createSchedule(data) {
  return request({
    url: '/api/schedule',
    method: 'post',
    data
  })
}

export function deleteSchedule(id) {
  return request({
    url: `/api/schedule/${id}`,
    method: 'delete'
  })
}
