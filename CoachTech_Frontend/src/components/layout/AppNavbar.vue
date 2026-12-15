<template>
  <nav class="navbar navbar-expand-lg navbar-dark bg-dark sticky-top shadow-sm">
    <div class="container-fluid px-4">
      <!-- Brand -->
      <router-link to="/" class="navbar-brand fw-bold d-flex align-items-center gap-2">
        <span class="badge bg-primary rounded-pill">CT</span>
        <span>CoachTech</span>
      </router-link>

      <button
        class="navbar-toggler"
        type="button"
        data-bs-toggle="collapse"
        data-bs-target="#coachtechNavbar"
        aria-controls="coachtechNavbar"
        aria-expanded="false"
        aria-label="Toggle navigation"
      >
        <span class="navbar-toggler-icon"></span>
      </button>

      <div class="collapse navbar-collapse" id="coachtechNavbar">
        <!-- Menu chính theo vai trò của tài khoản đang đăng nhập -->
        <ul class="navbar-nav me-auto mb-2 mb-lg-0 small">
          <li v-for="item in menuItems" :key="item.path" class="nav-item">
            <a v-if="item.path.startsWith('#')" :href="item.path" class="nav-link">{{ item.label }}</a>
            <router-link
              v-else
              :to="item.path"
              class="nav-link"
              :class="{ active: $route.path === item.path }"
            >
              {{ item.label }}
            </router-link>
          </li>
        </ul>

        <!-- Phải: thông tin đăng nhập thật -->
        <div class="d-flex align-items-center gap-2">
          <!-- Chưa đăng nhập -->
          <template v-if="!authUser">
            <router-link to="/login" class="btn btn-outline-light btn-sm">Đăng nhập</router-link>
            <router-link to="/register" class="btn btn-primary btn-sm">Đăng ký</router-link>
          </template>

          <!-- Đã đăng nhập -->
          <template v-else>
            <router-link :to="profilePath" class="btn btn-outline-light btn-sm d-flex align-items-center gap-1">
              <span>👤 {{ authUser.fullName || authUser.email }}</span>
              <span class="badge" :class="roleBadgeClass">{{ currentRole }}</span>
            </router-link>
            <button class="btn btn-outline-danger btn-sm" @click="handleLogout" :disabled="loggingOut">
              {{ loggingOut ? '...' : 'Đăng xuất' }}
            </button>
          </template>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { authUser, currentRole, clearAuth } from '@/services/authStore'
import { authService } from '@/services/authService'

const router = useRouter()
const loggingOut = ref(false)

const roleBadgeClass = computed(() => ({
  ADMIN: 'bg-danger',
  PT: 'bg-success',
  CLIENT: 'bg-primary',
}[currentRole.value] || 'bg-secondary'))

const profilePath = computed(() => {
  switch (currentRole.value) {
    case 'CLIENT': return '/client/profile'
    case 'PT': return '/pt/profile'
    case 'ADMIN': return '/admin/users'
    default: return '/'
  }
})

const handleLogout = async () => {
  loggingOut.value = true
  try {
    await authService.logout() // UC-06
  } catch {
    // Token có thể đã hết hạn - vẫn xóa phiên phía client
  } finally {
    clearAuth()
    loggingOut.value = false
    router.push('/login')
  }
}

const menuItems = computed(() => {
  const base = [{ label: 'Trang chủ', path: '/' }]

  switch (currentRole.value) {
    case 'CLIENT':
      return [
        ...base,
        { label: 'Kho bài tập', path: '/client/exercises' },
        { label: 'Lịch tập', path: '/client/workouts' },
        { label: 'Dinh dưỡng', path: '/client/nutrition' },
        { label: 'Tìm PT', path: '/client/find-pt' },
        { label: 'Hồ sơ', path: '/client/profile' },
      ]
    case 'PT':
      return [
        ...base,
        { label: 'Kho bài tập', path: '/pt/exercises' },
        { label: 'Lịch tập', path: '/pt/workouts' },
        { label: 'Dinh dưỡng', path: '/pt/nutrition' },
        { label: 'Yêu cầu học viên', path: '/pt/requests' },
        { label: 'Quản lý học viên', path: '/pt/students' },
        { label: 'Hồ sơ', path: '/pt/profile' },
      ]
    case 'ADMIN':
      return [
        ...base,
        { label: 'Kho bài tập', path: '/admin/exercises' },
        { label: 'Quản lý người dùng', path: '/admin/users' },
        { label: 'Thống kê', path: '/admin/analytics' },
      ]
    default: // GUEST
      return [
        ...base,
        { label: 'Tính năng', path: '#features' },
        { label: 'Cách hoạt động', path: '#how-it-works' },
      ]
  }
})
</script>
