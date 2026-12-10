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
        <!-- Menu chính (hiển thị khi đã chọn role khác GUEST) -->
        <ul class="navbar-nav me-auto mb-2 mb-lg-0 small" v-if="currentRole !== 'GUEST'">
          <li class="nav-item" v-for="item in menuItems" :key="item.path">
            <router-link
              :to="item.path"
              class="nav-link"
              :class="{ active: $route.path === item.path }"
            >
              {{ item.label }}
            </router-link>
          </li>
        </ul>

        <!-- Phải: RoleSwitcher + nút hành động -->
        <div class="d-flex align-items-center gap-2">
          <!-- Role Switcher -->
          <RoleSwitcher />

          <!-- Nút hành động nhanh (login/register/profile) -->
          <div v-if="currentRole === 'GUEST'" class="d-none d-md-flex gap-2">
            <router-link to="/login" class="btn btn-outline-light btn-sm">Đăng nhập</router-link>
            <router-link to="/register" class="btn btn-primary btn-sm">Đăng ký</router-link>
          </div>
          <div v-else class="d-flex align-items-center gap-2">
            <router-link
              :to="profilePath"
              class="btn btn-outline-light btn-sm"
            >
              <small>👤 {{ currentRole }}</small>
            </router-link>
            <button
              class="btn btn-outline-danger btn-sm"
              @click="selectRole('GUEST')"
              title="Quay lại chế độ khách"
            >
              <small>Thoát</small>
            </button>
          </div>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { inject, computed } from 'vue'
import { useRoute } from 'vue-router'
import RoleSwitcher from '@/components/common/RoleSwitcher.vue'

const route = useRoute()
const currentRole = inject('currentRole')
const selectRole = inject('selectRole')

const profilePath = computed(() => {
  switch (currentRole.value) {
    case 'CLIENT': return '/client/profile'
    case 'PT': return '/pt/profile'
    case 'ADMIN': return '/admin/users'
    default: return '/profile'
  }
})

const menuItems = computed(() => {
  const base = [
    { label: 'Trang chủ', path: '/' },
  ]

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
    default:
      return [
        ...base,
        { label: 'Tính năng', path: '#features' },
        { label: 'Cách hoạt động', path: '#how-it-works' },
      ]
  }
})
</script>
