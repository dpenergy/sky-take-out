<script setup lang="ts">
import {ref,onMounted} from 'vue'
import type { Setmeal, SetmealSearchInfo } from '@/types/setmeal'
import {type TableColumnCtx , type FormInstance, ElMessage, ElMessageBox} from 'element-plus'
import { addSetmealApi, deleteSetmealApi, editSetmealApi, querySetmealListApi } from '@/api/setmeal'
import type { Result } from '@/types/common'


// --------------- 搜索栏 --------------- 
const searchInfo = ref<SetmealSearchInfo>({name:'',startPrice:undefined,endPrice:undefined,currentPage:1,pageSize:10})
const search = async () => {
    if(searchInfo.value.startPrice == undefined) {
        // 如果直接将undefined传递给后端的话它会变成字符串undefined
        // 前端保留这个undefined才能正常的显示placeholder
        // 但是将请求发送到后端的时候需要确保当前这个startPrice是number类型
        searchInfo.value.startPrice = 0
    }
    if(searchInfo.value.endPrice == undefined) {
        searchInfo.value.endPrice = 0
    }

    const res = await querySetmealListApi(searchInfo.value)
    if(res) {
        if(res.code) {
            total.value = res.data.total
            setmealList.value = res.data.resultList // any类型的变量既可以赋值给任意类型的变量，也接受任意类型的变量
        } else {
            ElMessage.error(res.msg)
        }
    } else {
        ElMessage.error('套餐列表查询异常！请联系管理员！')
    }

    if(searchInfo.value.startPrice == 0) {
        searchInfo.value.startPrice = undefined
    }
    if(searchInfo.value.endPrice == 0) {
        searchInfo.value.endPrice = undefined
    }
}
const clear = () => {
    searchInfo.value.name = ''
    searchInfo.value.startPrice = 0
    searchInfo.value.endPrice = 0
    search()
}
const addOperation = ref(false) 
const add = () => {
    formRef.value?.clearValidate()
    addOperation.value = true
    theSetmeal.value = {id:-1,name:'',price:0,status:1,createTime:'',updateTime:''}
    showDialog.value = true
}


// --------------- 表格 --------------- 
const setmealList = ref<Setmeal[]>([])
const edit = (setmeal:Setmeal) => {
    // 情况对话框残留校验信息
    formRef.value?.clearValidate()
    addOperation.value = false

    theSetmeal.value = JSON.parse(JSON.stringify(setmeal)) // 拷贝setmeal对象，确保临时修改不会影响原对象

    showDialog.value = true
}
const change = async (setmeal:Setmeal) => {
    theSetmeal.value = JSON.parse(JSON.stringify(setmeal))
    theSetmeal.value.status = setmeal.status ? 0 : 1
    const res = await editSetmealApi(theSetmeal.value)
    handleResult(res,'套餐状态修改按钮异常，请联系管理员')
    search()
}
const deleteSetmeal = async (id:number) => {
     ElMessageBox.confirm(
    '您确删除'+theSetmeal.value.name+'吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'primary',
    }
  )
    .then(async () => {
         const res = await deleteSetmealApi(id)
        handleResult(res,'删除菜品操作异常')
        search()
    })
   
    showDialog.value = false
}


// --------------- 分页条 --------------- 
const total = ref(0)
const handleCurrentChange = () => {
    search()
}
const handleSizeChange = () => {
    search()
}


// --------------- 对话框 --------------- 
const formRef = ref<FormInstance>()
const showDialog = ref(false)
const theSetmeal = ref<Setmeal>({id:-1,name:'',price:0,status:1,createTime:'',updateTime:''})

const rules = ref({
  name: [
    { required: true, message: '套餐名称为必填项', trigger: 'blur' },
    { pattern: /^.{1,50}$/, message: '长度必须在1-10之间', trigger: 'blur' },
  ],
  price: [
    { required: true, message: '价格为必填项', trigger: 'blur' },
  ],
})
const cancel = () => {
    showDialog.value = false
}
const confirm = async () => {
    // validate()校验通过时resolve为true，不通过时会reject，这里用catch兜底成false，不通过就中止提交
    const valid = await formRef.value?.validate().catch(() => false)
    if (!valid) return

    let res;
    if(addOperation.value) { // 新增操作
        res = await addSetmealApi(theSetmeal.value)
        handleResult(res,'新增套餐操作异常，请联系管理员！')
    } else { // 修改操作
        res = await editSetmealApi(theSetmeal.value)
        handleResult(res,'修改套餐信息操作异常，请联系管理员！')
    }

    search()
    showDialog.value = false
}


// --------------- 工具 ---------------
const formatTime = (_row: Setmeal, _column: TableColumnCtx<Setmeal>, cellValue: string): string => {
    // 这里可以确保cellValue是一个字符串所以可以直接使用replace这个内置的String原型链上的方法
    return cellValue ? cellValue.replace('T', ' ') : ''
}
const stringTimeFromat = (time:string) => {
    return time ? time.replace('T', ' ') : ''
}

/**
 * 结果只用于提示操作状态不涉及数据交互就可以之间使用该函数
 */
const handleResult = (res:Result|undefined,errorPromotion:string) => {
    if(res) {
        if(res.code) {
            ElMessage.success(res.msg)
        } else {
            ElMessage.error(res.msg)
        }
    } else {
        ElMessage(errorPromotion)
    }
}

// --------------- 钩子函数 ---------------
onMounted(() => {
  search()  
})

</script>
<template>
    <!-- searchInfo: {{ searchInfo }}<br> -->
    <!-- theSetmeal: {{ theSetmeal }}<br> -->
    <!-- setmealList: {{ setmealList }} -->
    <!-- 搜索栏 -->
    <el-form :inline="true">
        <el-form-item label="套餐名称">
            <el-input style="width: 180px" v-model="searchInfo.name" placeholder="请输套餐名称"/>
        </el-form-item>
        <el-form-item label="价格范围">
            <el-input-number style="width: 130px" :min="0" :controls="false" v-model="searchInfo.startPrice" placeholder="最低价格"/>
            <span style="margin: 0 5px">-</span>
            <el-input-number style="width: 130px" :min="0" :controls="false" v-model="searchInfo.endPrice" placeholder="最高价格"/>
        </el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="danger" @click="clear">清空</el-button>
        <el-button type="primary" @click="add">+新增套餐</el-button>
    </el-form>

    <!-- 表格 -->
    <el-table :data="setmealList" stripe style="width: 100%">
        <el-table-column prop="id" label="序号" width="180" align="center"/>
        <el-table-column prop="name" label="名称" width="180" align="center"/>
        <el-table-column prop="price" label="价格(元)" width="180" align="center"/>
        <el-table-column label="状态" width="180" align="center">
            <template #default="scope">
                <el-tag v-if="scope.row.status" type="success">启用</el-tag>
                <el-tag v-else type="danger">禁用</el-tag>
            </template>
        </el-table-column>
        <el-table-column prop="createTime" label="推出日期" width="180" :formatter="formatTime" align="center"/>
        <el-table-column prop="updateTime" label="更新日期" width="180" :formatter="formatTime" align="center"/>
        <el-table-column label="操作" align="center">
            <template #default="scope">
                <el-button type="primary" size="small" @click="edit(scope.row)">修改</el-button>
                <el-button type="danger" size="small" @click="change(scope.row)">
                    {{ scope.row.status ? '禁用' : '启用'}}
                </el-button>
            </template>
        </el-table-column>
    </el-table>

    <!-- 分页条 -->
    <el-pagination
      v-model:current-page="searchInfo.currentPage"
      v-model:page-size="searchInfo.pageSize"
      :page-sizes="[5, 10, 20, 50, 100]"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />


    <!-- 对话框 -->
    <el-dialog v-model="showDialog" title="套餐" width="500">
        <el-form ref="formRef" :model="theSetmeal" :rules="rules">

            <el-form-item prop="name" label="套餐名称:">
                <!-- disabled属性可以设置为禁用 -->
                <el-input v-model="theSetmeal.name" placeholder="请输入套餐名称" autocomplete="off"/>
            </el-form-item>
            <el-form-item prop="price" label="价格:">
                <el-input-number v-model="theSetmeal.price" :min="0" :precision="2" placeholder="请输入套餐价格"/>
            </el-form-item>
            <el-form-item v-if="theSetmeal.id != -1" label="状态:">
                <el-select v-model="theSetmeal.status" placeholder="选择状态">
                    <el-option label="启用" :value="1" />
                    <el-option label="禁用" :value="0" />
                </el-select>
            </el-form-item>
            <el-form-item v-if="theSetmeal.id != -1" label="该套餐id值:">
                <!-- disabled属性可以设置为禁用 -->
                <span>{{ theSetmeal.id }}</span>
            </el-form-item>
            <el-form-item v-if="theSetmeal.id != -1" label="推出日期:">
                <span>{{ stringTimeFromat(theSetmeal.createTime) }}</span>
            </el-form-item>
            <el-form-item v-if="theSetmeal.id != -1" label="更新日期:">
                <span>{{ stringTimeFromat(theSetmeal.updateTime) }}</span>
            </el-form-item>
        </el-form>
        <template #footer>
            <div class="dialog-footer">
                <el-button @click="cancel" >取消</el-button>
                <el-button type="primary" @click="confirm">{{ addOperation ? '确认添加' : '确认修改' }}</el-button>
                <el-button v-if="theSetmeal.id != -1" type="danger" @click="deleteSetmeal(theSetmeal.id)" >删除套餐</el-button>
            </div>
        </template>
    </el-dialog>
</template>
