// package com.poly.coachtech.impl;

// import com.poly.coachtech.service.MailService;
// import jakarta.mail.MessagingException;
// import jakarta.mail.internet.MimeMessage;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.mail.MailException;
// import org.springframework.mail.javamail.JavaMailSender;
// import org.springframework.mail.javamail.MimeMessageHelper;
// import org.springframework.stereotype.Service;

// import java.io.File;
// import java.nio.charset.StandardCharsets;

// @Service
// @Slf4j
// @RequiredArgsConstructor
// public class MailServiceImpl implements MailService {

//     private final JavaMailSender mailSender;

//     @Value("${spring.mail.username:}")
//     private String defaultFrom;

//     @Override
//     public void send(String to, String subject, String body) {
//         send(to, subject, body, true);
//     }

//     @Override
//     public void send(String to, String subject, String body, boolean isHtml) {
//         send(MailRequest.builder()
//                 .to(to)
//                 .subject(subject)
//                 .body(body)
//                 .html(isHtml)
//                 .build());
//     }

//     @Override
//     public void send(MailRequest request) {
//         if (request == null || request.getTo() == null || request.getTo().isBlank()) {
//             throw new IllegalArgumentException("Recipient email (to) must not be blank");
//         }

//         boolean hasAttachments = request.getAttachments() != null && !request.getAttachments().isEmpty();

//         try {
//             MimeMessage message = mailSender.createMimeMessage();
//             MimeMessageHelper helper = new MimeMessageHelper(
//                     message,
//                     hasAttachments,
//                     StandardCharsets.UTF_8.name()
//             );

//             String from = (request.getFrom() != null && !request.getFrom().isBlank())
//                     ? request.getFrom()
//                     : defaultFrom;
//             if (from != null && !from.isBlank()) {
//                 helper.setFrom(from);
//             }

//             helper.setTo(request.getTo());
//             if (request.getCc() != null && request.getCc().length > 0) {
//                 helper.setCc(request.getCc());
//             }
//             if (request.getBcc() != null && request.getBcc().length > 0) {
//                 helper.setBcc(request.getBcc());
//             }

//             helper.setSubject(request.getSubject() != null ? request.getSubject() : "");
//             helper.setText(request.getBody() != null ? request.getBody() : "", request.isHtml());

//             if (hasAttachments) {
//                 for (File file : request.getAttachments()) {
//                     if (file != null && file.exists() && file.isFile()) {
//                         helper.addAttachment(file.getName(), file);
//                     }
//                 }
//             }

//             mailSender.send(message);
//             log.info("Email sent successfully to {}", request.getTo());
//         } catch (MessagingException | MailException ex) {
//             log.error("Failed to send email to {}: {}", request.getTo(), ex.getMessage(), ex);
//             throw new IllegalStateException("Failed to send email to " + request.getTo(), ex);
//         }
//     }
// }
