package com.epam.recipe_service.config;
import com.epam.recipe_service.constants.UserConstants;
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
        try (InputStream input = MailConfig.class.getClassLoader().getResourceAsStream(UserConstants.MAIL_PROPERTIES_FILE)) {
            if (input == null) {
                log.warn(UserConstants.MAIL_PROPERTIES_NOT_FOUND);
                return;
            }
            emailProperties.load(input);
        } catch (Exception ex) {
            log.warn(Arrays.toString(ex.getStackTrace()));  // This could also use a constant if desired
        }
    }

    public String getUsername() {
        return emailProperties.getProperty(UserConstants.MAIL_USERNAME_PROP);
    }

    public String getPassword() {
        return emailProperties.getProperty(UserConstants.MAIL_PASSWORD_PROP);
    }
}