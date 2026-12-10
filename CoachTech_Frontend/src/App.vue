<template>
  <div id="coachtech-app" class="min-vh-100 d-flex flex-column bg-light">
    <!-- THANH TRẠNG THÁI VAI TRÒ (dùng cho demo, sẽ được Spring Security kiểm soát sau) -->
    <div class="bg-dark text-white py-2 small d-flex justify-content-between align-items-center px-4">
      <span class="text-warning">
        ⚡ Chế độ demo giao diện — Chưa có phân quyền thực tế (Spring Security sẽ xử lý sau)
      </span>
      <div class="text-end">
        <span class="badge" :class="roleBadgeClass">Role: {{ currentRole }}</span>
      </div>
    </div>

    <!-- LAYOUT ĐỘNG THEO ROUTE -->
    <component :is="currentLayout">
      <template #default>
        <router-view v-slot="{ Component }">
          <component :is="Component" />
        </router-view>
      </template>
    </component>
  </div>
</template>

<script setup>
import { ref, watch, computed, provide } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { defaultPathByRole } from '@/router'

// Components layout
import GuestLayout from '@/components/layout/GuestLayout.vue'
import ClientLayout from '@/components/layout/ClientLayout.vue'
import PTLayout from '@/components/layout/PTLayout.vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const router = useRouter()
const route = useRoute()

// Trạng thái vai trò demo (lưu vào localStorage để giữ nguyên khi refresh)
const savedRole = localStorage.getItem('coachtech_demo_role') || 'GUEST'
const currentRole = ref(savedRole)

// Provide cho các component con inject (RoleSwitcher, AppNavbar, ...)
provide('currentRole', currentRole)

const selectRole = (role) => {
  currentRole.value = role
  localStorage.setItem('coachtech_demo_role', role)
  // Tự động điều hướng về trang mặc định của role đó
  const target = defaultPathByRole[role] || '/'
  if (route.path !== target) {
    router.push(target)
  }
}
provide('selectRole', selectRole)

// Ánh xạ layout theo meta.layout của route
const layoutMap = {
  GuestLayout,
  ClientLayout,
  PTLayout,
  AdminLayout,
}

const currentLayout = computed(() => {
  const layoutName = route.meta?.layout || 'GuestLayout'
  return layoutMap[layoutName] || GuestLayout
})

const roleBadgeClass = computed(() => {
  switch (currentRole.value) {
    case 'ADMIN': return 'bg-danger text-white'
    case 'PT': return 'bg-success text-white'
    case 'CLIENT': return 'bg-primary text-white'
    default: return 'bg-secondary text-white'
  }
})

// Khi chuyển route, nếu route yêu cầu role khác role hiện tại (ví dụ GUEST vào /client/*),
// hiển thị thông báo nhẹ (tuỳ chọn: có thể redirect về login)
// Ở đây chỉ cho phép đi qua để demo giao diện, không chặn cứng.
watch(() => route.path, () => {
  // Không redirect tự động khi chỉ đổi trang, chỉ redirect khi đổi role qua selectRole
})
</script>

<style scoped>
#coachtech-app {
  min-height: 100vh;
}
</style>
