<template>
  <div class="landing-page">
    <!-- NAVBAR -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark fixed-top shadow-sm">
      <div class="container px-4">
        <router-link to="/" class="navbar-brand fw-bold d-flex align-items-center gap-2">
          <span class="badge bg-primary rounded-pill">CT</span>
          <span>CoachTech</span>
        </router-link>

        <button
          class="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#landingNavbar"
          aria-controls="landingNavbar"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="landingNavbar">
          <ul class="navbar-nav me-auto mb-2 mb-lg-0 small">
            <li class="nav-item"><router-link to="/" class="nav-link">Trang chủ</router-link></li>
            <li class="nav-item"><router-link to="#features" class="nav-link">Tính năng</router-link></li>
            <li class="nav-item"><router-link to="#how-it-works" class="nav-link">Cách hoạt động</router-link></li>
            <li class="nav-item"><router-link to="#roles" class="nav-link">Vai trò</router-link></li>
          </ul>

          <div class="d-flex gap-2">
            <router-link to="/login" class="btn btn-outline-light btn-sm">Đăng nhập</router-link>
            <router-link to="/register" class="btn btn-primary btn-sm">Đăng ký miễn phí</router-link>
          </div>
        </div>
      </div>
    </nav>

    <!-- HERO SECTION -->
    <section class="hero-section text-white text-center py-5" style="min-height: 80vh;">
      <div class="container position-relative z-3">
        <div class="row justify-content-center">
          <div class="col-lg-8">
            <span class="badge bg-warning text-dark px-3 py-2 rounded-pill mb-3 d-inline-block small fw-bold">
              🚀 Giới thiệu công khai — Chưa cần đăng nhập
            </span>
            <h1 class="display-4 fw-bold mb-4">Huấn luyện cá nhân hóa,<br class="d-none d-md-block" />dễ dàng hơn bao giờ hết.</h1>
            <p class="lead mb-5 fs-5 opacity-90">
              CoachTech kết nối Huấn luyện viên (PT) và học viên tập gym. Lập lịch tập, chế độ dinh dưỡng,
              theo dõi tiến độ và gửi feedback — tất cả trong một nền tảng duy nhất.
            </p>

            <div class="d-flex flex-column flex-sm-center gap-3 justify-content-center">
              <router-link to="/register" class="btn btn-primary btn-lg px-5 py-3 fw-bold">
                🚀 Bắt đầu ngay — Miễn phí
              </router-link>
              <router-link to="#features" class="btn btn-outline-light btn-lg px-5 py-3">
                Xem tính năng
              </router-link>
            </div>

            <!-- Anh minh họa đơn giản (CSS / placeholder) -->
            <div class="mt-5 d-none d-md-block position-relative">
              <div class="d-flex justify-content-center">
                <div class="bg-primary rounded-3 p-4 shadow-lg" style="max-width: 520px; width: 100%; border: 1px solid rgba(255,255,255,0.2);">
                  <div class="row g-3 text-center">
                    <div class="col-4">
                      <div class="fw-bold fs-4 text-warning">1000+</div>
                      <div class="small opacity-80">Bài tập</div>
                    </div>
                    <div class="col-4">
                      <div class="fw-bold fs-4 text-warning">50+</div>
                      <div class="small opacity-80">PT verfüg</div>
                    </div>
                    <div class="col-4">
                      <div class="fw-bold fs-4 text-warning">24/7</div>
                      <div class="small opacity-80">Hỗ trợ</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- overlay渐变 -->
      <div class="absolute top-0 start-0 w-100 h-100 bg-gradient-to-b from-dark via-transparent to-dark opacity-75"></div>
    </section>

    <!-- TÍNH NĂNG -->
    <section id="features" class="py-5 bg-light">
      <div class="container px-4">
        <div class="text-center mb-5">
          <h2 class="fw-bold mb-3">Tất cả những gì PT và học viên cần</h2>
          <p class="text-muted fs-6">Các công cụ cốt lõi để huấn luyện hiệu quả từ xa.</p>
        </div>

        <div class="row g-4">
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white">
              <div class="card-body text-center p-4">
                <div class="bg-primary bg-opacity-10 text-primary p-3 rounded-circle mb-3 inline-block">
                  🏋️
                </div>
                <h5 class="card-title fw-bold">Kho bài tập</h5>
                <p class="card-text small text-muted">Tìm kiếm &amp; xem chi tiết hơn 1000 bài tập gym kèm hướng dẫn &amp; cảnh báo chấn thương.</p>
              </div>
            </div>
          </div>
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white">
              <div class="card-body text-center p-4">
                <div class="bg-success bg-opacity-10 text-success p-3 rounded-circle mb-3 inline-block">
                  📅
                </div>
                <h5 class="card-title fw-bold">Lịch tập &amp; Dinh dưỡng</h5>
                <p class="card-text small text-muted">Lập lịch tập cá nhân hoặc nhận kế hoạch từ PT, nhập kết quả thực tế theo từng ngày.</p>
              </div>
            </div>
          </div>
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white">
              <div class="card-body text-center p-4">
                <div class="bg-info bg-opacity-10 text-info p-3 rounded-circle mb-3 inline-block">
                  🤝
                </div>
                <h5 class="card-title fw-bold">Kết nối PT – Học viên</h5>
                <p class="card-text small text-muted">Gửi yêu cầu tham gia khóa học, PT duyệt &amp; quản lý danh sách học viên của mình.</p>
              </div>
            </div>
          </div>
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white">
              <div class="card-body text-center p-4">
                <div class="bg-warning bg-opacity-10 text-warning p-3 rounded-circle mb-3 inline-block">
                  💬
                </div>
                <h5 class="card-title fw-bold">Feedback &amp; Tiến độ</h5>
                <p class="card-text small text-muted">PT ghi nhận nhận xét sau mỗi bài tập, học viên theo dõi sự thay đổi cơ thể dễ dàng.</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- CÁCH HOẠT ĐỘNG -->
    <section id="how-it-works" class="py-5 bg-white">
      <div class="container px-4">
        <div class="text-center mb-5">
          <h2 class="fw-bold mb-3">Bắt đầu chỉ trong 4 bước đơn giản</h2>
          <p class="text-muted fs-6">Từ đăng ký đến buổi tập đầu tiên với PT.</p>
        </div>

        <div class="row g-4 justify-content-center">
          <div class="col-md-10 col-lg-8">
            <div class="step-row row g-4 align-items-center">
              <div class="col-2 col-lg-1 text-center">
                <span class="badge bg-primary rounded-circle px-3 py-2 fs-6">01</span>
              </div>
              <div class="col">
                <h6 class="fw-bold">Đăng ký tài khoản</h6>
                <p class="small text-muted mb-0">Tạo tài khoản Client miễn phí, hoàn thiện hồ sơ cá nhân (chiều cao, cân nặng, mục tiêu...).</p>
              </div>
            </div>

            <div class="step-row row g-4 align-items-center mt-4">
              <div class="col-2 col-lg-1 text-center">
                <span class="badge bg-primary rounded-circle px-3 py-2 fs-6">02</span>
              </div>
              <div class="col">
                <h6 class="fw-bold">Tìm và chọn PT</h6>
                <p class="small text-muted mb-0">Duyệt danh sách Huấn luyện viên và gửi yêu cầu tham gia khóa học 1-1.</p>
              </div>
            </div>

            <div class="step-row row g-4 align-items-center mt-4">
              <div class="col-2 col-lg-1 text-center">
                <span class="badge bg-primary rounded-circle px-3 py-2 fs-6">03</span>
                </div>
              <div class="col">
                <h6 class="fw-bold">Nhận kế hoạch tập &amp; ăn</h6>
                <p class="small text-muted mb-0">PT thiết kế lịch tập &amp; thực đơn phù hợp, gửi trực tiếp vào hồ sơ của bạn.</p>
              </div>
            </div>

            <div class="step-row row g-4 align-items-center mt-4">
              <div class="col-2 col-lg-1 text-center">
                <span class="badge bg-primary rounded-circle px-3 py-2 fs-6">04</span>
              </div>
              <div class="col">
                <h6 class="fw-bold">Theo dõi &amp; Nhận feedback</h6>
                <p class="small text-muted mb-0">Ghi nhận kết quả từng buổi, PT phản hồi và điều chỉnh kế hoạch theo tiến độ thực tế.</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- VAI TRÒ -->
    <section id="roles" class="py-5 bg-light">
      <div class="container px-4">
        <div class="text-center mb-5">
          <h2 class="fw-bold mb-3">Dành cho ai?</h2>
          <p class="text-muted fs-6">Ba vai trò chính, mỗi vai trò một trải nghiệm riêng.</p>
        </div>

        <div class="row g-4 justify-content-center">
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white text-center">
              <div class="card-body p-4">
                <div class="bg-success bg-opacity-10 text-success p-3 rounded-circle mb-3 inline-block">👤</div>
                <h5 class="fw-bold">Học viên (Client)</h5>
                <p class="small text-muted">Đăng ký, tìm PT, thực hiện lịch tập/dinh dưỡng, cập nhật tiến độ.</p>
              </div>
            </div>
          </div>
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white text-center">
              <div class="card-body p-4">
                <div class="bg-primary bg-opacity-10 text-primary p-3 rounded-circle mb-3 inline-block">🏋️‍♂️</div>
                <h5 class="fw-bold">Huấn luyện viên (PT)</h5>
                <p class="small text-muted">Duyệt yêu cầu, quản lý học viên, lập lịch tập/dinh dưỡng, gửi feedback.</p>
              </div>
            </div>
          </div>
          <div class="col-md-6 col-lg-3">
            <div class="card h-100 border-0 shadow-sm bg-white text-center">
              <div class="card-body p-4">
                <div class="bg-danger bg-opacity-10 text-danger p-3 rounded-circle mb-3 inline-block">⚙️</div>
                <h5 class="fw-bold">Quản trị viên (Admin)</h5>
                <p class="small text-muted">Quản lý kho bài tập, người dùng, thống kê lượt truy cập hệ thống.</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA CUỐI -->
    <section class="py-5 text-center bg-dark text-white">
      <div class="container px-4">
        <h2 class="fw-bold mb-3">Sẵn sàng bắt đầu?</h2>
        <p class="text-muted mb-4 fs-6">Tham gia cộng đồng CoachTech ngày hôm nay — miễn phí để dùng thử.</p>
        <div class="d-flex flex-column flex-sm-center gap-3 justify-content-center">
          <router-link to="/register" class="btn btn-primary btn-lg px-5 py-3 fw-bold">Tạo tài khoản miễn phí</router-link>
          <router-link to="/login" class="btn btn-outline-light btn-lg px-5 py-3">Đã có tài khoản? Đăng nhập</router-link>
        </div>
      </div>
    </section>

    <!-- FOOTER -->
    <footer class="bg-white border-top py-4">
      <div class="container px-4">
        <div class="row flex-lg-row-reverse align-items-center g-4 py-4">
          <div class="col-10 col-md-auto">
            <div class="d-flex align-items-center text-dark">
              <span class="badge bg-primary rounded-pill me-2">CT</span>
              <span class="fw-bold">CoachTech</span>
            </div>
            <p class="small text-muted mb-0">Hệ thống hỗ trợ Huấn luyện viên &amp; Học viên tập gym / fitness.</p>
          </div>

          <div class="col-8 col-md-auto">
            <ul class="list-unstyled d-flex gap-3 flex-wrap justify-content-center small">
              <li><router-link to="#" class="text-decoration-none text-muted">Giới thiệu</router-link></li>
              <li><router-link to="#" class="text-decoration-none text-muted">Tính năng</router-link></li>
              <li><router-link to="/login" class="text-decoration-none text-muted">Đăng nhập</router-link></li>
              <li><router-link to="/register" class="text-decoration-none text-muted">Đăng ký</router-link></li>
            </ul>
          </div>

          <div class="col-12 col-md-auto text-end">
            <p class="small text-muted mb-0">&copy; 2026 CoachTech — Demo giao diện (UI Skeleton)</p>
          </div>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
/* Trang chủ công khai (Landing page) cho khách vãng lai.
   Chỉ dùng Vue 3 + Bootstrap 5, không cần Backend.
   Phân quyền sẽ được bổ sung sau bằng Spring Security. */
</script>

<style scoped>
/* Hero gradient overlay */
.bg-gradient-to-b {
  background: linear-gradient(to bottom, rgba(0,0,0,0.6) 0%, rgba(0,0,0,0.2) 50%, rgba(0,0,0,0.8) 100%);
}
.absolute { position: absolute; }
.top-0 { top: 0; }
.start-0 { left: 0; }
.w-100 { width: 100%; }
.h-100 { height: 100%; }
.opacity-75 { opacity: 0.75; }

/* Tù nhẹ landing page */
.landing-page {
  scroll-behavior: smooth;
}

.navbar-brand {
  font-size: 1.25rem;
}

.hero-section {
  position: relative;
  overflow: hidden;
}

.card {
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  border-radius: 1rem;
}
.card:hover {
  transform: translateY(-4px);
  box-shadow: 0 0.75rem 1.5rem rgba(0,0,0,0.08) !important;
}

.btn-lg {
  border-radius: 0.75rem;
}

.step-row {
  border-left: 2px solid #dee2e6;
  padding-left: 1rem;
  margin-left: 0.5rem;
}
@media (max-width: 767.98px) {
  .step-row {
    border-left: none;
    padding-left: 0;
    margin-left: 0;
  }
}
</style>