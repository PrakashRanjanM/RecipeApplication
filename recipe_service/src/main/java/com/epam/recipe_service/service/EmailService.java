package com.epam.recipe_service.service;


import com.epam.recipe_service.config.MailConfig;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Properties;

@Slf4j
@Service
public class EmailService {

    public void sendEmail(String toAddress, String subject, String body) {
        MailConfig mailConfig = new MailConfig();
        Properties props = mailConfig.getEmailProperties();

        final String username = mailConfig.getUsername();
        final String password = mailConfig.getPassword();
        final String fromAlias = "RecipeService";
        final String replyToAddress = "support@support.com";

        Session session = Session.getInstance(props,
                new jakarta.mail.Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(username,fromAlias));//Using Alia

            message.setReplyTo(InternetAddress.parse(replyToAddress));

            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(toAddress));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);
            log.info("Email sent successfully");


        } catch (MessagingException e) {
            log.warn(Arrays.toString(e.getStackTrace()));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}