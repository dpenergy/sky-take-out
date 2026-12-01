import type { Result } from "@/types/common"
import request from "@/util/request" // 使用自定义的aixos实例发送异步请求

export const getStatusApi = ():Promise<Result | undefined> => request.get('/admi/shop/status')
export const changeStatusApi = (status:number):Promise<Result | undefined> => request.put(`/admi/shop/status?status=${status}`)