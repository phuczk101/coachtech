<template>
  <div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-14: Danh sách yêu cầu tham gia khóa học (PT)</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <div class="card">
      <div class="card-header small text-muted">Quy tắc: Chỉ khi bấm <b>Duyệt (APPROVED)</b>, học viên mới được thêm vào danh sách quản lý của PT.</div>
      <table class="table table-bordered table-sm align-middle mb-0">
        <thead class="table-light">
          <tr>
            <th>Mã YC</th>
            <th>Học viên (Client)</th>
            <th>Lời nhắn đăng ký</th>
            <th>Thời gian gửi</th>
            <th>Trạng thái</th>
            <th style="width: 160px;">Thao tác</th>
          </tr>
        </thead>
        <tbody>
          <tr><td colspan="6" class="text-center text-muted py-4">Chưa có yêu cầu đăng ký khóa học nào.</td></tr>
        </tbody>
      </table>
    </div>
  </div>
</template>