<template>
  <div class="pt-dashboard">
    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Tổng quan, {{ userName }}</h2>
        <p class="text-muted mb-0 small">Quản lý học viên và lập kế hoạch huấn luyện</p>
      </div>
      <span class="badge bg-success">Vai trò: Huấn luyện viên</span>
    </div>

    <!-- Thẻ thống kê -->
    <div class="row g-4 mb-4">
      <div class="col-md-6 col-lg-3">
        <div class="card bg-success text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Học viên đang theo dõi</p>
                <h3 class="mb-0 fw-bold">{{ stats.activeStudents }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-people opacity-50"></i>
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
                <p class="mb-1 small opacity-75">Yêu cầu chờ duyệt</p>
                <h3 class="mb-0 fw-bold">{{ stats.pendingRequests }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-inbox opacity-50"></i>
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
                <p class="mb-1 small opacity-75">Lịch tập đã thiết kế</p>
                <h3 class="mb-0 fw-bold">{{ stats.workoutPlans }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-calendar-check opacity-50"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="col-md-6 col-lg-3">
        <div class="card bg-warning text-dark shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Feedback đã gửi</p>
                <h3 class="mb-0 fw-bold">{{ stats.feedbackSent }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-chat-right-text opacity-75"></i>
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
            <h6 class="mb-0 fw-bold text-dark">🚀 Thao tác nhanh cho PT</h6>
          </div>
          <div class="card-body">
            <div class="row g-3">
              <div class="col-md-4 col-lg-2">
                <a href="/pt/requests" class="quick-card text-decoration-none">
                  <div class="bg-warning bg-opacity-10 text-warning p-3 rounded-3 text-center mb-3">
                    📨
                  </div>
                  <div class="small text-center fw-bold">Duyệt yêu cầu</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/pt/students" class="quick-card text-decoration-none">
                  <div class="bg-success bg-opacity-10 text-success p-3 rounded-3 text-center mb-3">
                    👨‍🏫
                  </div>
                  <div class="small text-center fw-bold">Quản lý học viên</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/pt/workouts" class="quick-card text-decoration-none">
                  <div class="bg-primary bg-opacity-10 text-primary p-3 rounded-3 text-center mb-3">
                    📅
                  </div>
                  <div class="small text-center fw-bold">Lập lịch tập</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/pt/nutrition" class="quick-card text-decoration-none">
                  <div class="bg-info bg-opacity-10 text-info p-3 rounded-3 text-center mb-3">
                    🥗
                  </div>
                  <div class="small text-center fw-bold">Lập thực đơn</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/pt/exercises" class="quick-card text-decoration-none">
                  <div class="bg-secondary bg-opacity-10 text-secondary p-3 rounded-3 text-center mb-3">
                    🏋️
                  </div>
                  <div class="small text-center fw-bold">Kho bài tập</div>
                </a>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Học viên gần đây + yêu cầu chờ duyệt -->
    <div class="row g-4">
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">👨‍🏫 Danh sách học viên gần đây</h6>
          </div>
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-hover mb-0 align-middle">
                <thead class="table-light small">
                  <tr>
                    <th>Học viên</th>
                    <th>Mục tiêu</th>
                    <th>Trạng thái</th>
                    <th class="text-end">Tiến độ</th>
                    <th class="text-end">Hành động</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="student in recentStudents" :key="student.id">
                    <td>
                      <div class="d-flex align-items-center">
                        <span class="badge bg-light text-dark rounded-circle me-2">
                          {{ student.avatar }}
                        </span>
                        {{ student.name }}
                      </div>
                    </td>
                    <td class="small text-muted">{{ student.goal }}</td>
                    <td>
                      <span class="badge" :class="student.statusBadge">
                        {{ student.status }}
                      </span>
                    </td>
                    <td class="text-end small text-muted">{{ student.progress }}%</td>
                    <td class="text-end">
                      <router-link :to="`/pt/students`" class="btn btn-outline-primary btn-sm">Xem chi tiết</router-link>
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
            <h6 class="mb-0 fw-bold text-dark">📨 Yêu cầu chờ duyệt</h6>
          </div>
          <div class="card-body">
            <div v-if="pendingRequestsList.length === 0" class="text-center text-muted py-3">
              <p class="small mb-0">Không có yêu cầu mới.</p>
            </div>
            <div v-else>
              <div
                v-for="req in pendingRequestsList"
                :key="req.id"
                class="border-bottom pb-2 mb-2 last:mb-0 last:border-0"
              >
                <div class="d-flex justify-content-between align-start">
                  <div>
                    <div class="fw-bold small">{{ req.clientName }}</div>
                    <div class="text-muted small">{{ req.message }}</div>
                  </div>
                  <div class="d-flex gap-1">
                    <button class="btn btn-success btn-sm" @click="handleApprove(req.id)">Duyệt</button>
                    <button class="btn btn-outline-danger btn-sm" @click="handleReject(req.id)">Từ chối</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
/* Dashboard PT — dữ liệu mẫu để demo giao diện, chưa kết nối backend. */
const userName = 'HLV Trần Minh Tuấn'

const stats = {
  activeStudents: 3,
  pendingRequests: 2,
  workoutPlans: 5,
  feedbackSent: 12,
}

const recentStudents = [
  { id: 1, name: 'Nguyễn Văn An', avatar: 'NA', goal: 'Giảm mỡ bụng', status: 'Đang tập', statusBadge: 'bg-success', progress: 75 },
  { id: 2, name: 'Trần Thị Lan', avatar: 'TL', goal: 'Tăng cơ', status: 'Đang tập', statusBadge: 'bg-success', progress: 50 },
  { id: 3, name: 'Lê Hoàng Nam', avatar: 'LN', goal: 'Giảm cân', status: 'Chờ bắt đầu', statusBadge: 'bg-secondary', progress: 0 },
]

const pendingRequestsList = [
  { id: 1, clientName: 'Phạm Bình Minh', message: 'Mình muốn đăng ký gói tập 1-1 giảm 6kg trong 2 tháng.' },
  { id: 2, clientName: 'Hoàng Ngọc Anh', message: 'Yêu cầu lập kế hoạch tập và ăn cho người mới bắt đầu.' },
]

const handleApprove = (id) => {
  alert(`Đã duyệt yêu cầu #${id}`)
}
const handleReject = (id) => {
  alert(`Đã từ chối yêu cầu #${id}`)
}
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
.last\:mb-0 {
  margin-bottom: 0;
}
.last\:border-0 {
  border-bottom: none;
}
</style>
