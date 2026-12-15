<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Lịch dinh dưỡng</h4>
      <span class="badge bg-secondary">{{ email }}</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <!-- Tạo kế hoạch cá nhân (UC-10) -->
    <div class="card mb-4">
      <div class="card-header fw-bold small">Tạo kế hoạch dinh dưỡng cá nhân</div>
      <div class="card-body">
        <form @submit.prevent="createPlan" class="row g-2">
          <div class="col-md-4">
            <label class="form-label small">Tiêu đề *</label>
            <input v-model="newPlan.title" class="form-control form-control-sm" />
          </div>
          <div class="col-md-4">
            <label class="form-label small">Mô tả</label>
            <input v-model="newPlan.description" class="form-control form-control-sm" />
          </div>
          <div class="col-md-2">
            <label class="form-label small">Từ ngày</label>
            <input v-model="newPlan.startDate" type="date" class="form-control form-control-sm" />
          </div>
          <div class="col-md-2">
            <label class="form-label small">Đến ngày</label>
            <input v-model="newPlan.endDate" type="date" class="form-control form-control-sm" />
          </div>
          <div class="col-md-6">
            <label class="form-label small">Cột bảng (JSON array) *</label>
            <input v-model="newPlan.gridSchema" class="form-control form-control-sm" />
          </div>
          <div class="col-md-6">
            <label class="form-label small">Dòng dữ liệu (JSON array object) *</label>
            <textarea v-model="newPlan.gridRows" class="form-control form-control-sm" rows="2"></textarea>
          </div>
          <div v-if="role === 'PT'" class="col-md-6">
            <label class="form-label small">Giao cho học viên</label>
            <select v-model="newPlan.ownerClientEmail" class="form-select form-select-sm">
              <option value="">-- Kế hoạch của tôi --</option>
              <option v-for="s in students" :key="s.id" :value="s.clientEmail">
                {{ s.clientFullName }} ({{ s.clientEmail }})
              </option>
            </select>
          </div>
          <div class="col-12 mt-2">
            <button class="btn btn-primary btn-sm" :disabled="saving">{{ saving ? 'Đang tạo...' : '+ Tạo kế hoạch' }}</button>
          </div>
        </form>
      </div>
    </div>

    <div v-if="loading" class="text-center text-muted py-4">Đang tải kế hoạch dinh dưỡng...</div>
    <div v-else-if="plans.length === 0" class="alert alert-light border text-center text-muted">Chưa có kế hoạch dinh dưỡng nào.</div>

    <!-- Danh sách kế hoạch -->
    <div v-for="plan in plans" :key="plan.id" class="card mb-4">
      <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-2">
        <div>
          <span class="fw-bold">{{ plan.title }}</span>
          <span class="badge ms-2" :class="isAssigned(plan) ? 'bg-warning text-dark' : 'bg-primary'">
            {{ isAssigned(plan) ? 'PT giao (chỉ xem)' : 'Cá nhân' }}
          </span>
          <div class="small text-muted">
            Tạo bởi: {{ plan.createdByEmail }} · Chủ kế hoạch: {{ plan.ownerClientEmail }}
          </div>
        </div>
        <button v-if="isCreator(plan)" class="btn btn-outline-danger btn-sm" @click="deletePlan(plan)">Xóa kế hoạch</button>
      </div>
      <div class="card-body">
        <p v-if="plan.description" class="small text-muted">{{ plan.description }}</p>

        <div class="table-responsive">
          <table class="table table-bordered table-sm align-middle mb-2">
            <thead class="table-light">
              <tr>
                <th v-for="col in parseJson(plan.gridSchema, [])" :key="col">{{ col }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="parseJson(plan.gridRows, []).length === 0">
                <td class="text-center text-muted py-3">Bảng trống.</td>
              </tr>
              <tr v-for="(row, i) in parseJson(plan.gridRows, [])" :key="i">
                <td v-for="col in parseJson(plan.gridSchema, [])" :key="col">{{ row[col] ?? '' }}</td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- Feedback PT (UC-18) -->
        <div class="mt-2">
          <label class="form-label small fw-bold mb-1">Feedback của PT</label>
          <div v-if="isCreator(plan)" class="input-group input-group-sm">
            <input v-model="plan.ptFeedback" class="form-control" placeholder="Nhận xét cho học viên..." />
            <button class="btn btn-outline-success" @click="saveFeedback(plan)">Gửi</button>
          </div>
          <div v-else class="small text-muted border rounded p-2 bg-light">
            {{ plan.ptFeedback || 'PT chưa gửi nhận xét.' }}
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { nutritionService } from '@/services/nutritionService'
import { ptClientService } from '@/services/ptClientService'
import { currentEmail, currentRole } from '@/services/session'

const email = currentEmail()
const role = currentRole()
const students = ref([])
const plans = ref([])
const loading = ref(false)
const saving = ref(false)
const error = ref('')
const success = ref('')

const newPlan = reactive({
  title: '',
  description: '',
  startDate: '',
  endDate: '',
  ownerClientEmail: '',
  gridSchema: '["Bữa ăn","Thực phẩm","Calo (kcal)","Protein (g)"]',
  gridRows: '[{"Bữa ăn":"Sáng","Thực phẩm":"Yến mạch + trứng","Calo (kcal)":450,"Protein (g)":24}]',
})

const isCreator = (plan) => plan.createdByEmail === email
const isAssigned = (plan) => plan.createdByEmail !== plan.ownerClientEmail

const parseJson = (value, fallback) => {
  try {
    return value ? JSON.parse(value) : fallback
  } catch {
    return fallback
  }
}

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
    // Kế hoạch của tôi (owner) + kế hoạch tôi đã tạo/giao cho học viên (creator)
    const calls = [nutritionService.getByOwner(email)]
    if (role === 'PT') calls.push(nutritionService.getByCreator(email))

    const results = await Promise.all(calls)
    const merged = new Map()
    results.forEach((r) => r.data.data.forEach((p) => merged.set(p.id, p)))
    plans.value = [...merged.values()]
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const createPlan = async () => {
  saving.value = true
  try {
    await nutritionService.create({
      ...newPlan,
      createdByEmail: email,
      ownerClientEmail: newPlan.ownerClientEmail || email,
    })
    showSuccess('Tạo kế hoạch dinh dưỡng thành công')
    newPlan.title = ''
    newPlan.description = ''
    await load()
  } catch (e) {
    showError(e)
  } finally {
    saving.value = false
  }
}

const deletePlan = async (plan) => {
  if (!window.confirm(`Xóa kế hoạch "${plan.title}"?`)) return
  try {
    await nutritionService.remove(plan.id)
    showSuccess('Đã xóa kế hoạch')
    await load()
  } catch (e) {
    showError(e)
  }
}

const saveFeedback = async (plan) => {
  try {
    await nutritionService.sendFeedback(plan.id, plan.ptFeedback)
    showSuccess('Đã gửi feedback')
  } catch (e) {
    showError(e)
  }
}

onMounted(async () => {
  if (role === 'PT') {
    try {
      const res = await ptClientService.getByPt(email)
      students.value = res.data.data
    } catch {
      // Không chặn trang nếu chưa tải được học viên
    }
  }
  load()
})
</script>
