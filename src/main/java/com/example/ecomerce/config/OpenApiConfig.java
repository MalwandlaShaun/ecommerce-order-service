package com.example.ecommerce.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ecommerceOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ecommerce Order Service API")
                        .description("REST API for products, orders, and reporting")
                        .version("1.0.0"))
                .externalDocs(new ExternalDocumentation()
                        .description("Project docs")
                        .url("https://example.com"));
    }
}