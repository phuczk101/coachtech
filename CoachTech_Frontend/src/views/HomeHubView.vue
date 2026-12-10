<template>
  <div class="container py-4">
    <!-- HEADER -->
    <div class="row mb-4">
      <div class="col-12">
        <div class="card border-0 shadow-sm bg-white">
          <div class="card-body py-4 px-4">
            <div class="d-flex align-items-center mb-3">
              <span class="badge bg-primary bg-opacity-10 text-primary fs-6 fw-bold rounded-pill px-3 py-2 me-3">
                CoachTech
              </span>
              <div>
                <h1 class="h4 mb-1 fw-bold text-dark">Hệ thống Huấn luyện Gym / Fitness</h1>
                <p class="text-muted mb-0 small">Web hỗ trợ Huấn luyện viên (PT) hướng dẫn client tập gym &amp; dinh dưỡng dễ dàng hơn</p>
              </div>
            </div>

            <div class="d-grid gap-2 d-md-flex justify-content-md-start">
              <router-link to="/login" class="btn btn-primary px-4 py-2">🔐 Đăng nhập / Thử giao diện</router-link>
              <router-link to="/register" class="btn btn-outline-primary px-4 py-2">📝 Đăng ký tài khoản mới</router-link>
              <a href="#" class="btn btn-outline-secondary px-4 py-2 disabled">📖 Xem UserCase (sắp có)</a>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- THÔNG BÁO MẪU (KHI CHƯA CÓ BACKEND) -->
    <div class="row mb-4">
      <div class="col-12">
        <div class="alert alert-warning border-0 bg-yellow-50 border-yellow-100 shadow-sm">
          <div class="d-flex align-items-center">
            <span class="badge bg-warning text-dark me-3">Lưu ý demo</span>
            <div>
              <p class="mb-1 small text-dark">
                Giao diện này đang chạy dưới dạng <strong>UI Skeleton (không có Backend/Database)</strong>. Các nút bấm sẽ điều hướng đến khung form/bảng rỗng tương ứng.
              </p>
              <p class="mb-0 small text-muted">
                Phân quyền chi tiết sẽ được hoàn thiện sau bằng <strong>Spring Security</strong> trên Backend.
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- NHÓM CHỨC NĂNG -->
    <div class="row g-4">
      <!-- NHÓM 1: Xác thực & Chung -->
      <div class="col-lg-3 col-md-6">
        <div class="card h-100 border-0 shadow-sm h-100">
          <div class="card-header bg-dark text-white py-3">
            <h6 class="mb-0 fw-bold">1. Xác thực &amp; Chung</h6>
            <span class="badge bg-secondary mt-1 small">UC-01 → UC-06</span>
          </div>
          <div class="card-body p-3">
            <div class="list-group list-group-flush small">
              <router-link to="/register" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">📝</span> UC-01: Đăng ký tài khoản (mặc định Client)
              </router-link>
              <router-link to="/login" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">🔐</span> UC-02: Đăng nhập (kiểm tra LOCKED)
              </router-link>
              <router-link to="/forgot-password" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">🔑</span> UC-03: Quên mật khẩu
              </router-link>
              <router-link to="/profile" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">👤</span> UC-04, 05, 06: Hồ sơ, Đổi mật khẩu, Đăng xuất
              </router-link>
            </div>
          </div>
        </div>
      </div>

      <!-- NHÓM 2: Client -->
      <div class="col-lg-3 col-md-6">
        <div class="card h-100 border-0 shadow-sm h-100 border-primary">
          <div class="card-header bg-primary text-white py-3">
            <h6 class="mb-0 fw-bold">2. Phân hệ Client</h6>
            <span class="badge bg-light text-primary mt-1 small">UC-07 → UC-13</span>
          </div>
          <div class="card-body p-3">
            <div class="list-group list-group-flush small">
              <router-link to="/exercises" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">🏋️</span> UC-07 &amp; 08: Tìm kiếm &amp; Xem chi tiết bài tập
              </router-link>
              <router-link to="/workouts" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">📅</span> UC-09, 12, 13: Lịch tập cá nhân &amp; Lịch PT giao
              </router-link>
              <router-link to="/nutrition" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">🥗</span> UC-10, 12, 13: Lịch dinh dưỡng &amp; Thực đơn PT giao
              </router-link>
              <router-link to="/find-pt" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-primary me-2">🤝</span> UC-11: Gửi yêu cầu tham gia khóa học tới PT
              </router-link>
            </div>
          </div>
        </div>
      </div>

      <!-- NHÓM 3: PT -->
      <div class="col-lg-3 col-md-6">
        <div class="card h-100 border-0 shadow-sm h-100 border-success">
          <div class="card-header bg-success text-white py-3">
            <h6 class="mb-0 fw-bold">3. Phân hệ PT</h6>
            <span class="badge bg-light text-success mt-1 small">UC-14 → UC-18</span>
          </div>
          <div class="card-body p-3">
            <div class="list-group list-group-flush small">
              <router-link to="/pt/requests" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-success me-2">📨</span> UC-14: Xem &amp; Duyệt / Từ chối yêu cầu khóa học
              </router-link>
              <router-link to="/pt/students" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-success me-2">👨‍🏫</span> UC-15 → 18: Quản lý học viên, Lên lịch tập/dinh dưỡng, Gửi feedback
              </router-link>
            </div>
          </div>
        </div>
      </div>

      <!-- NHÓM 4: Admin -->
      <div class="col-lg-3 col-md-6">
        <div class="card h-100 border-0 shadow-sm h-100 border-danger">
          <div class="card-header bg-danger text-white py-3">
            <h6 class="mb-0 fw-bold">4. Phân hệ Admin</h6>
            <span class="badge bg-light text-danger mt-1 small">UC-19 → UC-21</span>
          </div>
          <div class="card-body p-3">
            <div class="list-group list-group-flush small">
              <router-link to="/admin/exercises" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-danger me-2">📦</span> UC-19: Quản lý kho bài tập (CRUD)
              </router-link>
              <router-link to="/admin/users" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-danger me-2">👥</span> UC-20: Quản lý User / PT (tạo, khóa/mở khóa)
              </router-link>
              <router-link to="/admin/analytics" class="list-group-item list-group-item-action py-2 border-0">
                <span class="text-danger me-2">📊</span> UC-21: Thống kê lượt truy cập
              </router-link>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- TỔNG QUAN 21 UC -->
    <div class="row mt-5">
      <div class="col-12">
        <div class="card border-0 shadow-sm bg-white">
          <div class="card-header bg-light py-3">
            <h6 class="mb-0 fw-bold text-dark">🗺️ Bản đồ tổng quan 21 Use Case</h6>
          </div>
          <div class="card-body p-0">
            <table class="table table-sm table-hover mb-0 align-middle">
              <thead class="table-light">
                <tr>
                  <th style="width: 8%;" class="small text-muted">#</th>
                  <th class="small text-muted">Use Case</th>
                  <th class="small text-muted">Chức năng</th>
                  <th class="small text-muted" style="width: 22%;">Đường dẫn</th>
                  <th class="small text-muted" style="width: 16%;">Vai trò chính</th>
                </tr>
              </thead>
              <tbody>
                <tr>
                  <td class="small fw-bold text-primary">01</td>
                  <td class="small">Đăng ký tài khoản</td>
                  <td class="small">Mặc định role = CLIENT</td>
                  <td class="small text-secondary"><code>/register</code></td>
                  <td class="small badge bg-primary">Khách</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">02</td>
                  <td class="small">Đăng nhập</td>
                  <td class="small">Kiểm tra trạng thái LOCKED</td>
                  <td class="small text-secondary"><code>/login</code></td>
                  <td class="small badge bg-primary">Khách</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">03</td>
                  <td class="small">Quên mật khẩu</td>
                  <td class="small">Gửi yêu cầu khôi phục</td>
                  <td class="small text-secondary"><code>/forgot-password</code></td>
                  <td class="small badge bg-primary">Khách</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">04–06</td>
                  <td class="small">Hồ sơ, Đổi mật khẩu, Đăng xuất</td>
                  <td class="small">Quản lý tài khoản cá nhân</td>
                  <td class="small text-secondary"><code>/profile</code></td>
                  <td class="small badge bg-info">Tất cả</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">07–08</td>
                  <td class="small">Kho bài tập</td>
                  <td class="small">Tìm kiếm &amp; xem chi tiết bài tập gym</td>
                  <td class="small text-secondary"><code>/exercises</code></td>
                  <td class="small badge bg-success">Client</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">09</td>
                  <td class="small">Lịch tập cá nhân</td>
                  <td class="small">Tự thiết kế lịch tập (mở sửa)</td>
                  <td class="small text-secondary"><code>/workouts</code></td>
                  <td class="small badge bg-success">Client</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">10</td>
                  <td class="small">Lịch dinh dưỡng</td>
                  <td class="small">Tự thiết kế thực đơn cá nhân</td>
                  <td class="small text-secondary"><code>/nutrition</code></td>
                  <td class="small badge bg-success">Client</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">11</td>
                  <td class="small">Đăng ký khóa học</td>
                  <td class="small">Gửi yêu cầu tham gia học với PT</td>
                  <td class="small text-secondary"><code>/find-pt</code></td>
                  <td class="small badge bg-success">Client</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">12–13</td>
                  <td class="small">Lịch PT giao &amp; Tiến độ</td>
                  <td class="small">Khóa cấu trúc, chỉ nhập kết quả &amp; feedback</td>
                  <td class="small text-secondary"><code>/workouts</code>, <code>/nutrition</code></td>
                  <td class="small badge bg-success">Client</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">14</td>
                  <td class="small">Duyệt yêu cầu học viên</td>
                  <td class="small">Xem, duyệt / từ chối yêu cầu khóa học</td>
                  <td class="small text-secondary"><code>/pt/requests</code></td>
                  <td class="small badge bg-success">PT</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">15–18</td>
                  <td class="small">Quản lý học viên &amp; Lên lịch</td>
                  <td class="small">CRUD học viên, lên lịch tập/dinh dưỡng, gửi feedback</td>
                  <td class="small text-secondary"><code>/pt/students</code></td>
                  <td class="small badge bg-success">PT</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">19</td>
                  <td class="small">Quản lý kho bài tập</td>
                  <td class="small">CRUD bài tập gym cho hệ thống</td>
                  <td class="small text-secondary"><code>/admin/exercises</code></td>
                  <td class="small badge bg-danger">Admin</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">20</td>
                  <td class="small">Quản lý người dùng</td>
                  <td class="small">Tạo PT, khóa / mở khóa tài khoản</td>
                  <td class="small text-secondary"><code>/admin/users</code></td>
                  <td class="small badge bg-danger">Admin</td>
                </tr>
                <tr>
                  <td class="small fw-bold text-primary">21</td>
                  <td class="small">Thống kê truy cập</td>
                  <td class="small">Biểu đồ lượt truy cập theo Ngày, Tuần, Tháng, Năm</td>
                  <td class="small text-secondary"><code>/admin/analytics</code></td>
                  <td class="small badge bg-danger">Admin</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
/* Trang chủ HomeHub — tổng hợp toàn bộ 21 UC.
   Chỉ dùng Vue 3 + Bootstrap 5, không cần logic phức tạp,
   phân quyền sẽ được hoàn thiện sau bằng Spring Security. */
</script>

<style scoped>
/* Tù nhẹ cho danh sách chức năng */
.list-group-item {
  transition: background-color 0.15s ease, transform 0.1s ease;
  cursor: pointer;
}
.list-group-item:hover {
  background-color: rgba(0,0,0,0.03);
  transform: translateX(4px);
}

/* Badge màu nhạt cho alert lưu ý */
.bg-yellow-50 {
  background-color: #fffde7 !important;
}
.border-yellow-100 {
  border-color: #ffe082 !important;
}

/* Hover nhẹ cho card nhóm */
.card {
  transition: box-shadow 0.2s ease;
}
.card:hover {
  box-shadow: 0 0.5rem 1rem rgba(0,0,0,0.08) !important;
}

/* Table nhỏ gọn */
.table th, .table td {
  vertical-align: middle !important;
}
</style>