<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Tìm PT &amp; đăng ký khóa học</h4>
      <span class="badge bg-secondary">{{ email }}</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <div class="row g-4">
      <!-- Danh sách PT -->
      <div class="col-lg-6">
        <div class="card h-100">
          <div class="card-header fw-bold small">Danh sách huấn luyện viên</div>
          <div class="card-body p-0">
            <div v-if="loading" class="text-center text-muted py-4">Đang tải...</div>
            <div v-else-if="pts.length === 0" class="text-center text-muted py-4">Chưa có PT nào.</div>
            <ul v-else class="list-group list-group-flush">
              <li v-for="pt in pts" :key="pt.email"
                  class="list-group-item d-flex justify-content-between align-items-center"
                  :class="{ 'bg-primary-subtle': selected?.email === pt.email }">
                <div>
                  <div class="fw-bold small">{{ pt.fullName }}</div>
                  <div class="text-muted small">{{ pt.email }} · {{ pt.phone }}</div>
                </div>
                <button class="btn btn-outline-primary btn-sm" @click="selected = pt">Chọn</button>
              </li>
            </ul>
          </div>
        </div>
      </div>

      <!-- Form gửi yêu cầu -->
      <div class="col-lg-6">
        <div class="card h-100">
          <div class="card-header fw-bold small">Gửi yêu cầu tham gia</div>
          <div class="card-body">
            <p v-if="!selected" class="text-muted small mb-0">Chọn một PT ở danh sách bên trái.</p>
            <form v-else @submit.prevent="sendRequest">
              <div class="mb-2">
                <label class="form-label small">PT được chọn</label>
                <input :value="selected.fullName + ' (' + selected.email + ')'" class="form-control form-control-sm" readonly />
              </div>
              <div class="mb-2">
                <label class="form-label small">Lời nhắn</label>
                <textarea v-model="message" class="form-control form-control-sm" rows="3"
                          placeholder="Mục tiêu của bạn, thời gian tập..."></textarea>
              </div>
              <button class="btn btn-primary btn-sm" :disabled="sending">
                {{ sending ? 'Đang gửi...' : 'Gửi yêu cầu' }}
              </button>
            </form>
          </div>
        </div>
      </div>
    </div>

    <!-- Yêu cầu đã gửi -->
    <div class="card mt-4">
      <div class="card-header fw-bold small">Yêu cầu đã gửi</div>
      <div class="table-responsive">
        <table class="table table-sm mb-0 align-middle">
          <thead class="table-light">
            <tr><th>#</th><th>PT</th><th>Lời nhắn</th><th>Trạng thái</th><th>Thời gian</th></tr>
          </thead>
          <tbody>
            <tr v-if="myRequests.length === 0">
              <td colspan="5" class="text-center text-muted py-3">Chưa gửi yêu cầu nào.</td>
            </tr>
            <tr v-for="r in myRequests" :key="r.id">
              <td>{{ r.id }}</td>
              <td>{{ r.ptEmail }}</td>
              <td class="small">{{ r.message }}</td>
              <td>
                <span class="badge" :class="statusClass(r.status)">{{ r.status }}</span>
              </td>
              <td class="small text-muted">{{ formatDate(r.createdAt) }}</td>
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
const pts = ref([])
const myRequests = ref([])
const selected = ref(null)
const message = ref('')
const loading = ref(false)
const sending = ref(false)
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
    const [ptRes, reqRes] = await Promise.all([
      courseService.getPts(),
      courseService.getByClient(email),
    ])
    pts.value = ptRes.data.data
    myRequests.value = reqRes.data.data
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const sendRequest = async () => {
  sending.value = true
  try {
    await courseService.create({
      clientEmail: email,
      ptEmail: selected.value.email,
      message: message.value,
    })
    showSuccess('Gửi yêu cầu thành công, chờ PT duyệt')
    message.value = ''
    selected.value = null
    await load()
  } catch (e) {
    showError(e)
  } finally {
    sending.value = false
  }
}

onMounted(load)
</script>
