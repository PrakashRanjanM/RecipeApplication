package com.epam.user_notification.controller;

import com.epam.user_notification.constants.UserConstants;
import com.epam.user_notification.service.EmailNotification;
import jakarta.mail.MessagingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("notifications")
public class NotificationController {

    private final EmailNotification emailNotification;

    NotificationController(EmailNotification emailNotification) {
        this.emailNotification = emailNotification;
    }

    @PostMapping("otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email, String otp) throws MessagingException {
        emailNotification.sendOtp(email, otp);
        return ResponseEntity.ok(UserConstants.OTP_SENT_MESSAGE);
    }

    @PostMapping
    public ResponseEntity<String> sendWelcomeNotification(@RequestParam String email) throws MessagingException {
        emailNotification.sendWelcomeNotification(email);
        return ResponseEntity.ok(UserConstants.WELCOME_MAIL_SENT);
    }
}