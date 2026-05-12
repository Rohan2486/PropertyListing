package com.propertyplatform.gateway.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     SWAGGER/OPENAPI CONFIGURATION (API Gateway)        ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  This configuration enables API documentation for      ║
 * ║  the API Gateway, aggregating all microservices.       ║
 * ║                                                        ║
 * ║  Access Points:                                        ║
 * ║  • Swagger UI: http://localhost:8080/swagger-ui.html ║
 * ║  • API JSON: http://localhost:8080/v3/api-docs       ║
 * ║                                                        ║
 * ║  The gateway routes all requests to:                  ║
 * ║  • Property Service (port 8081)                      ║
 * ║  • User Service (port 8082)                          ║
 * ║  • Notification Service (port 8083)                  ║
 * ║  • Review Service (port 8084)                        ║
 * ║                                                        ║
 * ║  Uses service names for discovery via Eureka          ║
 * ║  (not hardcoded URLs).                                ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Configuration
public class SwaggerConfig {

    /**
     * Creates the OpenAPI bean that Swagger UI uses
     * for API documentation.
     *
     * @return OpenAPI configuration with gateway metadata
     */
    @Bean
    public OpenAPI apiGatewayOpenAPI() {
        return new OpenAPI()
                .addServersItem(new Server()
                        .url("http://localhost:8080")
                        .description("API Gateway (Local Development)")
                )
                .addServersItem(new Server()
                        .url("https://api.propertyplatform.com")
                        .description("API Gateway (Production)")
                )
                .info(new Info()
                        .title("Property Listing Platform - API Gateway")
                        .version("1.0.0")
                        .description("""
                                🚀 **API Gateway** is the single entry point for all client requests.
                                
                                **Available Services:**
                                
                                1️⃣ **Property Service** (Port 8081)
                                   - Browse properties
                                   - Search by city, price, type
                                   - Manage favorites
                                
                                2️⃣ **User Service** (Port 8082)
                                   - Register new account
                                   - Login (returns JWT token)
                                   - Manage profile
                                   - Manage favorite properties
                                
                                3️⃣ **Review Service** (Port 8084)
                                   - Submit property reviews (1-5 stars)
                                   - View property ratings
                                   - See all reviews for a property
                                
                                4️⃣ **Notification Service** (Port 8083)
                                   - Receive email notifications
                                   - Receive SMS alerts
                                   - Manage notification preferences
                                
                                **Architecture:**
                                - Dynamic routing via Eureka Service Discovery
                                - Load balancing support
                                - Automatic failover
                                - JWT authentication (soon)
                                - CORS enabled for frontend
                                
                                **How to Use:**
                                1. All requests go to gateway on port 8080
                                2. Gateway routes to appropriate service
                                3. Response returned to client
                                
                                Example: GET /api/properties?city=NYC
                                → Gateway routes to Property Service
                                → Returns list of properties
                                """)
                        .contact(new Contact()
                                .name("Property Platform Team")
                                .url("https://propertyplatform.com")
                                .email("support@propertyplatform.com")
                        )
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")
                        )
                );
    }
}
