<template>
  <div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-15..18: Quản lý học viên, Lên lịch & Feedback (PT)</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <!-- Bảng danh sách học viên (UC-15) -->
    <div class="card mb-4">
      <div class="card-header fw-bold small">UC-15: Danh sách học viên đang hướng dẫn (Chỉ thêm từ yêu cầu đã duyệt)</div>
      <table class="table table-bordered table-sm align-middle mb-0">
        <thead class="table-light">
          <tr>
            <th>Học viên</th>
            <th>Chỉ số / Mục tiêu</th>
            <th>Ghi chú riêng của PT</th>
            <th>Trạng thái khóa</th>
            <th>Thao tác (Sửa / Kết thúc / Giao lịch)</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td colspan="5" class="text-center text-muted py-4">Danh sách học viên trống.</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Khung làm việc với học viên (UC-16, UC-17, UC-18) -->
    <div class="card">
      <div class="card-header fw-bold small">UC-16, UC-17, UC-18: Khu vực soạn lịch & Gửi Feedback cho học viên</div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-4">
            <label class="form-label small fw-bold">Chọn học viên</label>
            <select class="form-select form-select-sm">
              <option>-- Chọn học viên --</option>
            </select>
          </div>
          <div class="col-md-4">
            <label class="form-label small fw-bold">Trạng thái huấn luyện (UC-15)</label>
            <select class="form-select form-select-sm">
              <option>ACTIVE</option>
              <option>COMPLETED</option>
              <option>CANCELLED</option>
            </select>
          </div>
          <div class="col-md-4 d-flex align-items-end gap-2">
            <router-link to="/workouts" class="btn btn-outline-primary btn-sm">UC-16: Soạn lịch tập</router-link>
            <router-link to="/nutrition" class="btn btn-outline-success btn-sm">UC-17: Soạn dinh dưỡng</router-link>
          </div>
          <div class="col-12">
            <label class="form-label small fw-bold">UC-18: Nhật ký tiến độ học viên & Nhập Feedback trực tiếp</label>
            <textarea
              class="form-control form-control-sm"
              rows="3"
              placeholder="Nhập nhận xét, đánh giá buổi tập / thực đơn của học viên..."
            ></textarea>
            <button type="button" class="btn btn-primary btn-sm mt-2">Lưu Feedback & Ghi chú</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>