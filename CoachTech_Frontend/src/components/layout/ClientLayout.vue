<template>
  <div class="client-layout min-vh-100 d-flex flex-column bg-light">
    <AppNavbar />

    <div class="d-flex flex-grow-1 overflow-hidden">
      <!-- Sidebar -->
      <aside
        class="sidebar bg-white border-end shadow-sm d-none d-lg-flex flex-column"
        style="width: 240px;"
      >
        <div class="p-3 border-bottom">
          <router-link to="/" class="text-decoration-none d-flex align-items-center gap-2">
            <span class="badge bg-primary rounded-pill">CT</span>
            <span class="fw-bold small">CoachTech</span>
          </router-link>
        </div>

        <nav class="nav flex-column p-3 small">
          <a
            v-for="item in sidebarItems"
            :key="item.path"
            :href="item.path"
            class="nav-link"
            :class="{ active: isActive(item.path) }"
          >
            {{ item.icon }} {{ item.label }}
          </a>
        </nav>
      </aside>

      <!-- Nội dung chính -->
      <main class="flex-grow-1 overflow-auto p-4">
        <router-view />
      </main>
    </div>

    <AppFooter />
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import AppNavbar from '@/components/layout/AppNavbar.vue'
import AppFooter from '@/components/layout/AppFooter.vue'
import { currentRole } from '@/services/authStore'

const route = useRoute()

const sidebarItems = computed(() => {
  switch (currentRole.value) {
    case 'CLIENT':
      return [
        { label: 'Tổng quan', path: '/client/dashboard', icon: '🏠' },
        { label: 'Kho bài tập', path: '/client/exercises', icon: '🏋️' },
        { label: 'Lịch tập', path: '/client/workouts', icon: '📅' },
        { label: 'Dinh dưỡng', path: '/client/nutrition', icon: '🥗' },
        { label: 'Tìm PT', path: '/client/find-pt', icon: '🤝' },
        { label: 'Hồ sơ', path: '/client/profile', icon: '👤' },
      ]
    case 'PT':
      return [
        { label: 'Tổng quan', path: '/pt/dashboard', icon: '🏠' },
        { label: 'Kho bài tập', path: '/pt/exercises', icon: '🏋️' },
        { label: 'Lịch tập', path: '/pt/workouts', icon: '📅' },
        { label: 'Dinh dưỡng', path: '/pt/nutrition', icon: '🥗' },
        { label: 'Yêu cầu học viên', path: '/pt/requests', icon: '📨' },
        { label: 'Quản lý học viên', path: '/pt/students', icon: '👨‍🏫' },
        { label: 'Hồ sơ', path: '/pt/profile', icon: '👤' },
      ]
    default:
      return []
  }
})

const isActive = (path) => route.path === path
</script>

<style scoped>
.client-layout {
  min-height: 100vh;
}

.sidebar .nav-link {
  border-radius: 0.5rem;
  margin-bottom: 0.25rem;
  color: #495057;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}
.sidebar .nav-link.active {
  background-color: #0d6efd;
  color: #fff;
}
.sidebar .nav-link:hover {
  background-color: #f8f9fa;
  color: #0d6efd;
}
</style>
