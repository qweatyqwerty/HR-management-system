import request from '@/utils/request'

export function searchOneDepartment(params) {
  return request({
    url: '/departmentMasterList/searchOneDepartment',
    method: 'post',
    data: params
  })
}

export function searchDepartment(params) {
  return request({
    url: '/departmentMasterList/searchDepartment',
    method: 'post',
    data: params
  })
}

export function addDepartment(params) {
  return request({
    url: '/departmentMasterList/addDepartment',
    method: 'post',
    data: params
  })
}

export function updateDepartment(params) {
  return request({
    url: '/departmentMasterList/updateDepartment',
    method: 'post',
    data: params
  })
}

export function deleteDepartments(params) {
  return request({
    url: '/departmentMasterList/deleteDepartment',
    method: 'post',
    data: params
  })
}

export function uploadCsv(params) {
  return request({
    url: '/departmentMasterList/upload',
    method: 'post',
    data: params
  })
}

export function exportCsv(data) {
  return request({
    url: '/departmentMasterList/download',
    method: 'post',
    data,
    responseType: 'blob'
  })
}
