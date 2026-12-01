import type { Classify, ClassifySearchInfo } from "@/types/classify"
import type { Result } from "@/types/common"
import request from "@/util/request"

export const queryClassifyListApi = (searchInfo:ClassifySearchInfo):Promise<Result|undefined> => request.get(`/admi/classify?name=${searchInfo.name}&type=${searchInfo.type}&currentPage=${searchInfo.currentPage}&pageSize=${searchInfo.pageSize}`)

export const addClassifyApi = (classify:Classify):Promise<Result|undefined> => request.post('/admi/classify',classify)

export const deleteClassifyApi = (id:number):Promise<Result|undefined> => request.delete(`/admi/classify?id=${id}`)

export const editClassifyApi = (classify:Classify):Promise<Result|undefined> => request.put('/admi/classify',classify)





