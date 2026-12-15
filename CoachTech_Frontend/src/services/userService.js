import axiosClient from "./axiosClient";

/**
 * UC-04/05: hồ sơ & mật khẩu của chính người dùng đang đăng nhập.
 * Backend lấy email từ JWT nên không cần gửi email lên nữa.
 */
export const userService = {
  getProfile() {
    return axiosClient.get("/users/me");
  },
  updateProfile(data) {
    return axiosClient.put("/users/me", data);
  },
  changePassword(data) {
    return axiosClient.post("/users/change-password", data);
  },
};
