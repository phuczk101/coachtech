<template>
  <div class="guest-layout min-vh-100 d-flex flex-column bg-light">
    <AppNavbar />
    <main class="flex-grow-1">
      <router-view />
    </main>
    <AppFooter />
  </div>
</template>

<script setup>
import AppNavbar from '@/components/layout/AppNavbar.vue'
import AppFooter from '@/components/layout/AppFooter.vue'
</script>

<style scoped>
.guest-layout {
  min-height: 100vh;
}
</style>
