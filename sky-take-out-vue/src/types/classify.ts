export interface Classify {
    id: number,
    name: string,
    status: number,
    type: number,
    // 后端的时间对象经过序列化后就是字符串了，所以直接使用字符串接收就行了
    createTime: string,
    updateTime: string
}

export interface ClassifySearchInfo {
    name: string,
    type: number|undefined,
    currentPage: number,
    pageSize: number
}