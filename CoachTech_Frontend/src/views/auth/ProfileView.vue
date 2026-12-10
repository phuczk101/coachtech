<template>
  <div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
      <button type="button" class="btn btn-danger btn-sm" @click="handleLogout">UC-06: Đăng xuất</button>
    </div>

    <div v-if="!user" class="text-center py-5">Đang tải hồ sơ...</div>

    <div v-else class="row g-4">
      <div class="col-md-7">
        <div class="card">
          <div class="card-header fw-bold">UC-05: Quản lý hồ sơ cá nhân & Chỉ số cơ thể</div>
          <div class="card-body">
            <div v-if="profileError" class="alert alert-danger">{{ profileError }}</div>
            <div v-if="profileSuccess" class="alert alert-success">{{ profileSuccess }}</div>
            <form @submit.prevent="saveProfile" class="row g-2">
              <div class="col-md-6"><label class="form-label">Họ và tên</label><input v-model="profile.fullName" type="text" class="form-control form-control-sm" /></div>
              <div class="col-md-6"><label class="form-label">Số điện thoại</label><input v-model="profile.phone" type="text" class="form-control form-control-sm" /></div>
              <div class="col-md-12"><label class="form-label">URL Ảnh đại diện</label><input v-model="profile.avatarUrl" type="text" class="form-control form-control-sm" /></div>
              <div class="col-md-4"><label class="form-label">Giới tính</label><select v-model="profile.gender" class="form-select form-select-sm"><option value="">-- Chọn --</option><option>MALE</option><option>FEMALE</option><option>OTHER</option></select></div>
              <div class="col-md-4"><label class="form-label">Ngày sinh</label><input v-model="profile.dateOfBirth" type="date" class="form-control form-control-sm" /></div>
              <div class="col-md-2"><label class="form-label">Cao (cm)</label><input v-model="profile.heightCm" type="number" class="form-control form-control-sm" /></div>
              <div class="col-md-2"><label class="form-label">Nặng (kg)</label><input v-model="profile.weightKg" type="number" class="form-control form-control-sm" /></div>
              <div class="col-md-12"><label class="form-label">Mục tiêu tập luyện</label><input v-model="profile.goal" type="text" class="form-control form-control-sm" placeholder="VD: Giảm mỡ, Tăng cơ..." /></div>
              <div class="col-md-12"><label class="form-label">Tiền sử chấn thương / Dị ứng thực phẩm</label><textarea v-model="profile.injuryHistory" class="form-control form-control-sm" rows="2"></textarea></div>
              <div class="col-12 mt-3"><button type="submit" class="btn btn-primary btn-sm" :disabled="profileLoading">{{ profileLoading ? 'Đang lưu...' : 'Lưu thông tin hồ sơ' }}</button></div>
            </form>
          </div>
        </div>
      </div>

      <div class="col-md-5">
        <div class="card">
          <div class="card-header fw-bold">UC-04: Đổi mật khẩu</div>
          <div class="card-body">
            <div v-if="pwdError" class="alert alert-danger">{{ pwdError }}</div>
            <div v-if="pwdSuccess" class="alert alert-success">{{ pwdSuccess }}</div>
            <form @submit.prevent="changePassword">
              <div class="mb-2"><label class="form-label">Mật khẩu hiện tại</label><input v-model="pwdForm.currentPassword" type="password" class="form-control form-control-sm" /></div>
              <div class="mb-2"><label class="form-label">Mật khẩu mới</label><input v-model="pwdForm.newPassword" type="password" class="form-control form-control-sm" /></div>
              <div class="mb-3"><label class="form-label">Nhập lại mật khẩu mới</label><input v-model="pwdForm.confirmPassword" type="password" class="form-control form-control-sm" /></div>
              <button type="submit" class="btn btn-warning btn-sm" :disabled="pwdLoading">{{ pwdLoading ? 'Đang cập nhật...' : 'Cập nhật mật khẩu' }}</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { userService } from '@/services/userService'
import { authService as authSvc } from '@/services/authService'

const router = useRouter()
const user = ref(null)
const profile = ref({ fullName: '', phone: '', avatarUrl: '', gender: '', dateOfBirth: '', heightCm: '', weightKg: '', goal: '', injuryHistory: '', email: '' })
const pwdForm = ref({ currentPassword: '', newPassword: '', confirmPassword: '' })
const profileLoading = ref(false)
const pwdLoading = ref(false)
const profileError = ref('')
const profileSuccess = ref('')
const pwdError = ref('')
const pwdSuccess = ref('')

const getEmail = () => {
  const u = localStorage.getItem('user')
  return u ? JSON.parse(u).email : null
}

const loadProfile = async () => {
  const em = getEmail()
  if (!em) return
  try {
    const res = await userService.getProfile(em)
    user.value = res.data.data
    profile.value = { ...res.data.data, email: em }
  } catch (e) {
    profileError.value = 'Không tải được hồ sơ'
  }
}

const saveProfile = async () => {
  profileError.value = ''
  profileSuccess.value = ''
  profileLoading.value = true
  try {
    const res = await userService.updateProfile(getEmail(), profile.value)
    profileSuccess.value = 'Cập nhật hồ sơ thành công'
    user.value = res.data.data
  } catch (e) {
    profileError.value = e.response?.data?.message || e.message || 'Lưu hồ sơ thất bại'
  } finally {
    profileLoading.value = false
  }
}

const changePassword = async () => {
  pwdError.value = ''
  pwdSuccess.value = ''
  if (pwdForm.value.newPassword !== pwdForm.value.confirmPassword) {
    pwdError.value = 'Mật khẩu xác nhận không khớp'
    return
  }
  pwdLoading.value = true
  try {
    await userService.changePassword(getEmail(), pwdForm.value)
    pwdSuccess.value = 'Đổi mật khẩu thành công'
    pwdForm.value = { currentPassword: '', newPassword: '', confirmPassword: '' }
  } catch (e) {
    pwdError.value = e.response?.data?.message || e.message || 'Đổi mật khẩu thất bại'
  } finally {
    pwdLoading.value = false
  }
}

const handleLogout = async () => {
  try { await authSvc.logout() } catch {}
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  router.push('/login')
}

onMounted(loadProfile)
</script>
