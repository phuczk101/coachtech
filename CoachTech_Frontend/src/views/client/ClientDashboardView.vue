<template>
  <div class="client-dashboard">
    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-4">
      <div>
        <h2 class="h4 mb-1 fw-bold text-dark">Tổng quan, {{ userName }}</h2>
        <p class="text-muted mb-0 small">Chào mừng bạn quay lại CoachTech</p>
      </div>
      <span class="badge bg-primary">Vai trò: Học viên</span>
    </div>

    <!-- Thẻ thống kê -->
    <div class="row g-4 mb-4">
      <div class="col-md-6 col-lg-3">
        <div class="card bg-primary text-white shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between">
              <div>
                <p class="mb-1 small opacity-75">Lịch tập đang hiệu lực</p>
                <h3 class="mb-0 fw-bold">{{ stats.activeWorkouts }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-calendar-week opactiy-50"></i>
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
                <p class="mb-1 small opacity-75">Thực đơn dinh dưỡng</p>
                <h3 class="mb-0 fw-bold">{{ stats.nutritionPlans }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-cup-straw opacity-50"></i>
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
                <p class="mb-1 small opacity-75">PT đang hỗ trợ</p>
                <h3 class="mb-0 fw-bold">{{ stats.ptCount }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-person-badge opacity-50"></i>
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
                <p class="mb-1 small opacity-75">Feedback mới nhất</p>
                <h3 class="mb-0 fw-bold">{{ stats.feedbackCount }}</h3>
              </div>
              <div class="align-self-end">
                <i class="bi bi-chat-text opacity-75"></i>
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
            <h6 class="mb-0 fw-bold text-dark">🚀 Thao tác nhanh</h6>
          </div>
          <div class="card-body">
            <div class="row g-3">
              <div class="col-md-4 col-lg-2">
                <a href="/client/exercises" class="quick-card text-decoration-none">
                  <div class="bg-primary bg-opacity-10 text-primary p-3 rounded-3 text-center mb-3">
                    🏋️
                  </div>
                  <div class="small text-center fw-bold">Kho bài tập</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/client/workouts" class="quick-card text-decoration-none">
                  <div class="bg-success bg-opacity-10 text-success p-3 rounded-3 text-center mb-3">
                    📅
                  </div>
                  <div class="small text-center fw-bold">Lịch tập</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/client/nutrition" class="quick-card text-decoration-none">
                  <div class="bg-info bg-opacity-10 text-info p-3 rounded-3 text-center mb-3">
                    🥗
                  </div>
                  <div class="small text-center fw-bold">Dinh dưỡng</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/client/find-pt" class="quick-card text-decoration-none">
                  <div class="bg-warning bg-opacity-10 text-warning p-3 rounded-3 text-center mb-3">
                    🤝
                  </div>
                  <div class="small text-center fw-bold">Tìm PT</div>
                </a>
              </div>
              <div class="col-md-4 col-lg-2">
                <a href="/client/profile" class="quick-card text-decoration-none">
                  <div class="bg-secondary bg-opacity-10 text-secondary p-3 rounded-3 text-center mb-3">
                    👤
                  </div>
                  <div class="small text-center fw-bold">Hồ sơ</div>
                </a>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Tiến độ gần nhất (skeleton preview) -->
    <div class="row g-4">
      <div class="col-lg-8">
        <div class="card border-0 shadow-sm">
          <div class="card-header bg-transparent py-3">
            <h6 class="mb-0 fw-bold text-dark">📈 Tiến độ tập luyện gần đây</h6>
          </div>
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-hover mb-0 align-middle">
                <thead class="table-light small">
                  <tr>
                    <th>Ngày</th>
                    <th>Buổi tập</th>
                    <th>Bài tập chính</th>
                    <th class="text-end">Tiến độ</th>
                    <th class="text-end">Feedback PT</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="item in recentWorkouts" :key="item.id">
                    <td>{{ item.date }}</td>
                    <td>{{ item.session }}</td>
                    <td>{{ item.exercise }}</td>
                    <td class="text-end small text-muted">{{ item.progress }}%</td>
                    <td class="text-end small">
                      <span
                        class="badge"
                        :class="item.feedback === 'positive' ? 'bg-success' : 'bg-secondary'"
                      >
                        {{ item.feedbackLabel }}
                      </span>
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
            <h6 class="mb-0 fw-bold text-dark">🎯 Mục tiêu của bạn</h6>
          </div>
          <div class="card-body">
            <div class="mb-3">
              <div class="d-flex justify-content-between mb-1 small">
                <span>Giảm mỡ bụng</span>
                <span class="text-muted">60%</span>
              </div>
              <div class="progress bg-light" style="height: 10px;">
                <div
                  class="progress-bar bg-success"
                  role="progressbar"
                  :style="{ width: '60%' }"
                ></div>
              </div>
            </div>
            <div class="mb-3">
              <div class="d-flex justify-content-between mb-1 small">
                <span>Tăng cơ nét</span>
                <span class="text-muted">35%</span>
              </div>
              <div class="progress bg-light" style="height: 10px;">
                <div
                  class="progress-bar bg-info"
                  role="progressbar"
                  :style="{ width: '35%' }"
                ></div>
              </div>
            </div>
            <div class="text-center mt-3">
              <a href="/client/profile" class="btn btn-outline-primary btn-sm w-100">
                Cập nhật mục tiêu
              </a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
/* Dashboard Client — dữ liệu mẫu để demo giao diện, chưa kết nối backend. */
const userName = 'Nguyễn Văn An'

const stats = {
  activeWorkouts: 2,
  nutritionPlans: 1,
  ptCount: 1,
  feedbackCount: 3,
}

const recentWorkouts = [
  { id: 1, date: '26/11/2026', session: 'Thứ 2 - Thân trên', exercise: 'Barbell Bench Press', progress: 100, feedback: 'positive', feedbackLabel: 'Tuyệt vời' },
  { id: 2, date: '25/11/2026', session: 'Thứ 4 - Thân dưới', exercise: 'Barbell Back Squat', progress: 80, feedback: null, feedbackLabel: 'Chờ duyệt' },
  { id: 3, date: '23/11/2026', session: 'Thứ 6 - Cardio', exercise: 'Chạy bộ HIIT', progress: 100, feedback: 'positive', feedbackLabel: 'Tuyệt vời' },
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
.progress {
  border-radius: 0.25rem;
  overflow: hidden;
}
</style>
