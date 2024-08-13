package com.epam.user_notification.test_config;

import com.epam.user_notification.config.MailConfig;
import com.epam.user_notification.constants.UserConstants;
import jakarta.mail.Session;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class MailConfigTest {

    @Mock
    private MailConfig mailConfig;


    @BeforeEach
    void setUp() {
        mailConfig = new MailConfig();
    }

    @Test
    void getSession_whenMailConfigIsGiven() {
        Session session = mailConfig.getSession();

        assertThat(session).isNotNull();
        assertThat(session.getProperty("mail.smtp.auth")).isEqualTo("true");
        assertThat(session.getProperty("mail.smtp.starttls.enable")).isEqualTo("true");
    }

    @Test
    void getUsername_whenMailConfigIsGiven() {
        String username = mailConfig.getUsername();

        assertThat(username).isEqualTo("prakashranjan203@gmail.com");
    }

    @Test
    void getPassword_whenMailConfigIsGiven() {
        String password = mailConfig.getPassword();

        assertThat(password).isEqualTo("twbcwxitqmmgpbsd");
    }

    @Test
    void getEmailProperties_whenMailConfigIsValid() {
        Properties properties = mailConfig.getEmailProperties();

        assertThat(properties).isNotEmpty();
        assertThat(properties.getProperty(UserConstants.MAIL_USERNAME_PROP)).isEqualTo("prakashranjan203@gmail.com");
        assertThat(properties.getProperty(UserConstants.MAIL_PASSWORD_PROP)).isEqualTo("twbcwxitqmmgpbsd");
    }
}