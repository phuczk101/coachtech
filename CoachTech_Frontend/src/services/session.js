/**
 * Tương thích ngược: chuyển tiếp sang authStore.
 * Các view cũ đang import getUser/currentEmail/currentRole từ file này.
 */
import { authUser, currentEmail as storeCurrentEmail, currentRole as storeCurrentRole } from './authStore'

export function getUser() {
  return authUser.value
}

export function currentEmail() {
  return storeCurrentEmail()
}

export function currentRole() {
  return storeCurrentRole.value
}
