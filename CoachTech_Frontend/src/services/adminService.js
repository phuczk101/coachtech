import axiosClient from "./axiosClient";

/**
 * Gom toàn bộ API dành cho Admin (UC-19, UC-20, UC-21).
 * baseURL của axiosClient là http://localhost:8080/api
 */
export const adminService = {
  // ================= UC-19: Kho bài tập =================
  getExercises(params = {}) {
    return axiosClient.get("/exercises", { params });
  },
  getExercise(id) {
    return axiosClient.get(`/exercises/${id}`);
  },
  createExercise(data) {
    return axiosClient.post("/exercises", data);
  },
  updateExercise(id, data) {
    return axiosClient.put(`/exercises/${id}`, data);
  },
  deleteExercise(id) {
    return axiosClient.delete(`/exercises/${id}`);
  },

  // ================= UC-20: Quản lý người dùng =================
  getUsers(params = {}) {
    return axiosClient.get("/admin/users", { params });
  },
  getUser(email) {
    return axiosClient.get(`/admin/users/${email}`);
  },
  createPt(data) {
    return axiosClient.post("/admin/users/pt", data);
  },
  updateUser(email, data) {
    return axiosClient.put(`/admin/users/${email}`, data);
  },
  updateUserStatus(email, status) {
    return axiosClient.patch(`/admin/users/${email}/status`, { status });
  },
  deleteUser(email) {
    return axiosClient.delete(`/admin/users/${email}`);
  },

  // ================= UC-21: Thống kê truy cập =================
  getStatistics(range) {
    return axiosClient.get("/admin/statistics", { params: { range } });
  },
  getStatisticsSummary() {
    return axiosClient.get("/admin/statistics/summary");
  },
};
