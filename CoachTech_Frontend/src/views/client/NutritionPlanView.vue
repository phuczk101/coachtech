<template>
  <div class="container-fluid py-4 px-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-10, UC-12, UC-13: Kế hoạch Dinh dưỡng (Bảng tính linh hoạt)</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <div class="card">
      <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-bold small">Bảng thực đơn & Macro tự do</span>
        <div class="d-flex gap-2">
          <button class="btn btn-outline-secondary btn-sm" @click="cols.push('Chỉ số mới')">+ Thêm cột dinh dưỡng</button>
          <button class="btn btn-outline-primary btn-sm" @click="rows.push({})">+ Thêm dòng bữa ăn</button>
          <button class="btn btn-success btn-sm">Lưu thực đơn</button>
        </div>
      </div>

      <div class="table-responsive">
        <table class="table table-bordered table-sm align-middle mb-0">
          <thead class="table-light">
            <tr>
              <th v-for="(col, idx) in cols" :key="idx">
                <input v-model="cols[idx]" class="form-control form-control-sm fw-bold border-0 bg-transparent p-0" />
              </th>
              <th style="width: 50px;">Xóa</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="rows.length === 0">
              <td :colspan="cols.length + 1" class="text-center text-muted py-4">Chưa có dòng thực đơn nào.</td>
            </tr>
            <tr v-for="(r, rIdx) in rows" :key="rIdx">
              <td v-for="(col, cIdx) in cols" :key="cIdx"><input class="form-control form-control-sm border-0" /></td>
              <td class="text-center"><button class="btn btn-sm text-danger p-0" @click="rows.splice(rIdx, 1)">✕</button></td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="card-footer">
        <label class="form-label small fw-bold mb-1">Nhận xét / Feedback của PT:</label>
        <textarea disabled class="form-control form-control-sm" rows="2" placeholder="Chưa có nhận xét từ PT..."></textarea>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const cols = ref(['Bữa ăn', 'Món ăn / Khối lượng', 'Calo (kcal)', 'Protein (g)', 'Carbs (g)', 'Fat (g)'])
const rows = ref([])
</script>