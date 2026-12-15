<template>
  <div class="admin-dashboard">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Bảng điều khiển hệ thống</h2>
        <p class="text-muted mb-0 small">Quản trị CoachTech — toàn bộ người dùng &amp; nội dung</p>
      </div>
      <span class="badge bg-danger">Vai trò: Quản trị viên</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>

    <!-- Thẻ thống kê (dữ liệu thật) -->
    <div class="row g-4 mb-4">
      <div class="col-md-6 col-lg-3">
        <div class="card bg-danger text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Tổng người dùng</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.totalUsers }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-success text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Huấn luyện viên (PT)</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.totalPT }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-info text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Học viên (Client)</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.totalClient }}</h3>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-primary text-white shadow-sm">
          <div class="card-body">
            <p class="mb-1 small opacity-75">Bài tập trong kho</p>
            <h3 class="mb-0 fw-bold">{{ loading ? '...' : stats.totalExercises }}</h3>
          </div>
        </div>
      </div>
    </div>

    <!-- Quản trị nhanh -->
    <div class="card border-0 shadow-sm mb-4">
      <div class="card-header bg-transparent py-3">
        <h6 class="mb-0 fw-bold text-dark">⚙️ Quản trị hệ thống</h6>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-4 col-lg-3" v-for="q in quickActions" :key="q.path">
            <router-link :to="q.path" class="quick-card text-decoration-none">
              <div class="p-3 rounded-3 text-center mb-2" :class="q.bg">{{ q.icon }}</div>
              <div class="small text-center fw-bold">{{ q.label }}</div>
            </router-link>
          </div>
        </div>
      </div>
    </div>

    <div class="row g-4">
      <!-- Người dùng gần đây (thật) -->
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3 d-flex justify-content-between">
            <h6 class="mb-0 fw-bold text-dark">👥 Người dùng trong hệ thống</h6>
            <router-link to="/admin/users" class="small">Quản lý →</router-link>
          </div>
          <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
              <thead class="table-light small">
                <tr><th>Email</th><th>Họ tên</th><th>Vai trò</th><th class="text-end">Trạng thái</th></tr>
              </thead>
              <tbody>
                <tr v-if="loading"><td colspan="4" class="text-center text-muted py-3">Đang tải...</td></tr>
                <tr v-for="u in recentUsers" :key="u.email">
                  <td class="small">{{ u.email }}</td>
                  <td class="small">{{ u.fullName }}</td>
                  <td><span class="badge" :class="roleBadge(u.role)">{{ u.role }}</span></td>
                  <td class="text-end"><span class="badge" :class="u.status === 'ACTIVE' ? 'bg-success' : 'bg-secondary'">{{ u.status }}</span></td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- Lượt truy cập thật -->
      <div class="col-lg-4">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📊 Lượt truy cập theo thời gian</h6>
          </div>
          <div class="card-body">
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-primary me-2">Hôm nay</span>
              <span class="fw-bold text-dark">{{ visits.today }}</span>
              <span class="text-muted ms-auto small">lượt</span>
            </div>
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-success me-2">Tuần này</span>
              <span class="fw-bold text-dark">{{ visits.week }}</span>
              <span class="text-muted ms-auto small">lượt</span>
            </div>
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-info me-2">Tháng này</span>
              <span class="fw-bold text-dark">{{ visits.month }}</span>
              <span class="text-muted ms-auto small">lượt</span>
            </div>
            <div class="d-flex align-items-center">
              <span class="badge bg-warning text-dark me-2">Năm nay</span>
              <span class="fw-bold text-dark">{{ visits.year }}</span>
              <span class="text-muted ms-auto small">lượt</span>
            </div>
            <div class="mt-4">
              <router-link to="/admin/analytics" class="btn btn-outline-primary btn-sm w-100">Xem chi tiết thống kê</router-link>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { adminService } from '@/services/adminService'

const stats = ref({ totalUsers: 0, totalPT: 0, totalClient: 0, totalExercises: 0 })
const visits = ref({ today: 0, week: 0, month: 0, year: 0 })
const recentUsers = ref([])
const loading = ref(false)
const error = ref('')

const quickActions = [
  { label: 'Quản lý bài tập', path: '/admin/exercises', icon: '📦', bg: 'bg-danger bg-opacity-10 text-danger' },
  { label: 'Quản lý người dùng', path: '/admin/users', icon: '👥', bg: 'bg-primary bg-opacity-10 text-primary' },
  { label: 'Thống kê truy cập', path: '/admin/analytics', icon: '📊', bg: 'bg-secondary bg-opacity-10 text-secondary' },
]

const roleBadge = (role) => ({ ADMIN: 'bg-danger', PT: 'bg-success', CLIENT: 'bg-primary' }[role] || 'bg-secondary')

const load = async () => {
  loading.value = true
  error.value = ''
  try {
    // Lấy dữ liệu thật từ các API Admin đã có
    const [usersRes, exRes, sumRes] = await Promise.all([
      adminService.getUsers(),
      adminService.getExercises(),
      adminService.getStatisticsSummary(),
    ])
    const users = usersRes.data.data
    stats.value = {
      totalUsers: users.length,
      totalPT: users.filter((u) => u.role === 'PT').length,
      totalClient: users.filter((u) => u.role === 'CLIENT').length,
      totalExercises: exRes.data.data.length,
    }
    recentUsers.value = users.slice(0, 8)
    visits.value = sumRes.data.data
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
