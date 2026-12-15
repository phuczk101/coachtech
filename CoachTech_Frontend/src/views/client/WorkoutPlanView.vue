<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">Lịch tập luyện</h4>
      <span class="badge bg-secondary">{{ email }}</span>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <!-- Tạo lịch cá nhân (UC-09) -->
    <div class="card mb-4">
      <div class="card-header fw-bold small">Tạo lịch tập cá nhân mới</div>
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
          <div v-if="role === 'PT'" class="col-md-4">
            <label class="form-label small">Giao cho học viên</label>
            <select v-model="newPlan.ownerClientEmail" class="form-select form-select-sm">
              <option value="">-- Lịch của tôi --</option>
              <option v-for="s in students" :key="s.id" :value="s.clientEmail">
                {{ s.clientFullName }} ({{ s.clientEmail }})
              </option>
            </select>
          </div>
          <div class="col-12 mt-2">
            <button class="btn btn-primary btn-sm" :disabled="saving">{{ saving ? 'Đang tạo...' : '+ Tạo lịch' }}</button>
          </div>
        </form>
      </div>
    </div>

    <div v-if="loading" class="text-center text-muted py-4">Đang tải lịch tập...</div>
    <div v-else-if="plans.length === 0" class="alert alert-light border text-center text-muted">Chưa có lịch tập nào.</div>

    <!-- Danh sách lịch -->
    <div v-for="plan in plans" :key="plan.id" class="card mb-4">
      <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-2">
        <div>
          <span class="fw-bold">{{ plan.title }}</span>
          <span class="badge ms-2" :class="isAssigned(plan) ? 'bg-warning text-dark' : 'bg-primary'">
            {{ isAssigned(plan) ? 'PT giao (chỉ xem + tiến độ)' : 'Cá nhân' }}
          </span>
          <div class="small text-muted">
            Tạo bởi: {{ plan.createdByEmail }} · Chủ lịch: {{ plan.ownerClientEmail }}
            <span v-if="plan.startDate"> · {{ plan.startDate }} → {{ plan.endDate }}</span>
          </div>
        </div>
        <button v-if="isCreator(plan)" class="btn btn-outline-danger btn-sm" @click="deletePlan(plan)">Xóa lịch</button>
      </div>

      <div class="card-body p-2">
        <div class="table-responsive">
          <table class="table table-bordered table-sm align-middle mb-2">
            <thead class="table-light">
              <tr>
                <th>Ngày / Buổi</th>
                <th>Bài tập</th>
                <th style="width: 70px;">Sets</th>
                <th style="width: 80px;">Reps</th>
                <th style="width: 80px;">Nghỉ</th>
                <th style="width: 80px;">Xong</th>
                <th>Kết quả thực tế</th>
                <th>Ghi chú</th>
                <th>Feedback PT</th>
                <th v-if="isCreator(plan)" style="width: 60px;"></th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="!plan.items || plan.items.length === 0">
                <td :colspan="isCreator(plan) ? 10 : 9" class="text-center text-muted py-3">Chưa có bài tập nào.</td>
              </tr>
              <tr v-for="item in plan.items" :key="item.id">
                <td>
                  <input v-if="isCreator(plan)" v-model="item.dayLabel" class="form-control form-control-sm" />
                  <span v-else>{{ item.dayLabel }}</span>
                </td>
                <td>
                  <input v-if="isCreator(plan)" v-model="item.customExerciseName" class="form-control form-control-sm" />
                  <span v-else>{{ item.customExerciseName }}</span>
                </td>
                <td>
                  <input v-if="isCreator(plan)" v-model="item.sets" class="form-control form-control-sm" />
                  <span v-else>{{ item.sets }}</span>
                </td>
                <td>
                  <input v-if="isCreator(plan)" v-model="item.reps" class="form-control form-control-sm" />
                  <span v-else>{{ item.reps }}</span>
                </td>
                <td>
                  <input v-if="isCreator(plan)" v-model="item.restTime" class="form-control form-control-sm" />
                  <span v-else>{{ item.restTime }}</span>
                </td>
                <td class="text-center">
                  <input type="checkbox" class="form-check-input" :checked="item.isCompleted"
                         @change="toggleComplete(item, $event.target.checked)" />
                </td>
                <td>
                  <input v-model="item.actualResult" class="form-control form-control-sm"
                         placeholder="40kg x 10" @change="saveProgress(item)" />
                </td>
                <td>
                  <input v-model="item.clientNote" class="form-control form-control-sm"
                         placeholder="Ghi chú..." @change="saveProgress(item)" />
                </td>
                <td>
                  <input v-if="isCreator(plan)" v-model="item.ptFeedback" class="form-control form-control-sm"
                         @change="saveFeedback(item)" />
                  <span v-else class="small text-muted">{{ item.ptFeedback || '—' }}</span>
                </td>
                <td v-if="isCreator(plan)" class="text-center">
                  <button class="btn btn-sm text-danger p-0" @click="deleteItem(item)">✕</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- Thêm bài tập (chỉ người tạo lịch) -->
        <form v-if="isCreator(plan)" @submit.prevent="addItem(plan)" class="row g-2">
          <div class="col-md-2"><input v-model="newItem.dayLabel" class="form-control form-control-sm" placeholder="Thứ 2 - Push *" /></div>
          <div class="col-md-3"><input v-model="newItem.customExerciseName" class="form-control form-control-sm" placeholder="Tên bài tập *" /></div>
          <div class="col-md-1"><input v-model="newItem.sets" class="form-control form-control-sm" placeholder="Sets" /></div>
          <div class="col-md-1"><input v-model="newItem.reps" class="form-control form-control-sm" placeholder="Reps" /></div>
          <div class="col-md-1"><input v-model="newItem.restTime" class="form-control form-control-sm" placeholder="Nghỉ" /></div>
          <div class="col-md-2"><button class="btn btn-outline-primary btn-sm">+ Thêm bài</button></div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { workoutService } from '@/services/workoutService'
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

const newPlan = reactive({ title: '', description: '', startDate: '', endDate: '', ownerClientEmail: '' })
const newItem = reactive({ dayLabel: '', customExerciseName: '', sets: '', reps: '', restTime: '' })

const isCreator = (plan) => plan.createdByEmail === email
const isAssigned = (plan) => plan.createdByEmail !== plan.ownerClientEmail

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
    // Lịch của tôi (owner) + lịch tôi đã tạo/giao cho học viên (creator)
    const calls = [workoutService.getByOwner(email)]
    if (role === 'PT') calls.push(workoutService.getByCreator(email))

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
    await workoutService.create({
      ...newPlan,
      createdByEmail: email,
      ownerClientEmail: newPlan.ownerClientEmail || email,
    })
    showSuccess('Tạo lịch tập thành công')
    Object.assign(newPlan, { title: '', description: '', startDate: '', endDate: '', ownerClientEmail: '' })
    await load()
  } catch (e) {
    showError(e)
  } finally {
    saving.value = false
  }
}

const deletePlan = async (plan) => {
  if (!window.confirm(`Xóa lịch "${plan.title}"?`)) return
  try {
    await workoutService.remove(plan.id)
    showSuccess('Đã xóa lịch tập')
    await load()
  } catch (e) {
    showError(e)
  }
}

const addItem = async (plan) => {
  try {
    await workoutService.addItem(plan.id, { ...newItem })
    showSuccess('Thêm bài tập thành công')
    Object.assign(newItem, { dayLabel: '', customExerciseName: '', sets: '', reps: '', restTime: '' })
    await load()
  } catch (e) {
    showError(e)
  }
}

const deleteItem = async (item) => {
  if (!window.confirm('Xóa bài tập này?')) return
  try {
    await workoutService.removeItem(item.id)
    showSuccess('Đã xóa bài tập')
    await load()
  } catch (e) {
    showError(e)
  }
}

const toggleComplete = async (item, value) => {
  try {
    const res = await workoutService.updateProgress(item.id, { isCompleted: value })
    item.isCompleted = res.data.data.isCompleted
  } catch (e) {
    showError(e)
  }
}

const saveProgress = async (item) => {
  try {
    await workoutService.updateProgress(item.id, {
      actualResult: item.actualResult,
      clientNote: item.clientNote,
    })
    showSuccess('Đã lưu tiến độ')
  } catch (e) {
    showError(e)
  }
}

const saveFeedback = async (item) => {
  try {
    await workoutService.sendFeedback(item.id, item.ptFeedback)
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
