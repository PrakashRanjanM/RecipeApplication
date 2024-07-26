package com.epam.recipe_service;

import com.epam.recipe_service.config.RsaConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(RsaConfigurationProperties.class)
public class RecipeServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(RecipeServiceApplication.class, args);
	}

}
