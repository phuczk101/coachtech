<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-20: Quản lý người dùng Client / PT (Admin)</h4>
      <button class="btn btn-outline-secondary btn-sm" @click="load" :disabled="loading">↻ Tải lại</button>
    </div>

    <!-- Thông báo -->
    <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
    <div v-if="success" class="alert alert-success py-2">{{ success }}</div>

    <div class="row g-4 mb-4">
      <!-- Form tạo tài khoản PT -->
      <div class="col-lg-6">
        <div class="card h-100">
          <div class="card-header fw-bold small">Tạo tài khoản PT mới</div>
          <div class="card-body">
            <form @submit.prevent="createPt" class="row g-2">
              <div class="col-md-6">
                <label class="form-label small">Email *</label>
                <input v-model="ptForm.email" type="email" class="form-control form-control-sm" />
              </div>
              <div class="col-md-6">
                <label class="form-label small">Mật khẩu *</label>
                <input v-model="ptForm.password" type="password" class="form-control form-control-sm" />
              </div>
              <div class="col-md-6">
                <label class="form-label small">Họ và tên *</label>
                <input v-model="ptForm.fullName" class="form-control form-control-sm" />
              </div>
              <div class="col-md-6">
                <label class="form-label small">Số điện thoại</label>
                <input v-model="ptForm.phone" class="form-control form-control-sm" />
              </div>
              <div class="col-12 mt-2">
                <button type="submit" class="btn btn-success btn-sm" :disabled="creating">
                  {{ creating ? 'Đang tạo...' : '+ Tạo tài khoản PT' }}
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>

      <!-- Form cập nhật người dùng -->
      <div class="col-lg-6">
        <div class="card h-100">
          <div class="card-header fw-bold small">
            {{ editForm.email ? `Cập nhật: ${editForm.email}` : 'Sửa thông tin (chọn "Sửa" ở bảng dưới)' }}
          </div>
          <div class="card-body">
            <form @submit.prevent="updateUser" class="row g-2">
              <div class="col-md-6">
                <label class="form-label small">Họ và tên</label>
                <input v-model="editForm.fullName" class="form-control form-control-sm" />
              </div>
              <div class="col-md-6">
                <label class="form-label small">Số điện thoại</label>
                <input v-model="editForm.phone" class="form-control form-control-sm" />
              </div>
              <div class="col-md-12">
                <label class="form-label small">URL Ảnh đại diện</label>
                <input v-model="editForm.avatarUrl" class="form-control form-control-sm" />
              </div>
              <div class="col-md-6">
                <label class="form-label small">Vai trò</label>
                <select v-model="editForm.role" class="form-select form-select-sm">
                  <option value="CLIENT">CLIENT</option>
                  <option value="PT">PT</option>
                  <option value="ADMIN">ADMIN</option>
                </select>
              </div>
              <div class="col-md-6">
                <label class="form-label small">Trạng thái</label>
                <select v-model="editForm.status" class="form-select form-select-sm">
                  <option value="ACTIVE">ACTIVE (hoạt động)</option>
                  <option value="LOCKED">LOCKED (bị khóa)</option>
                </select>
              </div>
              <div class="col-12 mt-2 d-flex gap-2">
                <button type="submit" class="btn btn-primary btn-sm" :disabled="updating || !editForm.email">
                  {{ updating ? 'Đang lưu...' : 'Lưu thay đổi' }}
                </button>
                <button type="button" class="btn btn-outline-secondary btn-sm" @click="clearEdit">Làm trống</button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>

    <!-- Bộ lọc + Danh sách -->
    <div class="card">
      <div class="card-header">
        <div class="row g-2 align-items-center">
          <div class="col-md-4">
            <input v-model="filters.keyword" class="form-control form-control-sm"
                   placeholder="Tìm theo email / họ tên..." @keyup.enter="load" />
          </div>
          <div class="col-md-3">
            <select v-model="filters.role" class="form-select form-select-sm">
              <option value="">-- Tất cả vai trò --</option>
              <option value="CLIENT">CLIENT</option>
              <option value="PT">PT</option>
              <option value="ADMIN">ADMIN</option>
            </select>
          </div>
          <div class="col-md-3">
            <select v-model="filters.status" class="form-select form-select-sm">
              <option value="">-- Tất cả trạng thái --</option>
              <option value="ACTIVE">ACTIVE</option>
              <option value="LOCKED">LOCKED</option>
            </select>
          </div>
          <div class="col-md-2">
            <button class="btn btn-outline-primary btn-sm w-100" @click="load">Lọc</button>
          </div>
        </div>
      </div>
      <div class="table-responsive">
        <table class="table table-sm table-hover mb-0 align-middle">
          <thead class="table-light">
            <tr>
              <th>Email</th>
              <th>Họ và tên</th>
              <th>Điện thoại</th>
              <th>Vai trò</th>
              <th>Trạng thái</th>
              <th class="text-end" style="width: 250px;">Thao tác</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="6" class="text-center text-muted py-3">Đang tải...</td>
            </tr>
            <tr v-else-if="users.length === 0">
              <td colspan="6" class="text-center text-muted py-3">Không có người dùng nào.</td>
            </tr>
            <tr v-for="item in users" :key="item.email">
              <td>{{ item.email }}</td>
              <td>{{ item.fullName }}</td>
              <td>{{ item.phone }}</td>
              <td>
                <span class="badge"
                      :class="item.role === 'ADMIN' ? 'bg-danger' : item.role === 'PT' ? 'bg-success' : 'bg-primary'">
                  {{ item.role }}
                </span>
              </td>
              <td>
                <span class="badge" :class="item.status === 'ACTIVE' ? 'bg-success' : 'bg-secondary'">
                  {{ item.status }}
                </span>
              </td>
              <td class="text-end">
                <button class="btn btn-warning btn-sm me-1" @click="edit(item)">Sửa</button>
                <button class="btn btn-sm me-1"
                        :class="item.status === 'ACTIVE' ? 'btn-outline-dark' : 'btn-outline-success'"
                        @click="toggleLock(item)">
                  {{ item.status === 'ACTIVE' ? 'Khóa' : 'Mở khóa' }}
                </button>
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

const users = ref([])
const loading = ref(false)
const creating = ref(false)
const updating = ref(false)
const error = ref('')
const success = ref('')

const filters = reactive({ keyword: '', role: '', status: '' })
const ptForm = reactive({ email: '', password: '', fullName: '', phone: '' })
const editForm = reactive({ email: '', fullName: '', phone: '', avatarUrl: '', role: 'CLIENT', status: 'ACTIVE' })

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
    const params = {}
    if (filters.keyword) params.keyword = filters.keyword
    if (filters.role) params.role = filters.role
    if (filters.status) params.status = filters.status

    const res = await adminService.getUsers(params)
    users.value = res.data.data
  } catch (e) {
    showError(e)
  } finally {
    loading.value = false
  }
}

const createPt = async () => {
  creating.value = true
  try {
    const res = await adminService.createPt({ ...ptForm })
    showSuccess(res.data.message || 'Tạo tài khoản PT thành công')
    Object.assign(ptForm, { email: '', password: '', fullName: '', phone: '' })
    await load()
  } catch (e) {
    showError(e)
  } finally {
    creating.value = false
  }
}

const edit = (item) => {
  Object.assign(editForm, {
    email: item.email,
    fullName: item.fullName ?? '',
    phone: item.phone ?? '',
    avatarUrl: item.avatarUrl ?? '',
    role: item.role ?? 'CLIENT',
    status: item.status ?? 'ACTIVE',
  })
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const updateUser = async () => {
  updating.value = true
  try {
    const res = await adminService.updateUser(editForm.email, {
      fullName: editForm.fullName,
      phone: editForm.phone,
      avatarUrl: editForm.avatarUrl,
      role: editForm.role,
      status: editForm.status,
    })
    showSuccess(res.data.message || 'Cập nhật thành công')
    await load()
  } catch (e) {
    showError(e)
  } finally {
    updating.value = false
  }
}

const toggleLock = async (item) => {
  const newStatus = item.status === 'ACTIVE' ? 'LOCKED' : 'ACTIVE'
  try {
    const res = await adminService.updateUserStatus(item.email, newStatus)
    // Cập nhật ngay trên giao diện mà không cần tải lại
    item.status = res.data.data.status
    showSuccess(`${newStatus === 'LOCKED' ? 'Đã khóa' : 'Đã mở khóa'} tài khoản ${item.email}`)
  } catch (e) {
    showError(e)
  }
}

const remove = async (item) => {
  if (!window.confirm(`Xóa tài khoản "${item.email}"?`)) return
  try {
    await adminService.deleteUser(item.email)
    showSuccess('Xóa tài khoản thành công')
    if (editForm.email === item.email) clearEdit()
    await load()
  } catch (e) {
    showError(e)
  }
}

const clearEdit = () => {
  Object.assign(editForm, { email: '', fullName: '', phone: '', avatarUrl: '', role: 'CLIENT', status: 'ACTIVE' })
}

onMounted(load)
</script>
