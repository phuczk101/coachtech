<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Yêu cầu tham gia khóa học</h4>
      <span class="badge bg-secondary">{{ email }}</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <div class="card">
      <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-bold small">Danh sách yêu cầu ({{ requests.length }})</span>
        <select v-model="statusFilter" class="form-select form-select-sm" style="max-width: 200px;" @change="load">
          <option value="">-- Tất cả trạng thái --</option>
          <option value="PENDING">PENDING (chờ duyệt)</option>
          <option value="APPROVED">APPROVED</option>
          <option value="REJECTED">REJECTED</option>
        </select>
      </div>
      <div class="table-responsive">
        <table class="table table-sm table-hover mb-0 align-middle">
          <thead class="table-light">
            <tr>
              <th>#</th>
              <th>Client</th>
              <th>Lời nhắn</th>
              <th>Trạng thái</th>
              <th>Thời gian</th>
              <th class="text-end" style="width: 180px;">Thao tác</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="6" class="text-center text-muted py-3">Đang tải...</td>
            </tr>
            <tr v-else-if="requests.length === 0">
              <td colspan="6" class="text-center text-muted py-3">Không có yêu cầu nào.</td>
            </tr>
            <tr v-for="r in requests" :key="r.id">
              <td>{{ r.id }}</td>
              <td>{{ r.clientEmail }}</td>
              <td class="small">{{ r.message }}</td>
              <td><span class="badge" :class="statusClass(r.status)">{{ r.status }}</span></td>
              <td class="small text-muted">{{ formatDate(r.createdAt) }}</td>
              <td class="text-end">
                <template v-if="r.status === 'PENDING'">
                  <button class="btn btn-success btn-sm me-1" :disabled="processingId === r.id" @click="updateStatus(r, 'APPROVED')">Duyệt</button>
                  <button class="btn btn-outline-danger btn-sm" :disabled="processingId === r.id" @click="updateStatus(r, 'REJECTED')">Từ chối</button>
                </template>
                <span v-else class="text-muted small">Đã xử lý</span>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { courseService } from '@/services/courseService'
import { currentEmail } from '@/services/session'

const email = currentEmail()
const requests = ref([])
const statusFilter = ref('')
const loading = ref(false)
const processingId = ref(null)
const error = ref('')
const success = ref('')

const statusClass = (status) => ({
  PENDING: 'bg-warning text-dark',
  APPROVED: 'bg-success',
  REJECTED: 'bg-secondary',
}[status] || 'bg-secondary')

const formatDate = (value) => value ? new Date(value).toLocaleString('vi-VN') : ''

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
    const res = await courseService.getByPt(email, statusFilter.value)
    requests.value = res.data.data
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const updateStatus = async (request, status) => {
  const action = status === 'APPROVED' ? 'duyệt' : 'từ chối'
  if (!window.confirm(`Bạn chắc chắn ${action} yêu cầu #${request.id} của ${request.clientEmail}?`)) return
  processingId.value = request.id
  try {
    const res = await courseService.updateStatus(request.id, status)
    showSuccess(`Đã ${action} yêu cầu #${request.id}`)
    request.status = res.data.data.status
    if (status === 'APPROVED') {
      showSuccess(`Đã duyệt và thêm ${request.clientEmail} vào danh sách học viên`)
    }
    await load()
  } catch (e) {
    showError(e)
  } finally {
    processingId.value = null
  }
}

onMounted(load)
</script>
