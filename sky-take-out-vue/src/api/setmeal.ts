import type { Setmeal,SetmealSearchInfo } from "@/types/setmeal"
import type { Result } from "@/types/common"
import request from "@/util/request"

export const querySetmealListApi = (searchInfo:SetmealSearchInfo):Promise<Result|undefined> => request.get(`/admi/setmeal?name=${searchInfo.name}&startPrice=${searchInfo.startPrice}&endPrice=${searchInfo.endPrice}&currentPage=${searchInfo.currentPage}&pageSize=${searchInfo.pageSize}`)

export const addSetmealApi = (setmeal:Setmeal):Promise<Result|undefined> => request.post('/admi/setmeal',setmeal)

export const deleteSetmealApi = (id:number):Promise<Result|undefined> => request.delete(`/admi/setmeal?id=${id}`)

export const editSetmealApi = (setmeal:Setmeal):Promise<Result|undefined> => request.put('/admi/setmeal',setmeal)
