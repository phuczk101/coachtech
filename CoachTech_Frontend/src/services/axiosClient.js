import axios from "axios";

const axiosClient = axios.create({
  baseURL: "http://localhost:8080/api",
  headers: {
    "Content-Type": "application/json",
  },
});

// Gắn JWT vào mọi request nếu đã đăng nhập
axiosClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Xử lý lỗi xác thực / phân quyền tập trung
axiosClient.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error.response?.status;
    const message = error.response?.data?.message;

    // 401: chưa đăng nhập / token hết hạn -> xóa phiên và về trang đăng nhập
    if (status === 401) {
      localStorage.removeItem("token");
      localStorage.removeItem("user");
      if (window.location.pathname !== "/login") {
        window.location.href = "/login";
      }
    }

    // 403: đã đăng nhập nhưng không đủ quyền -> hiển thị thông báo (App.vue lắng nghe)
    if (status === 403) {
      window.dispatchEvent(
        new CustomEvent("api-forbidden", {
          detail: message || "Bạn không có quyền thực hiện chức năng này.",
        })
      );
    }

    return Promise.reject(error);
  }
);

export default axiosClient;
