<template>
  <div class="container py-4" style="max-width: 450px;">
    <div class="mb-3"><router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link></div>
    <div class="card">
      <div class="card-header fw-bold">Đăng nhập hệ thống</div>
      <div class="card-body">
        <div v-if="error" class="alert alert-danger">{{ error }}</div>
        <form @submit.prevent="handleLogin">
          <div class="mb-2"><label class="form-label">Email</label><input v-model="form.email" type="email" class="form-control" /></div>
          <div class="mb-3"><label class="form-label">Mật khẩu</label><input v-model="form.password" type="password" class="form-control" /></div>
          <button type="submit" class="btn btn-primary w-100" :disabled="loading">{{ loading ? 'Đang đăng nhập...' : 'Đăng nhập' }}</button>
        </form>
        <div class="d-flex justify-content-between mt-3 small">
          <router-link to="/register">Chưa có tài khoản? Đăng ký</router-link>
          <router-link to="/forgot-password">Quên mật khẩu?</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { authService } from '@/services/authService'
import { setAuthUser } from '@/services/authStore'

const router = useRouter()
const form = ref({ email: '', password: '' })
const loading = ref(false)
const error = ref('')

const handleLogin = async () => {
  error.value = ''
  loading.value = true
  try {
    const res = await authService.login(form.value)
    const data = res.data.data
    localStorage.setItem('token', data.token)
    setAuthUser(data) // đồng bộ role thật từ API vào store giao diện
    if (data.role === 'ADMIN') router.push('/admin/dashboard')
    else if (data.role === 'PT') router.push('/pt/dashboard')
    else router.push('/client/dashboard')
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Đăng nhập thất bại'
  } finally {
    loading.value = false
  }
}
</script>
