package com.epam.recipe_service.service;

import com.epam.recipe_service.constants.UserConstants;
import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements UserNotification {

    private final EmailService emailService;

    EmailNotification(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void sendNotification(String email) {
        emailService.sendEmail(email,
                UserConstants.WELCOME_SUBJECT,
                UserConstants.WELCOME_BODY);
    }

    public void sendOtp(String email, String otp) {
        emailService.sendEmail(email,
                UserConstants.OTP_SUBJECT,
                UserConstants.OTP_BODY_PREFIX + otp);
    }
}