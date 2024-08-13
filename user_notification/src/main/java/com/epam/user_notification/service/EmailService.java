package com.epam.user_notification.service;

import com.epam.user_notification.config.MailConfig;
import com.epam.user_notification.constants.UserConstants;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;


@Service
public class EmailService {

    private final MailConfig mailConfig;

    public EmailService(MailConfig mailConfig) {
        this.mailConfig = mailConfig;
    }

    public void sendEmail(String toAddress, String subject, String body) throws MessagingException {
        Session session = mailConfig.getSession();
        String username = mailConfig.getUsername();

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username, UserConstants.FROM_ALIAS));
            message.setReplyTo(InternetAddress.parse(UserConstants.REPLY_TO_ADDRESS));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toAddress));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);

        } catch (MessagingException e) {
            throw new MessagingException(e.getMessage());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}