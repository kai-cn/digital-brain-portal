import request from '@/utils/request'


// 获取列表数据
export function getPageData(queryParams) {
    return request({
        url: '/meterage/empower/pageDataList',
        method: 'post',
        params: queryParams
    })
}

// 删除数据
export function delById(id) {
    return request({
        url: '/meterage/empower/delEmpowerById/?id='+id,
        method: 'post'
    })
}

// 根据id获取数据
export function getById(id) {
    return request({
        url: '/meterage/empower/getEmpowerById?id='+id,
        method: 'get'
    })
}

// 保存数据
export function saveData(object) {
    return request({
        url: '/meterage/empower/saveOrUpdateEmpower',
        method: 'post',
        data: object
    })
}
