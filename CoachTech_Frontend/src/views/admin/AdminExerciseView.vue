<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-19: Quản lý kho bài tập (Admin)</h4>
      <button class="btn btn-outline-secondary btn-sm" @click="load" :disabled="loading">↻ Tải lại</button>
    </div>

    <!-- Thông báo -->
    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <!-- Form Thêm / Sửa -->
    <div class="card mb-4">
      <div class="card-header fw-bold small">
        {{ form.id ? `Cập nhật bài tập #${form.id}` : 'Thêm bài tập mới vào kho' }}
      </div>
      <div class="card-body">
        <form @submit.prevent="save" class="row g-2">
          <div class="col-md-4">
            <label class="form-label small">Tên bài tập *</label>
            <input v-model="form.name" class="form-control form-control-sm" />
          </div>
          <div class="col-md-4">
            <label class="form-label small">Nhóm cơ chính *</label>
            <input v-model="form.muscleGroup" class="form-control form-control-sm" />
          </div>
          <div class="col-md-4">
            <label class="form-label small">Nhóm cơ phụ</label>
            <input v-model="form.synergistMuscles" class="form-control form-control-sm" />
          </div>
          <div class="col-md-6">
            <label class="form-label small">Dụng cụ tập luyện</label>
            <input v-model="form.equipment" class="form-control form-control-sm" />
          </div>
          <div class="col-md-6">
            <label class="form-label small">URL Ảnh / GIF / Mô hình 3D</label>
            <input v-model="form.mediaUrl" class="form-control form-control-sm" />
          </div>
          <div class="col-md-6">
            <label class="form-label small">Hướng dẫn kỹ thuật *</label>
            <textarea v-model="form.instructions" class="form-control form-control-sm" rows="2"></textarea>
          </div>
          <div class="col-md-6">
            <label class="form-label small">Lưu ý tránh chấn thương</label>
            <textarea v-model="form.injuryWarnings" class="form-control form-control-sm" rows="2"></textarea>
          </div>
          <div class="col-12 mt-2 d-flex gap-2">
            <button type="submit" class="btn btn-primary btn-sm" :disabled="saving">
              {{ saving ? 'Đang lưu...' : (form.id ? 'Cập nhật' : 'Thêm mới') }}
            </button>
            <button type="button" class="btn btn-outline-secondary btn-sm" @click="resetForm">Làm trống</button>
          </div>
        </form>
      </div>
    </div>

    <!-- Bảng danh sách -->
    <div class="card">
      <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-bold small">Danh sách bài tập ({{ exercises.length }})</span>
        <div class="input-group input-group-sm" style="max-width: 320px;">
          <input v-model="keyword" class="form-control" placeholder="Tìm theo tên / nhóm cơ..."
                 @keyup.enter="load" />
          <button class="btn btn-outline-primary" @click="load">Tìm</button>
        </div>
      </div>
      <div class="table-responsive">
        <table class="table table-bordered table-sm mb-0 align-middle">
          <thead class="table-light">
            <tr>
              <th style="width: 60px;">ID</th>
              <th>Tên bài tập</th>
              <th>Nhóm cơ</th>
              <th>Dụng cụ</th>
              <th>Cơ phụ</th>
              <th class="text-end" style="width: 130px;">Thao tác</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="6" class="text-center text-muted py-3">Đang tải...</td>
            </tr>
            <tr v-else-if="exercises.length === 0">
              <td colspan="6" class="text-center text-muted py-3">Chưa có bài tập nào trong kho.</td>
            </tr>
            <tr v-for="item in exercises" :key="item.id">
              <td>{{ item.id }}</td>
              <td>{{ item.name }}</td>
              <td>{{ item.muscleGroup }}</td>
              <td>{{ item.equipment }}</td>
              <td>{{ item.synergistMuscles }}</td>
              <td class="text-end">
                <button class="btn btn-warning btn-sm me-1" @click="edit(item)">Sửa</button>
                <button class="btn btn-danger btn-sm" @click="remove(item)">Xóa</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { adminService } from '@/services/adminService'

const exercises = ref([])
const keyword = ref('')
const loading = ref(false)
const saving = ref(false)
const error = ref('')
const success = ref('')

const emptyForm = {
  id: null, name: '', muscleGroup: '', synergistMuscles: '',
  equipment: '', instructions: '', injuryWarnings: '', mediaUrl: '',
}
const form = reactive({ ...emptyForm })

const showSuccess = (msg) => {
  success.value = msg
  error.value = ''
  setTimeout(() => (success.value = ''), 2500)
}
const showError = (e) => {
  error.value = e.response?.data?.message || e.message || 'Có lỗi xảy ra'
  success.value = ''
}

const load = async () => {
  loading.value = true
  error.value = ''
  try {
    const res = await adminService.getExercises(keyword.value ? { keyword: keyword.value } : {})
    exercises.value = res.data.data
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const save = async () => {
  saving.value = true
  try {
    const payload = { ...form }
    if (form.id) {
      const res = await adminService.updateExercise(form.id, payload)
      showSuccess(res.data.message || 'Cập nhật thành công')
    } else {
      const res = await adminService.createExercise(payload)
      showSuccess(res.data.message || 'Thêm mới thành công')
    }
    resetForm()
    await load()
  } catch (e) {
    showError(e)
  } finally {
    saving.value = false
  }
}

const edit = (item) => {
  Object.assign(form, {
    id: item.id,
    name: item.name ?? '',
    muscleGroup: item.muscleGroup ?? '',
    synergistMuscles: item.synergistMuscles ?? '',
    equipment: item.equipment ?? '',
    instructions: item.instructions ?? '',
    injuryWarnings: item.injuryWarnings ?? '',
    mediaUrl: item.mediaUrl ?? '',
  })
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const remove = async (item) => {
  if (!window.confirm(`Xóa bài tập "${item.name}"?`)) return
  try {
    await adminService.deleteExercise(item.id)
    showSuccess('Xóa bài tập thành công')
    if (form.id === item.id) resetForm()
    await load()
  } catch (e) {
    showError(e)
  }
}

const resetForm = () => Object.assign(form, emptyForm)

onMounted(load)
</script>
