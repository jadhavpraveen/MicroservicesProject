package com.renaissance.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication

@OpenAPIDefinition(
        info = @Info(
                title = "Accounts microservice REST API Documentation",
                description = "Renaissance Accounts microservice REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Praveen Jadhav",
                        email = "pj@gmail.com",
                        url = "XXXXXXXXXXXXXXXXXXXXXXX"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "XXXXXXXXXXXXXXXXXXXXXXX"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Accounts microservice external documentation",
                url = "XXXXXXXXXXXXXXXXXXXXXXX"
        )
)
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
public class AccountsApplication {

	public static void main(String[] args) {
		System.setProperty("server.port", "8090");
		SpringApplication.run(AccountsApplication.class, args);
	}

}
