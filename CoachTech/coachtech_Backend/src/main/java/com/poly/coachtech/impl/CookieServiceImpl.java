// package com.poly.coachtech.impl;

// import com.poly.coachtech.service.CookieService;
// import jakarta.servlet.http.Cookie;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.ResponseCookie;
// import org.springframework.stereotype.Service;
// import org.springframework.web.context.request.RequestContextHolder;
// import org.springframework.web.context.request.ServletRequestAttributes;

// import java.util.Arrays;

// @Service
// public class CookieServiceImpl implements CookieService {

//     @Override
//     public Cookie get(String name) {
//         return get(currentRequest(), name);
//     }

//     @Override
//     public Cookie get(HttpServletRequest request, String name) {
//         if (request == null || name == null || name.isBlank()) {
//             return null;
//         }
//         Cookie[] cookies = request.getCookies();
//         if (cookies == null) {
//             return null;
//         }
//         return Arrays.stream(cookies)
//                 .filter(cookie -> name.equals(cookie.getName()))
//                 .findFirst()
//                 .orElse(null);
//     }

//     @Override
//     public String getValue(String name) {
//         return getValue(currentRequest(), name);
//     }

//     @Override
//     public String getValue(HttpServletRequest request, String name) {
//         Cookie cookie = get(request, name);
//         return cookie != null ? cookie.getValue() : null;
//     }

//     @Override
//     public Cookie add(String name, String value, int maxAgeSeconds) {
//         return add(currentResponse(), name, value, maxAgeSeconds);
//     }

//     @Override
//     public Cookie add(HttpServletResponse response, String name, String value, int maxAgeSeconds) {
//         Cookie cookie = new Cookie(name, value);
//         cookie.setPath("/");
//         cookie.setMaxAge(maxAgeSeconds);
//         response.addCookie(cookie);
//         return cookie;
//     }

//     @Override
//     public void addHttpOnly(String name, String value, long maxAgeSeconds) {
//         addHttpOnly(currentResponse(), name, value, maxAgeSeconds, false, "Lax");
//     }

//     @Override
//     public void addHttpOnly(
//             HttpServletResponse response,
//             String name,
//             String value,
//             long maxAgeSeconds,
//             boolean secure,
//             String sameSite
//     ) {
//         ResponseCookie cookie = ResponseCookie.from(name, value)
//                 .httpOnly(true)
//                 .secure(secure)
//                 .path("/")
//                 .maxAge(maxAgeSeconds)
//                 .sameSite(sameSite != null ? sameSite : "Lax")
//                 .build();
//         response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//     }

//     @Override
//     public void remove(String name) {
//         remove(currentResponse(), name);
//     }

//     @Override
//     public void remove(HttpServletResponse response, String name) {
//         Cookie cookie = new Cookie(name, "");
//         cookie.setPath("/");
//         cookie.setMaxAge(0);
//         response.addCookie(cookie);
//     }

//     @Override
//     public void removeHttpOnly(String name) {
//         removeHttpOnly(currentResponse(), name, false, "Lax");
//     }

//     @Override
//     public void removeHttpOnly(HttpServletResponse response, String name, boolean secure, String sameSite) {
//         ResponseCookie cookie = ResponseCookie.from(name, "")
//                 .httpOnly(true)
//                 .secure(secure)
//                 .path("/")
//                 .maxAge(0)
//                 .sameSite(sameSite != null ? sameSite : "Lax")
//                 .build();
//         response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//     }

//     private HttpServletRequest currentRequest() {
//         return currentAttributes().getRequest();
//     }

//     private HttpServletResponse currentResponse() {
//         HttpServletResponse response = currentAttributes().getResponse();
//         if (response == null) {
//             throw new IllegalStateException("No active HttpServletResponse bound to current thread");
//         }
//         return response;
//     }

//     private ServletRequestAttributes currentAttributes() {
//         if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs) {
//             return attrs;
//         }
//         throw new IllegalStateException("No active HTTP request bound to current thread");
//     }
// }
