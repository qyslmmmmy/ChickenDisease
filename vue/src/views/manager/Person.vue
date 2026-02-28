<template>
  <div>
    <div class="card" style="width: 50%;padding: 40px">
      <el-form :model="data.form" ref="formRef" label-width="100px" style="padding-right: 50px">

        <el-form-item label="用户账号" prop="username">
          <el-input v-model="data.form.username" autocomplete="off" disabled />
        </el-form-item>
        <el-form-item label="用户密码" prop="password">
          <el-input show-password v-model="data.form.password" autocomplete="off" />
        </el-form-item>
        <el-form-item label="用户名称">
          <el-input v-model="data.form.name" autocomplete="off" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="data.form.phone" autocomplete="off" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="data.form.email" autocomplete="off" />
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="data.form.sex">
            <el-radio label="男"></el-radio>
            <el-radio label="女"></el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="生日">
          <el-date-picker style="width: 100%" format="YYYY--MM--DD" v-model="data.form.birth"></el-date-picker>
        </el-form-item>
        <el-form-item label="头像">
          <el-upload class="avatar-uploader" action="http://localhost:9090/files/upload" show-file-list="false" :on-success="handleImgUploadSuccess">
            <img v-if="data.form.avatar" :src="data.form.avatar" class="avatar">
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item >
          <el-button type="primary" @click="update">保 存</el-button>
        </el-form-item>

      </el-form>

    </div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import {ElMessage} from "element-plus";
import request from "@/utils/request";
import router from "@/router";
import {Plus} from "@element-plus/icons-vue";

const data = reactive({
  form: JSON.parse(localStorage.getItem('student-user') || "{}")//错误
})
const handleImgUploadSuccess = (res) =>{
  data.form.avatar = res.data
}

const update = () =>{
  request.put('/user/update',data.form).then(res =>{
    if(res.code === '200'){
      ElMessage.success("操作成功")
      router.push('/login')
    }else{
      ElMessage.error(res.msq)
    }
  })
}

</script>

<style>
.avatar-uploader .el-upload{
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.avatar-uploader .el-upload:hover{
  border-color: #409EFF;
}
.avatar-uploader-icon{
  font-size: 28px;
  color: #8c939d;
  width: 140px;
  height: 140px;
  line-height: 140px;
  text-align: center;
}
.avatar {
  width: 140px;
  height: 140px;
  display: block;
}

</style>