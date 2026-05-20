import request from '@/utils/request'

export function searchOneEmployee(params) {
  return request({
    url: '/employeeMasterList/searchOneEmployee',
    method: 'post',
    data: params
  })
}

export function searchEmployee(params) {
  return request({
    url: '/employeeMasterList/searchEmployee',
    method: 'post',
    data: params
  })
}

export function addEmployee(params) {
  return request({
    url: '/employeeMasterList/addEmployee',
    method: 'post',
    data: params
  })
}

export function updateEmployee(params) {
  return request({
    url: '/employeeMasterList/updateEmployee',
    method: 'post',
    data: params
  })
}

export function deleteEmployees(params) {
  return request({
    url: '/employeeMasterList/deleteEmployee',
    method: 'post',
    data: params
  })
}

export function uploadCsv(params) {
  return request({
    url: '/employeeMasterList/upload',
    method: 'post',
    data: params
  })
}

export function exportCsv(data) {
  return request({
    url: '/employeeMasterList/download',
    method: 'post',
    data,
    responseType: 'blob'
  })
}
