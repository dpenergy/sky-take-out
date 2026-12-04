import type { Dish,DishSearchInfo } from "@/types/dish"
import type { Result } from "@/types/common"
import request from "@/util/request"

export const queryDishListApi = (searchInfo:DishSearchInfo):Promise<Result|undefined> => request.get(`/admi/dish?name=${searchInfo.name}&startPrice=${searchInfo.startPrice}&endPrice=${searchInfo.endPrice}&currentPage=${searchInfo.currentPage}&pageSize=${searchInfo.pageSize}`)

export const addDishApi = (dish:Dish):Promise<Result|undefined> => request.post('/admi/dish',dish)

export const deleteDishApi = (id:number):Promise<Result|undefined> => request.delete(`/admi/dish?id=${id}`)

export const editDishApi = (dish:Dish):Promise<Result|undefined> => request.put('/admi/dish',dish)
