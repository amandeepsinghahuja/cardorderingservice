package com.bank.cardordering.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cardOrderingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Card Ordering Product Service API")
                        .description("Microservice for retrieving eligible card ordering products " +
                                "based on customer account type and bank brand.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Cards Platform Team")
                                .email("cards-platform@bank.com"))
                        .license(new License()
                                .name("Internal Use Only")));
    }
}
