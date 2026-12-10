<template>
  <div class="container py-4" style="max-width: 450px;">
    <div class="mb-3"><router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link></div>
    <div class="card">
      <div class="card-header fw-bold">UC-03: Quên mật khẩu</div>
      <div class="card-body">
        <div v-if="step === 1">
          <div v-if="error" class="alert alert-danger">{{ error }}</div>
          <div v-if="success" class="alert alert-success">{{ success }}</div>
          <form @submit.prevent="sendOtp">
            <div class="mb-2"><label class="form-label">Email đăng ký</label></div>
            <div class="input-group mb-3">
              <input v-model="form.email" type="email" class="form-control" placeholder="Nhập email..." />
              <button type="submit" class="btn btn-outline-primary" :disabled="loading">Gửi mã OTP</button>
            </div>
          </form>
        </div>
        <div v-else-if="step === 2">
          <div v-if="error" class="alert alert-danger">{{ error }}</div>
          <form @submit.prevent="resetPassword">
            <div class="mb-2"><label class="form-label">Email</label><input v-model="form.email" type="email" class="form-control" readonly /></div>
            <div class="mb-2"><label class="form-label">Mã xác thực OTP</label><input v-model="form.token" type="text" class="form-control" /></div>
            <div class="mb-2"><label class="form-label">Mật khẩu mới</label><input v-model="form.newPassword" type="password" class="form-control" /></div>
            <div class="mb-3"><label class="form-label">Nhập lại mật khẩu mới</label><input v-model="form.confirmPassword" type="password" class="form-control" /></div>
            <button type="submit" class="btn btn-primary w-100" :disabled="loading">{{ loading ? 'Đang đặt lại...' : 'Đặt lại mật khẩu' }}</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { authService } from '@/services/authService'

const router = useRouter()
const step = ref(1)
const form = ref({ email: '', token: '', newPassword: '', confirmPassword: '' })
const loading = ref(false)
const error = ref('')
const success = ref('')

const sendOtp = async () => {
  error.value = ''
  loading.value = true
  try {
    await authService.forgotPassword({ email: form.value.email })
    success.value = 'Đã gửi mã xác thực. Vui lòng kiểm tra console server để lấy mã demo.'
    step.value = 2
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Gửi mã thất bại'
  } finally {
    loading.value = false
  }
}

const resetPassword = async () => {
  error.value = ''
  if (form.value.newPassword !== form.value.confirmPassword) {
    error.value = 'Mật khẩu xác nhận không khớp'
    return
  }
  loading.value = true
  try {
    await authService.resetPassword({
      email: form.value.email,
      token: form.value.token,
      newPassword: form.value.newPassword,
    })
    success.value = 'Đặt lại mật khẩu thành công. Vui lòng đăng nhập.'
    setTimeout(() => router.push('/login'), 1500)
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Đặt lại thất bại'
  } finally {
    loading.value = false
  }
}
</script>
