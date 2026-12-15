import axiosClient from "./axiosClient";

/**
 * UC-09/12/13/16/18: Lịch tập.
 * Backend lấy người thao tác từ JWT nên không cần truyền actorEmail.
 */
export const workoutService = {
  getByOwner(email) {
    return axiosClient.get(`/workout-plans/owner/${email}`);
  },
  getByCreator(email) {
    return axiosClient.get(`/workout-plans/creator/${email}`);
  },
  getById(id) {
    return axiosClient.get(`/workout-plans/${id}`);
  },
  create(data) {
    return axiosClient.post("/workout-plans", data);
  },
  update(id, data) {
    return axiosClient.put(`/workout-plans/${id}`, data);
  },
  remove(id) {
    return axiosClient.delete(`/workout-plans/${id}`);
  },
  addItem(planId, item) {
    return axiosClient.post(`/workout-plans/${planId}/items`, item);
  },
  updateItem(itemId, data) {
    return axiosClient.put(`/workout-plans/items/${itemId}`, data);
  },
  removeItem(itemId) {
    return axiosClient.delete(`/workout-plans/items/${itemId}`);
  },
  updateProgress(itemId, data) {
    return axiosClient.patch(`/workout-plans/items/${itemId}/progress`, data);
  },
  sendFeedback(itemId, ptFeedback) {
    return axiosClient.patch(`/workout-plans/items/${itemId}/feedback`, { ptFeedback });
  },
};
