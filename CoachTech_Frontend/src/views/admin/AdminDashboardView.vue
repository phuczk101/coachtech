<template>
  <div class="admin-dashboard">
    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Bảng điều khiển hệ thống</h2>
        <p class="text-muted mb-0 small">Quản trị CoachTech — toàn bộ người dùng &amp; nội dung</p>
      </div>
      <span class="badge bg-danger">Vai trò: Quản trị viên</span>
    </div>

    <!-- Thẻ thống kê -->
    <div class="row g-4 mb-4">
      <div class="col-md-6 col-lg-3">
        <div class="card bg-danger text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Tổng người dùng</p>
                <h3 class="mb-0 fw-bold">{{ stats.totalUsers }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-people opacity-50"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-success text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Huấn luyện viên (PT)</p>
                <h3 class="mb-0 fw-bold">{{ stats.totalPT }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-person-badge opacity-50"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-info text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Học viên (Client)</p>
                <h3 class="mb-0 fw-bold">{{ stats.totalClient }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-person opacity-50"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-primary text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Bài tập trong kho</p>
                <h3 class="mb-0 fw-bold">{{ stats.totalExercises }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-list-task opacity-50"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Lối tắt nhanh -->
    <div class="row g-4 mb-4">
      <div class="col-12">
        <div class="card border-0 shadow-sm">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">⚙️ Quản trị hệ thống</h6>
          </div>
          <div class="card-body">
            <div class="row g-3">
              <div class="col-md-4 col-lg-3">
                <a href="/admin/exercises" class="quick-card text-decoration-none">
                  <div class="bg-danger bg-opacity-10 text-danger p-3 rounded-3 text-center mb-3">
                    📦
                  </div>
                  <div class="small text-center fw-bold">Quản lý bài tập</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-3">
                <a href="/admin/users" class="quick-card text-decoration-none">
                  <div class="bg-primary bg-opacity-10 text-primary p-3 rounded-3 text-center mb-3">
                    👥
                  </div>
                  <div class="small text-center fw-bold">Quản lý người dùng</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-3">
                <a href="/admin/analytics" class="quick-card text-decoration-none">
                  <div class="bg-secondary bg-opacity-10 text-secondary p-3 rounded-3 text-center mb-3">
                    📊
                  </div>
                  <div class="small text-center fw-bold">Thống kê truy cập</div>
                </a>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Hoạt động hệ thống gần đây + Thống kê truy cập -->
    <div class="row g-4">
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📜 Hoạt động hệ thống gần đây</h6>
          </div>
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-hover mb-0 align-middle">
                <thead class="table-light small">
                  <tr>
                    <th>Thời gian</th>
                    <th>Người dùng</th>
                    <th>Hành động / Endpoint</th>
                    <th class="text-end">Trạng thái</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="log in activityLogs" :key="log.id">
                    <td class="small text-muted">{{ log.time }}</td>
                    <td class="small">{{ log.user }}</td>
                    <td class="small"><code>{{ log.endpoint }}</code></td>
                    <td class="text-end small">
                      <span class="badge bg-success">{{ log.status }}</span>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <div class="col-lg-4">
        <div class="card border-0 shadow-sm h-100">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📊 Lượt truy cập theo thời gian</h6>
          </div>
          <div class="card-body">
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-primary me-2">Hôm nay</span>
              <span class="fw-bold text-dark">{{ stats.todayVisits }}</span>
              <span class="text-muted ms-auto small">lượt truy cập</span>
            </div>
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-success me-2">Tuần này</span>
              <span class="fw-bold text-dark">{{ stats.weekVisits }}</span>
              <span class="text-muted ms-auto small">lượt truy cập</span>
            </div>
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-info me-2">Tháng này</span>
              <span class="fw-bold text-dark">{{ stats.monthVisits }}</span>
              <span class="text-muted ms-auto small">lượt truy cập</span>
            </div>
            <div class="d-flex align-items-center">
              <span class="badge bg-warning text-dark me-2">Năm nay</span>
              <span class="fw-bold text-dark">{{ stats.yearVisits }}</span>
              <span class="text-muted ms-auto small">lượt truy cập</span>
            </div>
            <div class="mt-4">
              <a href="/admin/analytics" class="btn btn-outline-primary btn-sm w-100">Xem chi tiết thống kê</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
/* Dashboard Admin — dữ liệu mẫu để demo giao diện, chưa kết nối backend. */
const stats = {
  totalUsers: 124,
  totalPT: 8,
  totalClient: 115,
  totalExercises: 42,
  todayVisits: 132,
  weekVisits: 845,
  monthVisits: 3120,
  yearVisits: 28450,
}

const activityLogs = [
  { id: 1, time: '10:15', user: 'admin@coachtech.vn', endpoint: '/api/admin/users', status: '200 OK' },
  { id: 2, time: '10:12', user: 'pt@coachtech.vn', endpoint: '/api/pt/students', status: '200 OK' },
  { id: 3, time: '10:08', user: 'client@coachtech.vn', endpoint: '/api/workouts', status: '200 OK' },
  { id: 4, time: '10:05', user: 'guest', endpoint: '/api/exercises', status: '200 OK' },
  { id: 5, time: '09:58', user: 'admin@coachtech.vn', endpoint: '/api/admin/analytics', status: '200 OK' },
]
</script>

<style scoped>
.quick-card {
  transition: transform 0.15s ease, box-shadow 0.15s ease;
  display: block;
}
.quick-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 0.5rem 1rem rgba(0,0,0,0.08);
  color: inherit;
  text-decoration: none;
}
</style>
