package com.propertyplatform.userservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     SWAGGER/OPENAPI CONFIGURATION (User Service)       ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  This configuration enables API documentation.         ║
 * ║                                                        ║
 * ║  Swagger UI automatically extracts information from:  ║
 * ║  1. This OpenAPI bean                                ║
 * ║  2. @Operation annotations on controller methods     ║
 * ║  3. Parameter annotations (@RequestParam, etc.)      ║
 * ║                                                        ║
 * ║  Access Points:                                        ║
 * ║  • Swagger UI: http://localhost:8082/swagger-ui.html ║
 * ║  • API JSON: http://localhost:8082/v3/api-docs       ║
 * ║  • YAML: http://localhost:8082/v3/api-docs.yaml      ║
 * ║                                                        ║
 * ║  Benefits:                                             ║
 * ║  ✓ Interactive API testing in browser                ║
 * ║  ✓ Auto-generated API documentation                  ║
 * ║  ✓ Easy to share with frontend team                  ║
 * ║  ✓ Integration with Postman                          ║
 * ║  ✓ Client code generation support                    ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Configuration
public class SwaggerConfig {

    /**
     * Creates the OpenAPI bean that Swagger UI uses
     * for API documentation.
     *
     * @return OpenAPI configuration with service metadata
     */
    @Bean
    public OpenAPI userServiceOpenAPI() {
        return new OpenAPI()
                .addServersItem(new Server()
                        .url("http://localhost:8082")
                        .description("User Service (Local Development)")
                )
                .addServersItem(new Server()
                        .url("https://api.propertyplatform.com/users")
                        .description("User Service (Production)")
                )
                .info(new Info()
                        .title("User Service API")
                        .version("1.0.0")
                        .description("""
                                🔐 User Service provides authentication and user management.
                                
                                **Features:**
                                • User registration (sign up)
                                • User login (returns JWT token)
                                • User profile management
                                • JWT token validation
                                • Favorite properties management
                                
                                **Security:**
                                All endpoints (except /auth/register and /auth/login) require a valid JWT token.
                                Include the token in the Authorization header: `Bearer <your-jwt-token>`
                                
                                **Database:**
                                Each service has its own H2 in-memory database (userdb).
                                For production, use PostgreSQL.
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
