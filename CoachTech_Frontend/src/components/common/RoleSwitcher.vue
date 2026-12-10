<template>
  <div class="d-flex align-items-center gap-2">
    <span class="text-secondary d-none d-md-inline small">Demo role:</span>
    <div class="btn-group btn-group-sm" role="group" aria-label="Chọn vai trò demo">
      <button
        v-for="role in roles"
        :key="role"
        type="button"
        class="btn"
        :class="[
          currentRole === role ? 'btn-light fw-bold text-dark' : 'btn-outline-light',
          roleBadgeClass(role)
        ]"
        @click="selectRole(role)"
      >
        {{ role }}
      </button>
    </div>
  </div>
</template>

<script setup>
import { inject } from 'vue'

const roles = ['GUEST', 'CLIENT', 'PT', 'ADMIN']
const currentRole = inject('currentRole')
const selectRole = inject('selectRole')

const roleBadgeClass = (role) => {
  switch (role) {
    case 'ADMIN': return 'text-danger'
    case 'PT': return 'text-success'
    case 'CLIENT': return 'text-primary'
    default: return 'text-secondary'
  }
}
</script>
