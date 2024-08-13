package com.epam.user_notification.test_controller;

import com.epam.user_notification.constants.UserConstants;
import com.epam.user_notification.controller.NotificationController;
import com.epam.user_notification.service.EmailNotification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(NotificationController.class)
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmailNotification emailNotification;

    @Test
    void sendOtpTest() throws Exception {
        String email = "user@example.com";
        String otp = "123456";

        doNothing().when(emailNotification).sendOtp(email, otp);

        mockMvc.perform(post("/notifications/otp")
                        .param("email", email)
                        .param("otp", otp))
                .andExpect(status().isOk())
                .andExpect(content().string(UserConstants.OTP_SENT_MESSAGE));

        verify(emailNotification).sendOtp(email, otp);
    }

    @Test
    void sendWelcomeNotificationTest() throws Exception {
        String email = "user@example.com";

        doNothing().when(emailNotification).sendWelcomeNotification(email);

        mockMvc.perform(post("/notifications")
                        .param("email", email))
                .andExpect(status().isOk())
                .andExpect(content().string(UserConstants.WELCOME_MAIL_SENT));

        verify(emailNotification).sendWelcomeNotification(email);
    }
}
