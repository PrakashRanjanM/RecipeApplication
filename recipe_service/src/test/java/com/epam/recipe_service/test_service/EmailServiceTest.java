package com.epam.recipe_service.test_service;

import com.epam.recipe_service.service.EmailService;
import jakarta.mail.Transport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @InjectMocks
    private EmailService emailService;

    private MockedStatic<Transport> mockedTransport;

    @BeforeEach
    public void setUp() {
        mockedTransport = Mockito.mockStatic(Transport.class);
    }

    @Test
    void sendEmail_WithValidDetailsProvided() {

        String toAddress = "user@example.com";
        String subject = "Test Subject";
        String body = "Body of the email";

        emailService.sendEmail(toAddress, subject, body);

        mockedTransport.verify(() -> Transport.send(any(jakarta.mail.Message.class)));
    }

    @AfterEach
    void tearDown() {
        mockedTransport.close();
    }
}