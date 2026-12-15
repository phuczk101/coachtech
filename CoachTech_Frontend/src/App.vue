<template>
  <div id="coachtech-app" class="min-vh-100 d-flex flex-column bg-light">
    <!-- THÔNG BÁO 403 (không đủ quyền) TỪ AXIOS -->
    <div v-if="forbiddenMessage" class="container-fluid px-4 pt-3">
      <div class="alert alert-danger alert-dismissible py-2 small mb-0" role="alert">
        🚫 {{ forbiddenMessage }}
        <button type="button" class="btn-close btn-sm" @click="forbiddenMessage = ''" aria-label="Close"></button>
      </div>
    </div>

    <!-- LAYOUT ĐỘNG THEO ROUTE -->
    <component :is="currentLayout">
      <router-view v-slot="{ Component }">
        <component :is="Component" />
      </router-view>
    </component>
  </div>
</template>

<script setup>
import { computed, onMounted, onUnmounted, ref } from 'vue'
import { useRoute } from 'vue-router'

// Components layout
import GuestLayout from '@/components/layout/GuestLayout.vue'
import ClientLayout from '@/components/layout/ClientLayout.vue'
import PTLayout from '@/components/layout/PTLayout.vue'
import AdminLayout from '@/components/layout/AdminLayout.vue'

const route = useRoute()
const forbiddenMessage = ref('')

// Ánh xạ layout theo meta.layout của route
const layoutMap = { GuestLayout, ClientLayout, PTLayout, AdminLayout }

const currentLayout = computed(() => {
  const layoutName = route.meta?.layout || 'GuestLayout'
  return layoutMap[layoutName] || GuestLayout
})

// axiosClient phát sự kiện 'api-forbidden' khi gặp lỗi 403
const onForbidden = (event) => {
  forbiddenMessage.value = event.detail || 'Bạn không có quyền thực hiện chức năng này.'
  setTimeout(() => (forbiddenMessage.value = ''), 5000)
}

onMounted(() => window.addEventListener('api-forbidden', onForbidden))
onUnmounted(() => window.removeEventListener('api-forbidden', onForbidden))
</script>

<style scoped>
#coachtech-app {
  min-height: 100vh;
}
</style>
