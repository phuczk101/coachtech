<template>
  <div class="client-dashboard">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Tổng quan, {{ userName }}</h2>
        <p class="text-muted mb-0 small">Chào mừng bạn quay lại CoachTech</p>
      </div>
      <span class="badge bg-primary">Vai trò: Học viên</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>

    <!-- Thẻ thống kê (dữ liệu thật) -->
    <div class="row g-4 mb-4">
      <div class="col-md-6 col-lg-3">
        <div class="card bg-primary text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Lịch tập của bạn</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.workoutPlans }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-success text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Kế hoạch dinh dưỡng</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.nutritionPlans }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-info text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">PT đang hỗ trợ</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.ptCount }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-warning text-dark shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Feedback từ PT</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.feedbackCount }}</h3>
          </div>
        </div>
      </div>
    </div>

    <!-- Thao tác nhanh -->
    <div class="card border-0 shadow-sm mb-4">
      <div class="card-header bg-transparent py-3">
        <h6 class="mb-0 fw-bold text-dark">🚀 Thao tác nhanh</h6>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-6 col-lg-2" v-for="q in quickActions" :key="q.path">
            <router-link :to="q.path" class="quick-card text-decoration-none">
              <div class="p-3 rounded-3 text-center mb-2" :class="q.bg">{{ q.icon }}</div>
              <div class="small text-center fw-bold">{{ q.label }}</div>
            </router-link>
          </div>
        </div>
      </div>
    </div>

    <div class="row g-4">
      <!-- Hoạt động gần đây (thật từ lịch tập) -->
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📈 Hoạt động tập luyện gần đây</h6>
          </div>
          <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
              <thead class="table-light small">
                <tr><th>Lịch tập</th><th>Buổi</th><th>Bài tập</th><th>Xong</th><th class="text-end">Feedback PT</th></tr>
              </thead>
              <tbody>
                <tr v-if="loading"><td colspan="5" class="text-center text-muted py-3">Đang tải...</td></tr>
                <tr v-else-if="recentItems.length === 0"><td colspan="5" class="text-center text-muted py-3">Chưa có hoạt động nào.</td></tr>
                <tr v-for="(it, idx) in recentItems" :key="idx">
                  <td class="small">{{ it.planTitle }}</td>
                  <td class="small">{{ it.dayLabel }}</td>
                  <td class="small">{{ it.exercise }}</td>
                  <td><span class="badge" :class="it.completed ? 'bg-success' : 'bg-secondary'">{{ it.completed ? 'Đã xong' : 'Chưa' }}</span></td>
                  <td class="text-end small text-muted">{{ it.feedback || '—' }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- Hồ sơ chỉ số (thật) -->
      <div class="col-lg-4">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">🎯 Mục tiêu của bạn</h6>
          </div>
          <div class="card-body">
            <p class="mb-2"><b>Mục tiêu:</b> {{ profile?.goal || 'Chưa cập nhật' }}</p>
            <p class="mb-2"><b>Chiều cao:</b> {{ profile?.heightCm ?? '—' }} cm</p>
            <p class="mb-2"><b>Cân nặng:</b> {{ profile?.weightKg ?? '—' }} kg</p>
            <p class="mb-3 small text-muted"><b>Tiền sử chấn thương:</b> {{ profile?.injuryHistory || 'Chưa có' }}</p>
            <router-link to="/client/profile" class="btn btn-outline-primary btn-sm w-100">Cập nhật hồ sơ</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { authUser } from '@/services/authStore'
import { workoutService } from '@/services/workoutService'
import { nutritionService } from '@/services/nutritionService'
import { ptClientService } from '@/services/ptClientService'
import { userService } from '@/services/userService'

const userName = computed(() => authUser.value?.fullName || authUser.value?.email || 'Học viên')
const email = computed(() => authUser.value?.email || '')

const stats = ref({ workoutPlans: 0, nutritionPlans: 0, ptCount: 0, feedbackCount: 0 })
const recentItems = ref([])
const profile = ref(null)
const loading = ref(false)
const error = ref('')

const quickActions = [
  { label: 'Kho bài tập', path: '/client/exercises', icon: '🏋️', bg: 'bg-primary bg-opacity-10 text-primary' },
  { label: 'Lịch tập', path: '/client/workouts', icon: '📅', bg: 'bg-success bg-opacity-10 text-success' },
  { label: 'Dinh dưỡng', path: '/client/nutrition', icon: '🥗', bg: 'bg-info bg-opacity-10 text-info' },
  { label: 'Tìm PT', path: '/client/find-pt', icon: '🤝', bg: 'bg-warning bg-opacity-10 text-warning' },
  { label: 'Hồ sơ', path: '/client/profile', icon: '👤', bg: 'bg-secondary bg-opacity-10 text-secondary' },
]

const load = async () => {
  if (!email.value) return
  loading.value = true
  error.value = ''
  try {
    const [wpRes, npRes, pcRes, pfRes] = await Promise.all([
      workoutService.getByOwner(email.value),
      nutritionService.getByOwner(email.value),
      ptClientService.getByClient(email.value),
      userService.getProfile(),
    ])
    const plans = wpRes.data.data
    const items = plans.flatMap((p) =>
      (p.items || []).map((i) => ({
        planTitle: p.title,
        dayLabel: i.dayLabel,
        exercise: i.customExerciseName,
        completed: i.isCompleted,
        feedback: i.ptFeedback,
      }))
    )

    stats.value = {
      workoutPlans: plans.length,
      nutritionPlans: npRes.data.data.length,
      ptCount: pcRes.data.data.filter((p) => p.status === 'ACTIVE').length,
      feedbackCount: items.filter((i) => i.feedback).length,
    }
    recentItems.value = items.slice(-5).reverse()
    profile.value = pfRes.data.data
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Không tải được dữ liệu tổng quan'
  } finally {
    loading.value = false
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
