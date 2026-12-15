<template>
  <div class="container py-4" style="max-width: 500px;">
    <div class="mb-3"><router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link></div>
    <div class="card">
      <div class="card-header fw-bold">Đăng ký tài khoản</div>
      <div class="card-body">
        <div class="alert alert-info py-2 small">Hệ thống mặc định gán vai trò <b>CLIENT</b> (không có tùy chọn tạo PT/Admin).</div>
        <div v-if="error" class="alert alert-danger">{{ error }}</div>
        <form @submit.prevent="handleRegister">
          <div class="mb-2"><label class="form-label">Họ và tên *</label><input v-model="form.fullName" type="text" class="form-control" /></div>
          <div class="mb-2"><label class="form-label">Email đăng nhập *</label><input v-model="form.email" type="email" class="form-control" /></div>
          <div class="mb-2"><label class="form-label">Số điện thoại</label><input v-model="form.phone" type="text" class="form-control" /></div>
          <div class="mb-2"><label class="form-label">Mật khẩu *</label><input v-model="form.password" type="password" class="form-control" /></div>
          <div class="mb-3"><label class="form-label">Xác nhận mật khẩu *</label><input v-model="form.confirmPassword" type="password" class="form-control" /></div>
          <button type="submit" class="btn btn-primary w-100" :disabled="loading">{{ loading ? 'Đang đăng ký...' : 'Đăng ký tài khoản Client' }}</button>
        </form>
        <div class="mt-3 small text-center">Đã có tài khoản? <router-link to="/login">Đăng nhập</router-link></div>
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
const form = ref({ fullName: '', email: '', phone: '', password: '', confirmPassword: '' })
const loading = ref(false)
const error = ref('')

const handleRegister = async () => {
  error.value = ''
  if (form.value.password !== form.value.confirmPassword) {
    error.value = 'Mật khẩu xác nhận không khớp'
    return
  }
  loading.value = true
  try {
    const res = await authService.register({
      fullName: form.value.fullName,
      email: form.value.email,
      phone: form.value.phone,
      password: form.value.password,
    })
    const data = res.data.data
    localStorage.setItem('token', data.token)
    setAuthUser(data)
    router.push('/client/dashboard')
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Đăng ký thất bại'
  } finally {
    loading.value = false
  }
}
</script>
