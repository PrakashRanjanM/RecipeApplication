package com.epam.user_service.feign;

import jakarta.mail.MessagingException;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@FeignClient("USER-NOTIFICATION")
public interface NotificationServiceInterface {


    @PostMapping("notifications/otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email, String otp) throws MessagingException;

    @PostMapping("notifications")
    public ResponseEntity<String> sendWelcomeNotification(@RequestParam String email) throws MessagingException;

}
