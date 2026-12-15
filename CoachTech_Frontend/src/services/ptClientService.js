import axiosClient from "./axiosClient";

/**
 * UC-15: PT quản lý học viên.
 */
export const ptClientService = {
  getByPt(ptEmail) {
    return axiosClient.get("/pt-clients", { params: { ptEmail } });
  },
  getByClient(email) {
    return axiosClient.get(`/pt-clients/client/${email}`);
  },
  getById(id) {
    return axiosClient.get(`/pt-clients/${id}`);
  },
  update(id, data) {
    return axiosClient.put(`/pt-clients/${id}`, data);
  },
  remove(id) {
    return axiosClient.delete(`/pt-clients/${id}`);
  },
};
