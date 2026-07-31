package com.example.nisum;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "Student Management API",
				version = "1.0",
				description = "REST APIs for Student Management System",
				contact = @Contact(
						name = "Srinivasa Rao",
						email = "srinivasa@example.com"
				)
		)
)
@SpringBootApplication
public class NisumApplication {

	public static void main(String[] args) {
		SpringApplication.run(NisumApplication.class, args);
	}

}
