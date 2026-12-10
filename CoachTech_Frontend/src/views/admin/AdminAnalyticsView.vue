<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-21: Thống kê lượt truy cập (Admin)</h4>
      <button class="btn btn-outline-secondary btn-sm" @click="load" :disabled="loading">↻ Tải lại</button>
    </div>

    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>

    <!-- Tổng quan nhanh -->
    <div class="row g-3 mb-4" v-if="summary">
      <div class="col-md-3" v-for="s in summaryCards" :key="s.label">
        <div class="card text-white shadow-sm" :class="s.bg">
          <div class="card-body py-3">
            <p class="mb-1 small opacity-75">{{ s.label }}</p>
            <h4 class="mb-0 fw-bold">{{ s.value }}</h4>
          </div>
        </div>
      </div>
    </div>

    <div class="card">
      <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-2">
        <span class="fw-bold small">Báo cáo lưu lượng truy cập</span>
        <div class="btn-group btn-group-sm">
          <button
            v-for="p in periods"
            :key="p.value"
            class="btn"
            :class="period === p.value ? 'btn-primary' : 'btn-outline-primary'"
            @click="period = p.value"
          >
            Theo {{ p.label }}
          </button>
        </div>
      </div>

      <div class="card-body">
        <div v-if="loading" class="text-center text-muted py-4">Đang tải dữ liệu...</div>

        <template v-else-if="data">
          <div class="d-flex gap-4 mb-3 small">
            <span>Tổng lượt: <b>{{ data.total }}</b></span>
            <span>Đăng nhập: <b class="text-success">{{ data.loggedInCount }}</b></span>
            <span>Khách: <b class="text-secondary">{{ data.guestCount }}</b></span>
          </div>

          <!-- Biểu đồ cột đơn giản bằng CSS -->
          <div class="border bg-light rounded p-3 mb-3" style="max-height: 260px; overflow-y: auto;">
            <div v-for="item in data.items" :key="item.label" class="d-flex align-items-center mb-1">
              <span class="small text-muted me-2" style="width: 56px;">{{ item.label }}</span>
              <div class="progress flex-grow-1" style="height: 14px;">
                <div class="progress-bar bg-primary" :style="{ width: barWidth(item.count) }"></div>
              </div>
              <span class="small ms-2" style="width: 40px;">{{ item.count }}</span>
            </div>
          </div>

          <!-- Bảng chi tiết -->
          <table class="table table-bordered table-sm mb-0">
            <thead class="table-light">
              <tr>
                <th>Mốc thời gian ({{ periodLabel }})</th>
                <th>Tổng lượt truy cập</th>
                <th>Người dùng đăng nhập</th>
                <th>Khách (Guest)</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in data.items" :key="item.label">
                <td>{{ item.label }}</td>
                <td>{{ item.count }}</td>
                <td>{{ item.loggedInCount }}</td>
                <td>{{ item.guestCount }}</td>
              </tr>
            </tbody>
          </table>
        </template>

        <div v-else class="text-center text-muted py-4">Chưa có dữ liệu thống kê.</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref, watch } from 'vue'
import { adminService } from '@/services/adminService'

const periods = [
  { label: 'Ngày', value: 'day' },
  { label: 'Tuần', value: 'week' },
  { label: 'Tháng', value: 'month' },
  { label: 'Năm', value: 'year' },
]

const period = ref('day')
const data = ref(null)
const summary = ref(null)
const loading = ref(false)
const error = ref('')

const periodLabel = computed(
  () => periods.find((p) => p.value === period.value)?.label ?? ''
)

const maxCount = computed(() =>
  Math.max(1, ...((data.value?.items ?? []).map((i) => i.count)))
)
const barWidth = (count) => `${Math.round((count / maxCount.value) * 100)}%`

const summaryCards = computed(() => {
  if (!summary.value) return []
  return [
    { label: 'Hôm nay', value: summary.value.today, bg: 'bg-primary' },
    { label: 'Tuần này', value: summary.value.week, bg: 'bg-success' },
    { label: 'Tháng này', value: summary.value.month, bg: 'bg-info' },
    { label: 'Năm nay', value: summary.value.year, bg: 'bg-warning text-dark' },
  ]
})

const load = async () => {
  loading.value = true
  error.value = ''
  try {
    const res = await adminService.getStatistics(period.value)
    data.value = res.data.data
  } catch (e) {
    error.value = e.response?.data?.message || e.message || 'Không tải được thống kê'
    data.value = null
  } finally {
    loading.value = false
  }
}

const loadSummary = async () => {
  try {
    const res = await adminService.getStatisticsSummary()
    summary.value = res.data.data
  } catch (e) {
    // Không chặn trang nếu tổng quan lỗi
  }
}

watch(period, load)

onMounted(() => {
  load()
  loadSummary()
})
</script>
