import {createRouter, createWebHistory} from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'Manager',
      component: () => import('@/views/Manager.vue'),
      redirect: '/home',
      children: [
        { path: 'home', name: 'Home', component: () => import('@/views/manager/Home.vue')},
        { path: 'course', name: 'Course', component: () => import('@/views/manager/Course.vue')},
        { path: 'user', name: 'User', component: () => import('@/views/manager/User.vue')},
        { path: 'person', name: 'Person', component: () => import('@/views/manager/Person.vue')},
      ]
    },
    {path: '/login',name: 'Login',component: () => import('@/views/Login.vue'),},
    {path: '/register',name: 'Register',component: () => import('@/views/Register.vue'),},
    //{path: '/user',name: 'User',component: () => import('@/views/manager/User.vue'),},


  ]
})

export default router
