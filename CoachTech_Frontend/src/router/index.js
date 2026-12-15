import { createRouter, createWebHistory } from 'vue-router'
import { currentRole } from '@/services/authStore'

const routes = [
  // ============================================================
  // PUBLIC / GUEST — Khách vãng lai (chưa đăng nhập)
  // Layout: GuestLayout
  // ============================================================
  {
    path: '/',
    name: 'Landing',
    component: () => import('@/views/LandingView.vue'),
    meta: { layout: 'GuestLayout', role: 'GUEST' },
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/LoginView.vue'),
    meta: { layout: 'GuestLayout', role: 'GUEST' },
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/auth/RegisterView.vue'),
    meta: { layout: 'GuestLayout', role: 'GUEST' },
  },
  {
    path: '/forgot-password',
    name: 'ForgotPassword',
    component: () => import('@/views/auth/ForgotPasswordView.vue'),
    meta: { layout: 'GuestLayout', role: 'GUEST' },
  },
  {
    path: '/exercises',
    name: 'ExerciseLibrary',
    component: () => import('@/views/client/ExerciseLibraryView.vue'),
    meta: { layout: 'GuestLayout', role: 'GUEST' },
  },

  // ============================================================
  // CLIENT — Học viên
  // Layout: ClientLayout
  // ============================================================
  {
    path: '/client/dashboard',
    name: 'ClientDashboard',
    component: () => import('@/views/client/ClientDashboardView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },
  {
    path: '/client/exercises',
    name: 'ClientExercises',
    component: () => import('@/views/client/ExerciseLibraryView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },
  {
    path: '/client/workouts',
    name: 'ClientWorkouts',
    component: () => import('@/views/client/WorkoutPlanView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },
  {
    path: '/client/nutrition',
    name: 'ClientNutrition',
    component: () => import('@/views/client/NutritionPlanView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },
  {
    path: '/client/find-pt',
    name: 'ClientFindPt',
    component: () => import('@/views/client/FindPtView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },
  {
    path: '/client/profile',
    name: 'ClientProfile',
    component: () => import('@/views/auth/ProfileView.vue'),
    meta: { layout: 'ClientLayout', role: 'CLIENT' },
  },

  // ============================================================
  // PT — Huấn luyện viên (kể cả chức năng cá nhân như Client)
  // Layout: PTLayout
  // ============================================================
  {
    path: '/pt/dashboard',
    name: 'PTDashboard',
    component: () => import('@/views/pt/PTDashboardView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/exercises',
    name: 'PTExercises',
    component: () => import('@/views/client/ExerciseLibraryView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/workouts',
    name: 'PTWorkouts',
    component: () => import('@/views/client/WorkoutPlanView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/nutrition',
    name: 'PTNutrition',
    component: () => import('@/views/client/NutritionPlanView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/requests',
    name: 'PTRequests',
    component: () => import('@/views/pt/CourseRequestsView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/students',
    name: 'PTStudents',
    component: () => import('@/views/pt/StudentManageView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },
  {
    path: '/pt/profile',
    name: 'PTProfile',
    component: () => import('@/views/auth/ProfileView.vue'),
    meta: { layout: 'PTLayout', role: 'PT' },
  },

  // ============================================================
  // ADMIN — Quản trị viên
  // Layout: AdminLayout
  // ============================================================
  {
    path: '/admin/dashboard',
    name: 'AdminDashboard',
    component: () => import('@/views/admin/AdminDashboardView.vue'),
    meta: { layout: 'AdminLayout', role: 'ADMIN' },
  },
  {
    path: '/admin/exercises',
    name: 'AdminExercises',
    component: () => import('@/views/admin/AdminExerciseView.vue'),
    meta: { layout: 'AdminLayout', role: 'ADMIN' },
  },
  {
    path: '/admin/users',
    name: 'AdminUsers',
    component: () => import('@/views/admin/AdminUserView.vue'),
    meta: { layout: 'AdminLayout', role: 'ADMIN' },
  },
  {
    path: '/admin/analytics',
    name: 'AdminAnalytics',
    component: () => import('@/views/admin/AdminAnalyticsView.vue'),
    meta: { layout: 'AdminLayout', role: 'ADMIN' },
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

// Default route theo role khi vào "/" (nếu chưa phải GUEST)
const defaultPathByRole = {
  GUEST: '/',
  CLIENT: '/client/dashboard',
  PT: '/pt/dashboard',
  ADMIN: '/admin/dashboard',
}

/**
 * Route guard: kiểm tra meta.role của trang với vai trò hiện tại.
 * - Chưa đăng nhập mà vào trang cần quyền -> về /login
 * - Sai vai trò -> về trang mặc định của vai trò đó
 * (Đây là lớp UX; lớp bảo vệ thật là Spring Security ở backend.)
 */
router.beforeEach((to) => {
  const required = to.meta?.role
  const role = currentRole.value

  if (!required || required === 'GUEST') return true

  if (role === 'GUEST') {
    return { path: '/login', query: { redirect: to.fullPath } }
  }
  if (role !== required) {
    return defaultPathByRole[role] || '/'
  }
  return true
})

export default router
export { defaultPathByRole }
