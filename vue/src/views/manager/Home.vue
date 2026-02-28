<template>
  <div>

    <div class="card" style="line-height: 30px">
      <div>欢迎您，{{ user.name }} 祝您今天过得开心！</div>
    </div>
    <div>
      <!--<input type="file" @change="previewImage" accept="image"/>-->
      <button @click="uploadImage">下载exe文件</button>
      <button @click="uploadImage">下载文件</button>
      <!--<img :src="imagePreview" alt="预览图" style="max-width: 200px">-->
      <p>使用方法：两个文件下载好后，解压output文件，点击进入，点击exe文件，模型选择载入chicken.pt,即可放入图片诊断</p>
    </div>

  </div>
</template>

<script setup>
  import request from "@/utils/request";
  const user = JSON.parse(localStorage.getItem('student-user') || '{}')
</script>
<script>
export default {
  data() {
    return {
      imageFile: null,
      imagePreview: ''
    }
  },
  method: {
    previewImage(event) {
      this.imageFile = event.target.files[0];
      const reader = new FileReader();
      reader.onload = () => {
        this.imagePreview = reader.result;
      }
      if(this.imageFile){
        reader.readAsDataURL(this.imageFile);
      }
    },
    uploadImage(){
      console.log("上传图片：", this.imageFile);
    }
  }

}


</script>