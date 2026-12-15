<template>
  <div class="pt-dashboard">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Tổng quan, {{ userName }}</h2>
        <p class="text-muted mb-0 small">Quản lý học viên và lập kế hoạch huấn luyện</p>
      </div>
      <span class="badge bg-success">Vai trò: Huấn luyện viên</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>

    <!-- Thẻ thống kê (dữ liệu thật) -->
    <div class="row g-4 mb-4">
      <div class="col-md-4">
        <div class="card bg-success text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Học viên đang hoạt động</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.activeStudents }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card bg-primary text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Yêu cầu chờ duyệt</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.pendingRequests }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card bg-info text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Lịch tập đã thiết kế</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.workoutPlans }}</h3>
          </div>
        </div>
      </div>
    </div>

    <!-- Thao tác nhanh -->
    <div class="card border-0 shadow-sm mb-4">
      <div class="card-header bg-transparent py-3">
        <h6 class="mb-0 fw-bold text-dark">🚀 Thao tác nhanh cho PT</h6>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-6 col-lg-3" v-for="q in quickActions" :key="q.path">
            <router-link :to="q.path" class="quick-card text-decoration-none">
              <div class="p-3 rounded-3 text-center mb-2" :class="q.bg">{{ q.icon }}</div>
              <div class="small text-center fw-bold">{{ q.label }}</div>
            </router-link>
          </div>
        </div>
      </div>
    </div>

    <div class="row g-4">
      <!-- Danh sách học viên thật -->
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3 d-flex justify-content-between">
            <h6 class="mb-0 fw-bold text-dark">👨‍🏫 Học viên của tôi</h6>
            <router-link to="/pt/students" class="small">Quản lý →</router-link>
          </div>
          <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
              <thead class="table-light small">
                <tr><th>Học viên</th><th>Mục tiêu</th><th>Trạng thái</th><th>Chỉ số</th></tr>
              </thead>
              <tbody>
                <tr v-if="loading"><td colspan="4" class="text-center text-muted py-3">Đang tải...</td></tr>
                <tr v-else-if="students.length === 0"><td colspan="4" class="text-center text-muted py-3">Chưa có học viên.</td></tr>
                <tr v-for="s in students" :key="s.id">
                  <td>
                    <div class="fw-bold small">{{ s.clientFullName }}</div>
                    <div class="text-muted small">{{ s.clientEmail }}</div>
                  </td>
                  <td class="small">{{ s.goal || '—' }}</td>
                  <td><span class="badge" :class="statusBadge(s.status)">{{ s.status }}</span></td>
                  <td class="small text-muted">{{ s.heightCm ?? '-' }}cm / {{ s.weightKg ?? '-' }}kg</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- Yêu cầu chờ duyệt thật -->
      <div class="col-lg-4">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📨 Yêu cầu chờ duyệt</h6>
          </div>
          <div class="card-body">
            <div v-if="pendingRequestsList.length === 0" class="text-center text-muted py-3">
              <p class="small mb-0">Không có yêu cầu mới.</p>
            </div>
            <div v-for="req in pendingRequestsList" :key="req.id" class="border-bottom pb-2 mb-2">
              <div class="fw-bold small">{{ req.clientEmail }}</div>
              <div class="text-muted small mb-2">{{ req.message }}</div>
              <div class="d-flex gap-1">
                <button class="btn btn-success btn-sm" @click="updateRequest(req.id, 'APPROVED')">Duyệt</button>
                <button class="btn btn-outline-danger btn-sm" @click="updateRequest(req.id, 'REJECTED')">Từ chối</button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { authUser } from '@/services/authStore'
import { ptClientService } from '@/services/ptClientService'
import { courseService } from '@/services/courseService'
import { workoutService } from '@/services/workoutService'

const userName = computed(() => authUser.value?.fullName || authUser.value?.email || 'Huấn luyện viên')
const email = computed(() => authUser.value?.email || '')

const stats = ref({ activeStudents: 0, pendingRequests: 0, workoutPlans: 0 })
const students = ref([])
const pendingRequestsList = ref([])
const loading = ref(false)
const error = ref('')

const quickActions = [
  { label: 'Duyệt yêu cầu', path: '/pt/requests', icon: '📨', bg: 'bg-warning bg-opacity-10 text-warning' },
  { label: 'Quản lý học viên', path: '/pt/students', icon: '👨‍🏫', bg: 'bg-success bg-opacity-10 text-success' },
  { label: 'Lập lịch tập', path: '/pt/workouts', icon: '📅', bg: 'bg-primary bg-opacity-10 text-primary' },
  { label: 'Kho bài tập', path: '/pt/exercises', icon: '🏋️', bg: 'bg-secondary bg-opacity-10 text-secondary' },
]

const statusBadge = (status) => ({
  ACTIVE: 'bg-success', COMPLETED: 'bg-primary', CANCELLED: 'bg-secondary',
}[status] || 'bg-secondary')

const load = async () => {
  if (!email.value) return
  loading.value = true
  error.value = ''
  try {
    const [stRes, reqRes, wpRes] = await Promise.all([
      ptClientService.getByPt(email.value),
      courseService.getByPt(email.value, 'PENDING'),
      workoutService.getByCreator(email.value),
    ])
    students.value = stRes.data.data
    pendingRequestsList.value = reqRes.data.data
    stats.value = {
      activeStudents: students.value.filter((s) => s.status === 'ACTIVE').length,
      pendingRequests: pendingRequestsList.value.length,
      workoutPlans: wpRes.data.data.length,
    }
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Không tải được dữ liệu tổng quan'
  } finally {
    loading.value = false
  }
}

const updateRequest = async (id, status) => {
  try {
    await courseService.updateStatus(id, status)
    await load()
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Không xử lý được yêu cầu'
  }
}

onMounted(load)
</script>

<style scoped>
.quick-card {
  transition: transform 0.15s ease, box-shadow 0.15s ease;
  display: block;
}
.quick-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.08);
  color: inherit;
}
</style>
