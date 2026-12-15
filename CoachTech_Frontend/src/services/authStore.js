import { computed, ref } from 'vue'

/**
 * Trạng thái xác thực dùng chung toàn app (đơn giản, không cần Pinia).
 * Vai trò hiển thị lấy từ tài khoản đăng nhập thật (UC-02), không còn chuyển vai trò demo.
 */
const storedUser = localStorage.getItem('user')

export const authUser = ref(storedUser ? JSON.parse(storedUser) : null)

/** Role hiện tại: lấy từ người dùng đã đăng nhập, chưa đăng nhập là GUEST. */
export const currentRole = computed(() => authUser.value?.role || 'GUEST')

/** Lưu thông tin đăng nhập (token đã lưu riêng khi gọi API). */
export function setAuthUser(user) {
  authUser.value = user
  if (user) {
    localStorage.setItem('user', JSON.stringify(user))
  }
}

/** UC-06: xóa sạch phiên đăng nhập. */
export function clearAuth() {
  authUser.value = null
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  localStorage.removeItem('coachtech_demo_role')
}

/** Email của người dùng đang đăng nhập (rỗng nếu chưa đăng nhập). */
export function currentEmail() {
  return authUser.value?.email || ''
}
