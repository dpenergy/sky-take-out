<script setup lang="ts">
import {ref,onMounted} from 'vue'
import type { Classify, ClassifySearchInfo } from '@/types/classify'
import {type TableColumnCtx , type FormInstance, ElMessage,ElMessageBox} from 'element-plus'
import { addClassifyApi, deleteClassifyApi, editClassifyApi, queryClassifyListApi } from '@/api/classify'
import type { Result } from '@/types/common'


// --------------- 搜索栏 --------------- 
const searchInfo = ref<ClassifySearchInfo>({name:'',type:undefined,currentPage:1,pageSize:10})
const search = async () => {
    if(searchInfo.value.type == undefined) { 
        // 如果直接将undefined传递给后端的话它会变成字符串undefined
        // 前端保留这个undefined才能正常的显示placeholder
        // 但是将请求发送到后端的时候需要确保当前这个type是number类型
        searchInfo.value.type = 0
    }

    const res = await queryClassifyListApi(searchInfo.value)
    if(res) {
        if(res.code) {
            total.value = res.data.total
            classifyList.value = res.data.classifyList // any类型的变量既可以赋值给任意类型的变量，也接受任意类型的变量
        } else {
            ElMessage.error(res.msg)
        }
    } else {
        ElMessage.error('分类列表查询异常！请联系管理员！')
    }

    if(searchInfo.value.type == 0) { 
        searchInfo.value.type = undefined
    }
}
const clear = () => {
    searchInfo.value.name = ''
    searchInfo.value.type = 0
    search()
}
const addOperation = ref(false) 
const add = () => {
    formRef.value?.clearValidate()
    addOperation.value = true
    theClassify.value = {id:-1,name:'',status:1,type:1,createTime:'',updateTime:''}
    showDialog.value = true
}


// --------------- 表格 --------------- 
const classifyList = ref([])
const edit = (classify:Classify) => {
    // 情况对话框残留校验信息
    formRef.value?.clearValidate()
    addOperation.value = false

    theClassify.value = JSON.parse(JSON.stringify(classify))
    showDialog.value = true
}
const change = async (classify:Classify) => {
    classify.status = classify.status ? 0 : 1
    const res = await editClassifyApi(classify)
    handleResult(res,'分类状态修改按钮异常，请联系管理员')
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
const theClassify = ref({id:1,name:'测试',status:1,type:1,createTime:'2007-05-04 11:33:67',updateTime:'2007-05-05 12:33:67'})

const rules = ref({
  name: [
    { required: true, message: '分类名称为必填项', trigger: 'blur' },
    { pattern: /^.{1,10}$/, message: '长度必须在1-15之间', trigger: 'blur' },
  ],
})
const cancel = () => {
    showDialog.value = false
}
const confirm = async () => {
    let res;
    if(addOperation.value) { // 新增操作
        res = await addClassifyApi(theClassify.value)
        handleResult(res,'新增分类操作异常，请联系管理员！')
    } else { // 修改操作
        res = await editClassifyApi(theClassify.value)
        handleResult(res,'修改分类信息操作异常，请联系管理员！')
    }

    search()
    showDialog.value = false
}
const deleteClassify = async (id:number) => {
    ElMessageBox.confirm(
    '您确删除'+theClassify.value.name+'吗?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'primary',
    }
  )
    .then(async () => {
        const res = await deleteClassifyApi(id)
        handleResult(res,'删除员工操作异常，请联系管理员！')
        search()
    })
    
    showDialog.value = false
}



// --------------- 工具 ---------------
const formatTime = (_row: Classify, _column: TableColumnCtx<Classify>, cellValue: string): string => {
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
    <!-- theClassify: {{ theClassify }}<br> -->
    <!-- 搜索栏 -->
    <el-form :inline="true">
        <el-form-item label="分类名称">
            <el-input style="width: 180px" v-model="searchInfo.name" placeholder="请输分类名称"/>
        </el-form-item>
        <el-form-item label="分类类型">
            <el-select style="width: 140px" v-model="searchInfo.type" placeholder="选择分类类型" :clearable="true" :value-on-clear="undefined">
                <el-option label="菜品分类" :value="1" />
                <el-option label="套餐分类" :value="2" />
                <el-option label="活动分类" :value="3" />
            </el-select>
        </el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="danger" @click="clear">清空</el-button>
        <el-button type="primary" @click="add">+新增分类</el-button>
    </el-form>

    <!-- 表格 -->
    <el-table :data="classifyList" stripe style="width: 100%">
        <el-table-column prop="name" label="分类名称" width="180" align="center"/>
        <el-table-column label="分类类型" width="180" align="center">
            <template #default="scope">
                <span v-if="scope.row.type == 1">菜品分类</span>
                <span v-else-if="scope.row.type == 2">套餐分类</span>
                <span v-else-if="scope.row.type == 3">活动分类</span>
                <span v-else>未知分类</span>
            </template>
        </el-table-column>
        <el-table-column label="状态" width="180" align="center">
            <template #default="scope">
                <span :class="scope.row.status ? 'green':'red'">{{ scope.row.status ? '✔启用' : '×禁用' }}</span>
            </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" :formatter="formatTime" align="center"/>
        <el-table-column prop="updateTime" label="更新时间" width="180" :formatter="formatTime" align="center"/>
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
    <el-dialog v-model="showDialog" title="分类" width="500">
        <el-form ref="formRef" :model="theClassify" :rules="rules">
            
            <el-form-item prop="name" label="分类名称:">
                <!-- disabled属性可以设置为禁用 -->
                <el-input v-model="theClassify.name" placeholder="请输分类名称" autocomplete="off"/>
            </el-form-item>
            <el-form-item label="状态:">
                <el-select v-model="theClassify.status" placeholder="选择状态">
                    <el-option label="启用" :value="1" />
                    <el-option label="禁用" :value="0" />
                </el-select>
            </el-form-item>
            <el-form-item label="分类类型:">
                <el-select v-model="theClassify.type" placeholder="选择分类类型">
                    <el-option label="菜品分类" :value="1" />
                    <el-option label="套餐分类" :value="2" />
                    <el-option label="活动分类" :value="3" />
                </el-select>
            </el-form-item>
            <el-form-item v-if="theClassify.id != -1" label="该分类id值:">
                <!-- disabled属性可以设置为禁用 -->
                <span>{{ theClassify.id }}</span>
            </el-form-item>
            <el-form-item v-if="theClassify.id != -1" label="创建日期:">
                <span>{{ stringTimeFromat(theClassify.createTime) }}</span>
            </el-form-item>
            <el-form-item v-if="theClassify.id != -1" label="更新时间:">
                <span>{{ stringTimeFromat(theClassify.updateTime) }}</span>
            </el-form-item>
        </el-form>
        <template #footer>
            <div class="dialog-footer">
                <el-button @click="cancel" >取消</el-button>
                <el-button type="primary" @click="confirm">{{ addOperation ? '确认添加' : '确认修改' }}</el-button>
                <el-button type="danger" v-if="theClassify.id != -1" @click="deleteClassify(theClassify.id)">删除该分类</el-button>
            </div>
        </template>
    </el-dialog>
</template>
<style scoped>
/* 表现、状态栏的字体颜色 */
.green {
    color: #67c23a;
}

.orange {
    color: #e6a23c;
}

.red {
    color: #f56c6c;
}

.gray {
    color: #909399;
}
</style>