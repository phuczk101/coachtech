import axiosClient from "./axiosClient";

/**
 * UC-11 (client gửi yêu cầu) & UC-14 (PT duyệt / từ chối).
 */
export const courseService = {
  getPts() {
    return axiosClient.get("/pts");
  },
  create(data) {
    return axiosClient.post("/course-requests", data);
  },
  getByClient(email) {
    return axiosClient.get(`/course-requests/client/${email}`);
  },
  getByPt(email, status) {
    return axiosClient.get(`/course-requests/pt/${email}`, {
      params: status ? { status } : {},
    });
  },
  updateStatus(id, status) {
    return axiosClient.patch(`/course-requests/${id}/status`, { status });
  },
};
