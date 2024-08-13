package com.epam.user_notification.service;

import com.epam.user_notification.constants.UserConstants;
import jakarta.mail.MessagingException;
import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements UserNotification {

    private final EmailService emailService;

    EmailNotification(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void sendWelcomeNotification(String email) throws MessagingException {
        emailService.sendEmail(email,
                UserConstants.WELCOME_SUBJECT,
                UserConstants.WELCOME_BODY);
    }

    public void sendOtp(String email, String otp) throws MessagingException {
        emailService.sendEmail(email,
                UserConstants.OTP_SUBJECT,
                UserConstants.OTP_BODY_PREFIX + otp);
    }
}