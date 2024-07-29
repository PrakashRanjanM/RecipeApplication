package com.epam.recipe_service.service;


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
                "Welcome to Recipe Services",
                "Thank you for registering with the Recipe Platform.");
    }

    public void sendOtp(String email, String otp) {
        emailService.sendEmail(email,
                "Your OTP for Password Reset",
                "Your OTP for password reset is: " + otp);
    }



}
