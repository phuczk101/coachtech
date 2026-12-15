<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Kho bài tập</h4>
      <button class="btn btn-outline-secondary btn-sm" @click="load" :disabled="loading">↻ Tải lại</button>
    </div>

    <!-- UC-07: Tìm kiếm & lọc -->
    <div class="card card-body mb-3">
      <form class="row g-2" @submit.prevent="load">
        <div class="col-md-4">
          <input v-model="filters.keyword" class="form-control form-control-sm" placeholder="Tên bài tập / nhóm cơ..." />
        </div>
        <div class="col-md-3">
          <input v-model="filters.muscleGroup" class="form-control form-control-sm" placeholder="Nhóm cơ (VD: Ngực)" />
        </div>
        <div class="col-md-3">
          <input v-model="filters.equipment" class="form-control form-control-sm" placeholder="Dụng cụ (VD: Tạ đơn)" />
        </div>
        <div class="col-md-1">
          <button class="btn btn-primary btn-sm w-100">Tìm</button>
        </div>
        <div class="col-md-1">
          <button type="button" class="btn btn-outline-secondary btn-sm w-100" @click="reset">Xóa</button>
        </div>
      </form>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>

    <div class="row g-3">
      <!-- Danh sách -->
      <div class="col-md-7">
        <div class="card">
          <div class="card-header fw-bold small">Danh sách bài tập ({{ exercises.length }})</div>
          <div class="table-responsive">
            <table class="table table-sm table-hover mb-0 align-middle">
              <thead class="table-light">
                <tr><th>Tên bài tập</th><th>Nhóm cơ</th><th>Dụng cụ</th><th></th></tr>
              </thead>
              <tbody>
                <tr v-if="loading">
                  <td colspan="4" class="text-center text-muted py-3">Đang tải...</td>
                </tr>
                <tr v-else-if="exercises.length === 0">
                  <td colspan="4" class="text-center text-muted py-3">Không tìm thấy bài tập phù hợp.</td>
                </tr>
                <tr v-for="item in exercises" :key="item.id"
                    :class="{ 'table-primary': selected?.id === item.id }">
                  <td class="small fw-bold">{{ item.name }}</td>
                  <td class="small">{{ item.muscleGroup }}</td>
                  <td class="small text-muted">{{ item.equipment }}</td>
                  <td class="text-end">
                    <button class="btn btn-outline-primary btn-sm" @click="selected = item">Chi tiết</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- UC-08: Chi tiết -->
      <div class="col-md-5">
        <div class="card h-100">
          <div class="card-header fw-bold small">Chi tiết kỹ thuật động tác</div>
          <div class="card-body small">
            <div v-if="!selected" class="text-center text-muted py-5">
              Chọn một bài tập bên trái để xem chi tiết.
            </div>
            <template v-else>
              <img v-if="selected.mediaUrl" :src="selected.mediaUrl" :alt="selected.name"
                   class="img-fluid rounded border mb-2 w-100" style="max-height: 220px; object-fit: contain;"
                   @error="$event.target.style.display = 'none'" />
              <div v-else class="border bg-light text-center py-4 mb-2 text-muted">[Chưa có ảnh / GIF / mô hình 3D]</div>

              <p class="mb-1"><b>Tên bài tập:</b> {{ selected.name }}</p>
              <p class="mb-1"><b>Nhóm cơ chính:</b> {{ selected.muscleGroup }}</p>
              <p class="mb-1"><b>Nhóm cơ phụ:</b> {{ selected.synergistMuscles || '---' }}</p>
              <p class="mb-1"><b>Dụng cụ:</b> {{ selected.equipment || '---' }}</p>
              <p class="mb-1"><b>Hướng dẫn kỹ thuật:</b> {{ selected.instructions }}</p>
              <p class="mb-0 text-danger"><b>Lưu ý tránh chấn thương:</b> {{ selected.injuryWarnings || '---' }}</p>
            </template>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { exerciseService } from '@/services/exerciseService'

const exercises = ref([])
const selected = ref(null)
const loading = ref(false)
const error = ref('')
const filters = reactive({ keyword: '', muscleGroup: '', equipment: '' })

const load = async () => {
  loading.value = true
  error.value = ''
  try {
    const params = {}
    if (filters.keyword) params.keyword = filters.keyword
    if (filters.muscleGroup) params.muscleGroup = filters.muscleGroup
    if (filters.equipment) params.equipment = filters.equipment

    const res = await exerciseService.getExercises(params)
    exercises.value = res.data.data
    if (selected.value && !exercises.value.some((e) => e.id === selected.value.id)) {
      selected.value = null
    }
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Không tải được kho bài tập'
  } finally {
    loading.value = false
  }
}

const reset = () => {
  Object.assign(filters, { keyword: '', muscleGroup: '', equipment: '' })
  load()
}

onMounted(load)
</script>
