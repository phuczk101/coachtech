import axiosClient from "./axiosClient";

export const authService = {
  register(data) {
    return axiosClient.post("/auth/register", data);
  },
  login(data) {
    return axiosClient.post("/auth/login", data);
  },
  forgotPassword(data) {
    return axiosClient.post("/auth/forgot-password", data);
  },
  resetPassword(data) {
    return axiosClient.post("/auth/reset-password", data);
  },
  logout() {
    return axiosClient.post("/auth/logout");
  },
};
