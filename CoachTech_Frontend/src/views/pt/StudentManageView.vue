<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Quản lý học viên</h4>
      <span class="badge bg-secondary">{{ email }}</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <!-- Form cập nhật học viên -->
    <div class="card mb-4" v-if="editForm.id">
      <div class="card-header fw-bold small">
        Cập nhật học viên: {{ editForm.clientFullName }} ({{ editForm.clientEmail }})
      </div>
      <div class="card-body">
        <form @submit.prevent="saveStudent" class="row g-2">
          <div class="col-md-3">
            <label class="form-label small">Mục tiêu</label>
            <input :value="editForm.goal" class="form-control form-control-sm" disabled />
          </div>
          <div class="col-md-2">
            <label class="form-label small">Cao (cm) / Nặng (kg)</label>
            <input :value="`${editForm.heightCm ?? '-'} / ${editForm.weightKg ?? '-'}`" class="form-control form-control-sm" disabled />
          </div>
          <div class="col-md-4">
            <label class="form-label small">Ghi chú của PT</label>
            <textarea v-model="editForm.ptNotes" class="form-control form-control-sm" rows="2"></textarea>
          </div>
          <div class="col-md-2">
            <label class="form-label small">Trạng thái</label>
            <select v-model="editForm.status" class="form-select form-select-sm">
              <option value="ACTIVE">ACTIVE</option>
              <option value="COMPLETED">COMPLETED</option>
              <option value="CANCELLED">CANCELLED</option>
            </select>
          </div>
          <div class="col-md-1 d-flex align-items-end">
            <button class="btn btn-primary btn-sm w-100" :disabled="saving">{{ saving ? '...' : 'Lưu' }}</button>
          </div>
        </form>
        <p v-if="editForm.injuryHistory" class="small text-muted mt-2 mb-0">
          Tiền sử chấn thương: {{ editForm.injuryHistory }}
        </p>
      </div>
    </div>

    <!-- Danh sách học viên -->
    <div class="card">
      <div class="card-header fw-bold small">Học viên của tôi ({{ students.length }})</div>
      <div class="table-responsive">
        <table class="table table-sm table-hover mb-0 align-middle">
          <thead class="table-light">
            <tr>
              <th>Học viên</th>
              <th>Điện thoại</th>
              <th>Mục tiêu</th>
              <th>Cao / Nặng</th>
              <th>Trạng thái</th>
              <th>Ghi chú PT</th>
              <th class="text-end" style="width: 170px;">Thao tác</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="7" class="text-center text-muted py-3">Đang tải...</td>
            </tr>
            <tr v-else-if="students.length === 0">
              <td colspan="7" class="text-center text-muted py-3">
                Chưa có học viên. Học viên được thêm khi bạn duyệt yêu cầu tham gia.
              </td>
            </tr>
            <tr v-for="s in students" :key="s.id">
              <td>
                <div class="fw-bold small">{{ s.clientFullName }}</div>
                <div class="text-muted small">{{ s.clientEmail }}</div>
              </td>
              <td class="small">{{ s.phone }}</td>
              <td class="small">{{ s.goal }}</td>
              <td class="small">{{ s.heightCm ?? '-' }} / {{ s.weightKg ?? '-' }}</td>
              <td><span class="badge" :class="statusClass(s.status)">{{ s.status }}</span></td>
              <td class="small text-muted text-truncate" style="max-width: 180px;">{{ s.ptNotes }}</td>
              <td class="text-end">
                <button class="btn btn-warning btn-sm me-1" @click="startEdit(s)">Sửa</button>
                <button class="btn btn-danger btn-sm" @click="removeStudent(s)">Kết thúc</button>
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
import { ptClientService } from '@/services/ptClientService'
import { currentEmail } from '@/services/session'

const email = currentEmail()
const students = ref([])
const loading = ref(false)
const saving = ref(false)
const error = ref('')
const success = ref('')

const editForm = reactive({
  id: null, clientEmail: '', clientFullName: '', goal: '', heightCm: null, weightKg: null,
  injuryHistory: '', ptNotes: '', status: 'ACTIVE',
})

const statusClass = (status) => ({
  ACTIVE: 'bg-success',
  COMPLETED: 'bg-primary',
  CANCELLED: 'bg-secondary',
}[status] || 'bg-secondary')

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
    const res = await ptClientService.getByPt(email)
    students.value = res.data.data
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const startEdit = (s) => {
  Object.assign(editForm, {
    id: s.id,
    clientEmail: s.clientEmail,
    clientFullName: s.clientFullName,
    goal: s.goal,
    heightCm: s.heightCm,
    weightKg: s.weightKg,
    injuryHistory: s.injuryHistory,
    ptNotes: s.ptNotes ?? '',
    status: s.status,
  })
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const saveStudent = async () => {
  saving.value = true
  try {
    await ptClientService.update(editForm.id, { ptNotes: editForm.ptNotes, status: editForm.status })
    showSuccess('Cập nhật học viên thành công')
    editForm.id = null
    await load()
  } catch (e) {
    showError(e)
  } finally {
    saving.value = false
  }
}

const removeStudent = async (s) => {
  if (!window.confirm(`Kết thúc và xóa khóa học của ${s.clientEmail}?`)) return
  try {
    await ptClientService.remove(s.id)
    showSuccess('Đã kết thúc khóa học')
    if (editForm.id === s.id) editForm.id = null
    await load()
  } catch (e) {
    showError(e)
  }
}

onMounted(load)
</script>
