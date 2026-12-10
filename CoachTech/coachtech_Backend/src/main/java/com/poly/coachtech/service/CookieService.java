// package com.poly.coachtech.service;

// import jakarta.servlet.http.Cookie;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;

// /**
//  * Service tiện ích quản lý HTTP Cookies (đọc, thêm, xóa cookie thường và HttpOnly cookie).
//  */
// public interface CookieService {

//     /**
//      * Lấy đối tượng {@link Cookie} theo tên từ request hiện tại.
//      */
//     Cookie get(String name);

//     /**
//      * Lấy đối tượng {@link Cookie} theo tên từ {@link HttpServletRequest} chỉ định.
//      */
//     Cookie get(HttpServletRequest request, String name);

//     /**
//      * Lấy giá trị chuỗi của cookie theo tên từ request hiện tại.
//      */
//     String getValue(String name);

//     /**
//      * Lấy giá trị chuỗi của cookie theo tên từ {@link HttpServletRequest} chỉ định.
//      */
//     String getValue(HttpServletRequest request, String name);

//     /**
//      * Tạo và gửi cookie thường về client qua response hiện tại.
//      */
//     Cookie add(String name, String value, int maxAgeSeconds);

//     /**
//      * Tạo và gửi cookie thường về client qua {@link HttpServletResponse} chỉ định.
//      */
//     Cookie add(HttpServletResponse response, String name, String value, int maxAgeSeconds);

//     /**
//      * Tạo và gửi HttpOnly cookie (mặc định SameSite=Lax, secure=false cho môi trường dev) qua response hiện tại.
//      */
//     void addHttpOnly(String name, String value, long maxAgeSeconds);

//     /**
//      * Tạo và gửi HttpOnly cookie với cấu hình đầy đủ về bảo mật.
//      */
//     void addHttpOnly(
//             HttpServletResponse response,
//             String name,
//             String value,
//             long maxAgeSeconds,
//             boolean secure,
//             String sameSite
//     );

//     /**
//      * Xóa cookie theo tên trên response hiện tại.
//      */
//     void remove(String name);

//     /**
//      * Xóa cookie theo tên trên {@link HttpServletResponse} chỉ định.
//      */
//     void remove(HttpServletResponse response, String name);

//     /**
//      * Xóa HttpOnly cookie theo tên trên response hiện tại.
//      */
//     void removeHttpOnly(String name);

//     /**
//      * Xóa HttpOnly cookie theo tên với cấu hình secure và sameSite khớp lúc tạo.
//      */
//     void removeHttpOnly(HttpServletResponse response, String name, boolean secure, String sameSite);
// }
