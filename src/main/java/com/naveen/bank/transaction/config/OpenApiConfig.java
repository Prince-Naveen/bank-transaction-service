package com.naveen.bank.transaction.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI transactionServiceOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Transaction Service API")
                        .description("Commercial Banking & SME Credit Platform - Transaction Service")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Naveen")
                                .email("naveen@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Transaction Service API Documentation"));
    }

}