package com.epam.user_notification.config;


import com.epam.user_notification.constants.UserConstants;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Properties;

@Getter
@Configuration
@Slf4j
public class MailConfig {
    private static final Properties emailProperties = new Properties();

    public MailConfig() {
        try (InputStream input = MailConfig.class.getClassLoader().getResourceAsStream(UserConstants.MAIL_PROPERTIES_FILE)) {
            if (input == null) {

                log.warn(UserConstants.MAIL_PROPERTIES_NOT_FOUND);
                throw new NullPointerException(UserConstants.MAIL_PROPERTIES_NOT_FOUND);
            }
            emailProperties.load(input);
        } catch (Exception ex) {
            log.warn(Arrays.toString(ex.getStackTrace()));  // This could also use a constant if desired
            throw new RuntimeException(ex);
        }
    }

    public String getUsername() {
        return emailProperties.getProperty(UserConstants.MAIL_USERNAME_PROP);
    }

    public String getPassword() {
        return emailProperties.getProperty(UserConstants.MAIL_PASSWORD_PROP);
    }

    public Properties getEmailProperties(){
        return emailProperties;
    }

     public Session getSession() {
        return Session.getInstance(emailProperties,
                new jakarta.mail.Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(getUsername(), getPassword());
                    }
                });
    }
}