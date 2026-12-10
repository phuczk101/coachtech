<template>
  <div class="admin-layout min-vh-100 d-flex flex-column bg-light">
    <AppNavbar />

    <div class="d-flex flex-grow-1 overflow-hidden">
      <!-- Sidebar -->
      <aside
        class="sidebar bg-white border-end shadow-sm d-none d-lg-flex flex-column"
        style="width: 240px;"
      >
        <div class="p-3 border-bottom">
          <router-link to="/" class="text-decoration-none d-flex align-items-center gap-2">
            <span class="badge bg-danger rounded-pill">CT</span>
            <span class="fw-bold small">CoachTech · Admin</span>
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
import { inject, computed } from 'vue'
import { useRoute } from 'vue-router'
import AppNavbar from '@/components/layout/AppNavbar.vue'
import AppFooter from '@/components/layout/AppFooter.vue'

const route = useRoute()

const sidebarItems = computed(() => [
  { label: 'Tổng quan', path: '/admin/dashboard', icon: '🏠' },
  { label: 'Kho bài tập', path: '/admin/exercises', icon: '📦' },
  { label: 'Quản lý người dùng', path: '/admin/users', icon: '👥' },
  { label: 'Thống kê truy cập', path: '/admin/analytics', icon: '📊' },
])

const isActive = (path) => route.path === path
</script>

<style scoped>
.admin-layout {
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
  background-color: #dc3545;
  color: #fff;
}
.sidebar .nav-link:hover {
  background-color: #f8f9fa;
  color: #dc3545;
}
</style>
