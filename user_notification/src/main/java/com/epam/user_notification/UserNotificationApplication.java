package com.epam.user_notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class UserNotificationApplication {

	public static void main(String[] args) {

		SpringApplication.run(UserNotificationApplication.class, args);
	}

}
