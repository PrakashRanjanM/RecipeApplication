package com.epam.recipe_service.test_service;

import com.epam.recipe_service.service.EmailNotification;
import com.epam.recipe_service.service.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class EmailNotificationTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private EmailNotification emailNotification;


    @Test
    void testSendNotification_InvokesEmailServiceCorrectly() {
        String email = "test@example.com";

        emailNotification.sendNotification(email);

        verify(emailService, times(1)).sendEmail(email,
                "Welcome to Recipe Services",
                "Thank you for registering with the Recipe Platform.");
    }

    @Test
    void testSendOtp_InvokesEmailServiceWithCorrectOtpMessage() {
        String email = "test@example.com";
        String otp = "123456";

        emailNotification.sendOtp(email, otp);

        verify(emailService, times(1)).sendEmail(email,
                "Your OTP for Password Reset",
                "Your OTP for password reset is: " + otp);
    }


}