import axiosClient from "./axiosClient";

/**
 * UC-10/12/17/18: Kế hoạch dinh dưỡng.
 * Backend lấy người thao tác từ JWT nên không cần truyền actorEmail.
 */
export const nutritionService = {
  getByOwner(email) {
    return axiosClient.get(`/nutrition-plans/owner/${email}`);
  },
  getByCreator(email) {
    return axiosClient.get(`/nutrition-plans/creator/${email}`);
  },
  getById(id) {
    return axiosClient.get(`/nutrition-plans/${id}`);
  },
  create(data) {
    return axiosClient.post("/nutrition-plans", data);
  },
  update(id, data) {
    return axiosClient.put(`/nutrition-plans/${id}`, data);
  },
  remove(id) {
    return axiosClient.delete(`/nutrition-plans/${id}`);
  },
  sendFeedback(id, ptFeedback) {
    return axiosClient.patch(`/nutrition-plans/${id}/feedback`, { ptFeedback });
  },
};
