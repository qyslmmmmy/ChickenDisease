<template>
  <div>
    <div class="login-container">
      <div class="login-box" style="width: 350px">
        <div style="font-weight: bold;font-size: 24px;text-align: center;margin-bottom: 30px">登 录</div>
        <el-form :model="data" ref="formRef" :rules="rules">
          <el-form-item prop="username">
            <el-input prefix-icon="User" v-model="data.username" placeholder="请输入账号"/>
          </el-form-item>
          <el-form-item prop="password">
            <el-input show-password prefix-icon="Lock" v-model="data.password" placeholder="请输入密码"/>
          </el-form-item>
          <el-form-item prop="role">
            <el-select style="width:100%" v-model="data.role">
              <el-option value="ADMIN" label="管理员"></el-option>
              <el-option value="USER" label="普通用户"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" style="width:100%" @click="login">
              登 录
            </el-button>
          </el-form-item>
        </el-form>
        <div style="margin-top:30px; text-align:right">
          还没有账号？<a href="/register">注册</a>
        </div>
      </div>

    </div>

  </div>
</template>
<script setup>

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router";


const data = reactive({
  abc: {role:'ADMIN'}
})
const rules = reactive({
  username: [
    {required: true, message: '请输入账号', trigger: 'blur'},
  ],
  password: [
    {required: true, message: '请输入密码', trigger: 'blur'},
  ],
})
const formRef = ref(null)
const login = () => {
  formRef.value.validate((valid) => {
    if(valid){
      request.post("/login",data).then(res => {//参数是用data.form还是data
        if(res.code === '200'){
          localStorage.setItem('users',JSON.stringify(res.data))//users问题
          ElMessage.success('登陆成功')
          console.log(res.data)
          router.push('/home')
        }else{
          ElMessage.error(res.msg)
        }
      })
    }
  })
}

</script>
<style scoped>
.login-container {
  min-height: 100vh;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  background-image: url("../assets/imgs/bgimage.jpg");
  background-size: cover;
}

.login-box {
  background-color: #fff;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  padding: 30px;
  border-radius: 5px;
  background-color: rgba(255, 255, 255, 0.7);
}

</style>