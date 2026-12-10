import axiosClient from "./axiosClient";

export const userService = {
  getProfile(email) {
    return axiosClient.get("/users/me", { params: { email } });
  },
  updateProfile(email, data) {
    return axiosClient.put("/users/me", data, { params: { email } });
  },
  changePassword(email, data) {
    return axiosClient.post("/users/change-password", data, { params: { email } });
  },
};
