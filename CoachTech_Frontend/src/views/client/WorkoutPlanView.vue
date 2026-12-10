<template>
  <div class="container-fluid py-4 px-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-09, UC-12, UC-13: Lịch tập luyện (Bảng lưới Excel)</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <!-- Chuyển đổi 2 chế độ để kiểm tra quy tắc khóa/mở cấu trúc -->
    <div class="btn-group btn-group-sm mb-3">
      <button class="btn" :class="mode === 'PERSONAL' ? 'btn-primary' : 'btn-outline-primary'" @click="mode = 'PERSONAL'">
        Chế độ 1: Lịch cá nhân tự thiết kế (UC-09 - Mở sửa cấu trúc)
      </button>
      <button class="btn" :class="mode === 'PT_ASSIGNED' ? 'btn-warning' : 'btn-outline-warning'" @click="mode = 'PT_ASSIGNED'">
        Chế độ 2: Lịch do PT giao (UC-12 & UC-13 - Khóa cấu trúc, chỉ nhập tiến độ)
      </button>
    </div>

    <div class="card">
      <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-bold small">{{ mode === 'PERSONAL' ? 'Lịch tập cá nhân' : 'Giáo án PT giao (Chỉ xem cấu trúc)' }}</span>
        <div class="d-flex gap-2">
          <template v-if="mode === 'PERSONAL'">
            <button class="btn btn-outline-secondary btn-sm">+ Thêm từ Mẫu có sẵn</button>
            <button class="btn btn-outline-secondary btn-sm" @click="customCols.push('Cột mới')">+ Thêm cột tùy chỉnh</button>
            <button class="btn btn-outline-primary btn-sm" @click="rows.push({})">+ Thêm dòng bài tập</button>
          </template>
          <button class="btn btn-success btn-sm">Lưu bảng lịch tập</button>
        </div>
      </div>

      <div class="table-responsive">
        <table class="table table-bordered table-sm align-middle mb-0">
          <thead class="table-light">
            <tr>
              <th>Ngày / Buổi</th>
              <th>Bài tập (Kho hoặc tự gõ)</th>
              <th>Sets</th>
              <th>Reps</th>
              <th>Nghỉ</th>
              <th v-for="(c, i) in customCols" :key="i">{{ c }}</th>
              <th class="bg-info-subtle">Hoàn thành</th>
              <th class="bg-info-subtle">Kết quả thực tế (UC-13)</th>
              <th class="bg-info-subtle">Ghi chú học viên</th>
              <th class="bg-warning-subtle">Feedback của PT (Chỉ xem)</th>
              <th v-if="mode === 'PERSONAL'">Xóa</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="rows.length === 0">
              <td :colspan="10 + customCols.length" class="text-center text-muted py-4">
                Bảng trống. {{ mode === 'PERSONAL' ? 'Bấm "+ Thêm dòng bài tập" để tạo dòng mới.' : 'Chưa có giáo án nào được PT giao.' }}
              </td>
            </tr>
            <tr v-for="(r, idx) in rows" :key="idx">
              <td><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" placeholder="Thứ 2..." /></td>
              <td><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" placeholder="Tên bài tập..." /></td>
              <td><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" /></td>
              <td><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" /></td>
              <td><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" /></td>
              <td v-for="(c, i) in customCols" :key="i"><input :disabled="mode === 'PT_ASSIGNED'" class="form-control form-control-sm border-0" /></td>
              <td class="text-center"><input type="checkbox" class="form-check-input" /></td>
              <td><input class="form-control form-control-sm border-0" placeholder="Mức tạ / Reps..." /></td>
              <td><input class="form-control form-control-sm border-0" placeholder="Ghi chú..." /></td>
              <td><input disabled class="form-control form-control-sm border-0 bg-light" placeholder="Nhận xét từ PT..." /></td>
              <td v-if="mode === 'PERSONAL'" class="text-center"><button class="btn btn-sm text-danger p-0" @click="rows.splice(idx, 1)">✕</button></td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const mode = ref('PERSONAL')
const customCols = ref([])
const rows = ref([])
</script>