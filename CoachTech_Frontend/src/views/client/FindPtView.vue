<template>
  <div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-11: Đăng ký tham gia khóa học với PT</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <div class="row g-4">
      <!-- Form gửi yêu cầu -->
      <div class="col-md-5">
        <div class="card">
          <div class="card-header fw-bold small">Gửi yêu cầu huấn luyện</div>
          <div class="card-body">
            <form @submit.prevent>
              <div class="mb-2">
                <label class="form-label">Chọn Huấn luyện viên (PT) *</label>
                <select class="form-select form-select-sm"><option value="">-- Danh sách PT trống --</option></select>
              </div>
              <div class="mb-3">
                <label class="form-label">Lời nhắn / Mục tiêu mong muốn</label>
                <textarea class="form-control form-control-sm" rows="3" placeholder="VD: Muốn giảm 5kg trong 2 tháng..."></textarea>
              </div>
              <button type="submit" class="btn btn-primary btn-sm w-100">Gửi yêu cầu đăng ký</button>
            </form>
          </div>
        </div>
      </div>

      <!-- Trạng thái yêu cầu đã gửi -->
      <div class="col-md-7">
        <div class="card">
          <div class="card-header fw-bold small">Trạng thái các yêu cầu đã gửi</div>
          <table class="table table-bordered table-sm mb-0">
            <thead class="table-light">
              <tr><th>PT nhận yêu cầu</th><th>Lời nhắn</th><th>Ngày gửi</th><th>Trạng thái</th></tr>
            </thead>
            <tbody>
              <tr><td colspan="4" class="text-center text-muted py-4">Chưa gửi yêu cầu nào.</td></tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>