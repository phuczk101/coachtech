// package com.poly.coachtech.service;

// import lombok.Builder;
// import lombok.Data;

// import java.io.File;
// import java.util.List;

// /**
//  * Service gửi email (hỗ trợ văn bản thuần, HTML, CC/BCC và tệp đính kèm).
//  */
// public interface MailService {

//     /**
//      * Gửi email với nội dung HTML mặc định.
//      */
//     void send(String to, String subject, String body);

//     /**
//      * Gửi email dạng văn bản thuần hoặc HTML.
//      */
//     void send(String to, String subject, String body, boolean isHtml);

//     /**
//      * Gửi email theo cấu hình chi tiết (hỗ trợ CC, BCC, tệp đính kèm).
//      */
//     void send(MailRequest request);

//     /**
//      * Thông tin chi tiết của một email cần gửi.
//      */
//     @Data
//     @Builder
//     class MailRequest {
//         private String from;
//         private String to;
//         private String[] cc;
//         private String[] bcc;
//         private String subject;
//         private String body;
//         @Builder.Default
//         private boolean html = true;
//         private List<File> attachments;
//     }
// }
