package com.epam.user_notification.test_service;

import com.epam.user_notification.config.MailConfig;
import com.epam.user_notification.service.EmailService;
import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetup;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    private GreenMail greenMail;

    @Mock
    private MailConfig mailConfig;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setUp() {
        // Initialize GreenMail server with a specific SMTP configuration
        greenMail = new GreenMail(new ServerSetup(25, null, ServerSetup.PROTOCOL_SMTP)); // Use port 3025
        greenMail.start();

        // Set up properties for the email connection
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "localhost");
        properties.put("mail.smtp.port", "25"); // Match GreenMail's SMTP port
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Configure the mock MailConfig to return the properties
        when(mailConfig.getUsername()).thenReturn("noreply@example.com");
    }


    @AfterEach
    void tearDown() {
        // Stop GreenMail server after tests
        greenMail.stop();
    }

    @Test
    void sendEmail_Success() throws Exception {
        // Arrange
        String toAddress = "user@example.com";
        String subject = "Test Subject";
        String body = "This is a test email.";

        // Act
        emailService.sendEmail(toAddress, subject, body);

        // Assert
        MimeMessage[] receivedMessages = greenMail.getReceivedMessages();
        assertThat(receivedMessages).hasSize(1);
        assertThat(receivedMessages[0].getSubject()).isEqualTo(subject);
        assertThat((String) receivedMessages[0].getContent()).contains(body);
        assertThat(receivedMessages[0].getAllRecipients()[0].toString()).hasToString(toAddress);
    }
}
