package com.epam.recipe_service.config;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Properties;

@Getter
@Configuration
public class MailConfig {
    private static final Logger log = LoggerFactory.getLogger(MailConfig.class);
    private final Properties emailProperties = new Properties();

    public MailConfig() {
        try (InputStream input = MailConfig.class.getClassLoader().getResourceAsStream("mail.properties")) {
            if (input == null) {
                log.warn("Sorry, unable to find mail.properties");
                return;
            }
            emailProperties.load(input);
        } catch (Exception ex) {
            log.warn(Arrays.toString(ex.getStackTrace()));
        }
    }

    public String getUsername() {
        return emailProperties.getProperty("mail.username");
    }

    public String getPassword() {
        return emailProperties.getProperty("mail.password");
    }
}