package com.epam.user_notification.service;

import jakarta.mail.MessagingException;

public interface UserNotification {
    void sendWelcomeNotification(String email) throws MessagingException;
    void sendOtp(String email, String otp) throws MessagingException;
}
