package com.propertyplatform.propertyservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI Configuration for Property Service
 * Provides API documentation at: http://localhost:8081/swagger-ui.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI propertyServiceOpenAPI() {
        return new OpenAPI()
                .addServersItem(new Server().url("http://localhost:8081").description("Property Service"))
                .info(new Info()
                        .title("Property Listing Service API")
                        .description("Microservice for managing property listings, search, and favorites")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Property Platform Team")
                                .email("support@property-platform.com")
                                .url("https://property-platform.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
