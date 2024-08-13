package com.epam.user_notification.test_service;


import com.epam.user_notification.constants.UserConstants;
import com.epam.user_notification.service.EmailNotification;
import com.epam.user_notification.service.EmailService;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailNotificationTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private EmailNotification emailNotification;

    @Test
    void sendWelcomeNotification_Success() throws MessagingException {
        String email = "user@example.com";

        doNothing().when(emailService).sendEmail(eq(email),
                eq(UserConstants.WELCOME_SUBJECT),
                eq(UserConstants.WELCOME_BODY));

        emailNotification.sendWelcomeNotification(email);

        verify(emailService, times(1)).sendEmail(eq(email),
                eq(UserConstants.WELCOME_SUBJECT),
                eq(UserConstants.WELCOME_BODY));
    }

    @Test
    void sendWelcomeNotification_Failure() throws MessagingException {
        String email = "user@example.com";
        doThrow(new MessagingException("Failed to send email")).when(emailService).sendEmail(eq(email),
                eq(UserConstants.WELCOME_SUBJECT),
                eq(UserConstants.WELCOME_BODY));

        assertThrows(MessagingException.class, () -> emailNotification.sendWelcomeNotification(email));
    }

    @Test
    void sendOtp_Success() throws MessagingException {
        String email = "user@example.com";
        String otp = "123456";

        doNothing().when(emailService).sendEmail(eq(email),
                eq(UserConstants.OTP_SUBJECT),
                eq(UserConstants.OTP_BODY_PREFIX + otp));

        emailNotification.sendOtp(email, otp);

        verify(emailService, times(1)).sendEmail(eq(email),
                eq(UserConstants.OTP_SUBJECT),
                eq(UserConstants.OTP_BODY_PREFIX + otp));
    }

    @Test
    void sendOtp_Failure() throws MessagingException {
        String email = "user@example.com";
        String otp = "123456";
        doThrow(new MessagingException("Failed to send OTP")).when(emailService).sendEmail(eq(email),
                eq(UserConstants.OTP_SUBJECT),
                eq(UserConstants.OTP_BODY_PREFIX + otp));

        assertThrows(MessagingException.class, () -> emailNotification.sendOtp(email, otp));
    }
}
