export interface SetmealSearchInfo {
    name: string,
    // 价格范围留空代表不限制，前端保留undefined才能正常显示placeholder，发送请求前会转换成number
    startPrice: number|undefined,
    endPrice: number|undefined,
    currentPage: number,
    pageSize: number
}

export interface Setmeal {
    id: number,
    name: string,
    price: number,
    status: number, // 1-启用，0-禁用
    createTime: string,
    updateTime: string
}