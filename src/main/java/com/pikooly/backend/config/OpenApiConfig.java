package com.pikooly.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pikoolyOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Pikooly E-Commerce REST API")
                        .description("Interactive REST API documentation for the Pikooly Mobile App backend. Includes CRUD operations for products, category filtering, and search.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Pikooly Team")
                                .url("https://github.com/hossainahammed/pikooly-backend")))
                .servers(List.of(
                        new Server().url("https://pikooly-backend-1.onrender.com").description("Production Cloud Server (Render)"),
                        new Server().url("http://localhost:8080").description("Local Development Server")
                ));
    }
}
