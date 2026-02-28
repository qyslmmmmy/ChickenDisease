<template>
  <div>

    <div class="card" style="margin-bottom: 10px;">
      <el-input style="width: 300px; margin-right: 10px" v-model="data.name" placeholder="请输入关键字查询" :prefix-icon="Search"></el-input>
      <el-button type="primary" style="margin-left: 0px" @click="load">搜索</el-button>
      <el-button type="info" style="margin: 0 10px" @click="reset">清空</el-button>
    </div>

    <div class="card" style="margin-bottom: 10px">
      <div style="margin-bottom: 10px">
        <el-button type="primary" @click="handleAdd">新增</el-button>
      </div>
      <el-table stripe :data="data.tableData">
        <el-table-column label="序号" prop="id" width="60%"></el-table-column>
        <el-table-column label="肉鸡疾病" prop="name" width="160%"></el-table-column>
        <el-table-column label="表现症状" prop="decsr"></el-table-column>
        <el-table-column label="预防措施" prop="prevent"></el-table-column>
        <el-table-column label="操作" align="center" width="160">
          <template v-slot="scope">
            <el-button type="primary" plain @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" plain @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="card">
      <el-pagination background layout="prev, pager, next" :page-size="8" v-model:current-page="data.pageNum" v-model:page-size="data.pageSize"
                     @current-change="handelCurrentChange" :total="data.total"/>
    </div>

    <el-dialog title="肉鸡疾病信息" width="40%" v-model="data.formVisible" :close-on-click-modal="false" destroy-on-close>
      <el-form :model="data.form" label-width="100px" style="padding-right: 50px">
        <el-form-item label="肉鸡疾病" prop="name">
          <el-input v-model="data.form.name" autocomplete="off" />
        </el-form-item>
        <el-form-item label="表现症状" prop="decsr">
          <el-input v-model="data.form.decsr" autocomplete="off" />
        </el-form-item>
        <el-form-item label="预防措施" prop="prevent">
          <el-input v-model="data.form.prevent" autocomplete="off" />
        </el-form-item>
      </el-form>
      <template #footer>
      <span class="dialog-footer">
        <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>
      </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import request from "@/utils/request";
import {reactive} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import { Search } from '@element-plus/icons-vue'

request.get('/').then(res => {
  console.log(res)
})

const data = reactive({
  name:'',
  decsr:'',
  prevent:'',
  //id:'',
  pageNum: 3,
  formVisible: false,
  form: {},
  tableData: [],
  total: 0,
  pageSize: 10
})
const load = () =>{
  request.get('/course/selectPage',{
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name,
      decsr: data.decsr,
      prevent: data.prevent,
      //id:data.id
    }
  }).then(res => {
    data.tableData = res.data?.list || []
    data.total = res.data?.total || 0
  })

}


//调用方法获取后台数据
load()
const handelCurrentChange = (pageNum) => {
  //当翻页的时候重新加载数据
  load()
}

const reset = () =>{
  data.name = ''
  data.decsr=''
  data.prevent=''
  //data.id=''
  load()
}

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}
// const handleDelete = (id) => {
//   ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗?', '删除确认', { type: 'warning' }).then(res => {
//     console.log('删除')
//   }).catch(err => {
//     console.error(err)
//   })
// }

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗?', '删除确认', {type: 'warning'}).then(res => {
    request.delete('course/delete/' + id).then(res => {
      if (res.code === '200') {
        //重新获取数据
        load()
        ElMessage.success("操作成功")
        data.formVisible = false
      } else {
        ElMessage.error(res.msq)
      }
    })
  }).catch(res => {
    ElMessage({
      type: 'info',
      message: 'Delete canceled',
    })
  })

}

//保存数据到后台
const save =()=>{
  request.request({
    url:data.form.id ? '/course/update' : '/course/add',
    method: data.form.id ? 'PUT' : 'POST',
    data:data.form
  }).then(res =>{
    if(res.code === '200'){
      //重新获取数据
      load()
      ElMessage.success("操作成功")
      data.formVisible = false
    }else{
      ElMessage.error(res.msq)
    }
  })
}
</script>