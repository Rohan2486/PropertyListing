# 🚀 Complete Setup & Running Guide

## Project Overview

**Property Listing Platform** is a microservices-based real estate platform built with:
- ☕ **Java 17** & Spring Boot 3.4.5
- 🏗️ **Microservices Architecture** (6 services)
- 🔍 **Service Discovery** (Netflix Eureka)
- 🚪 **API Gateway** (Spring Cloud Gateway)
- 🔐 **JWT Authentication**
- 💾 **PostgreSQL** (optional) / **H2** (in-memory, default)
- 🐳 **Docker & Docker Compose**
- 📮 **Postman API Collection**

---

## Prerequisites

### Windows/Mac/Linux
- **Java 17+** - Download from https://adoptium.net/
- **Maven 3.8+** - Download from https://maven.apache.org/
- **Git** (optional)
- **Docker & Docker Compose** (for containerized setup)
- **Postman** (for API testing)

### Verify Installation
```bash
java -version
mvn -version
docker --version
docker-compose --version
```

---

## Option 1: Run with Docker Compose (Easiest) ⭐

### Step 1: Ensure Docker is Running
```bash
# Windows (PowerShell)
Start-Service Docker

# Mac
open -a Docker

# Linux
sudo systemctl start docker
```

### Step 2: Run All Services
```bash
cd c:\Users\itzro\PropertyListing
docker-compose up --build
```

### Step 3: Wait for All Services to Start
Look for these messages in the terminal:
```
✅ API GATEWAY STARTED - Port: 8080
✅ EUREKA SERVER STARTED - Port: 8761
✅ PROPERTY SERVICE STARTED - Port: 8081
✅ USER SERVICE STARTED - Port: 8082
✅ NOTIFICATION SERVICE STARTED - Port: 8083
✅ REVIEW SERVICE STARTED - Port: 8084
```

### Step 4: Access the Services

| Service | URL | Purpose |
|---------|-----|---------|
| **Eureka Dashboard** | http://localhost:8761/ | View registered services |
| **API Gateway** | http://localhost:8080/swagger-ui.html | API documentation |
| **Gateway Routes** | http://localhost:8080/v3/api-docs | OpenAPI specification |
| **Property Service** | http://localhost:8081/swagger-ui.html | Direct access (debugging) |
| **User Service** | http://localhost:8082/swagger-ui.html | Direct access (debugging) |
| **H2 Console (Property DB)** | http://localhost:8081/h2-console | Database browser |
| **H2 Console (User DB)** | http://localhost:8082/h2-console | Database browser |

### Step 5: Run Postman Tests
1. Open Postman
2. Import `PropertyListingPlatform.postman_collection.json`
3. Import `PropertyListingPlatform.postman_environment.json`
4. Select environment: "Property Listing Platform"
5. Start with **Authentication → Register User**
6. Follow the Postman setup guide (see POSTMAN_SETUP.md)

### Stop Services
```bash
docker-compose down
```

### Remove Volumes (Clean Database)
```bash
docker-compose down -v
```

---

## Option 2: Run Locally Without Docker

### Step 1: Install Maven Dependencies
```bash
cd c:\Users\itzro\PropertyListing
mvn clean install
```

### Step 2: Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```
✅ Accessible at: http://localhost:8761/

### Step 3: Start Property Service (Terminal 2)
```bash
cd property-service
mvn spring-boot:run
```
✅ Port 8081 | ✅ Auto-registered with Eureka

### Step 4: Start User Service (Terminal 3)
```bash
cd user-service
mvn spring-boot:run
```
✅ Port 8082 | ✅ Auto-registered with Eureka

### Step 5: Start Notification Service (Terminal 4)
```bash
cd notification-service
mvn spring-boot:run
```
✅ Port 8083 | ✅ Auto-registered with Eureka

### Step 6: Start Review Service (Terminal 5)
```bash
cd review-service
mvn spring-boot:run
```
✅ Port 8084 | ✅ Auto-registered with Eureka

### Step 7: Start API Gateway (Terminal 6)
```bash
cd api-gateway
mvn spring-boot:run
```
✅ Port 8080 | ✅ Routes to all services

### Verify All Services Running
```bash
# Check Eureka Dashboard
Open http://localhost:8761/

# Should show 5 services UP:
# - eureka-server
# - property-service
# - user-service
# - notification-service
# - review-service
# - api-gateway
```

---

## Option 3: Run with PowerShell Script

### Windows PowerShell
```powershell
# Run the automatic script
.\run_project.ps1
```

This script:
1. ✅ Installs dependencies (`mvn clean install`)
2. ✅ Starts all 6 services in separate windows
3. ✅ Shows service startup messages
4. ✅ Keeps logs in separate terminal windows

### Stop Services
```bash
.\stop_project.bat
```

---

## Service Port Reference

| Service | Port | Database | Status |
|---------|------|----------|--------|
| **Eureka Server** | 8761 | N/A | Discovery |
| **API Gateway** | 8080 | N/A | Router |
| **Property Service** | 8081 | H2 (propertydb) | ✅ Up |
| **User Service** | 8082 | H2 (userdb) | ✅ Up |
| **Notification Service** | 8083 | H2 (notifications) | ✅ Up |
| **Review Service** | 8084 | H2 (reviews) | ✅ Up |

---

## H2 Database Access

### Default H2 Settings
```
Driver: org.h2.Driver
URL: jdbc:h2:mem:propertydb (for property-service)
Username: sa
Password: (empty)
```

### Property Service Database
```
URL: http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:propertydb
```

### User Service Database
```
URL: http://localhost:8082/h2-console
JDBC URL: jdbc:h2:mem:userdb
```

### Available Tables
- **properties** - Property listings
- **users** - User accounts
- **favorites** - Favorite properties per user
- **reviews** - Property reviews
- **notifications** - Notification logs

---

## Testing with Postman

### Complete Workflow

#### 1. Register a User
```http
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "SecurePass123!",
  "role": "USER"
}
```
**Response:**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
📌 **Save the token** - Use in `Authorization: Bearer {token}`

#### 2. Create a Property (Requires Token)
```http
POST http://localhost:8080/api/properties
Authorization: Bearer {your_token}
Content-Type: application/json

{
  "title": "Beautiful House in Bangalore",
  "description": "3 bedroom house with garden",
  "price": 4500000,
  "city": "Bangalore",
  "propertyType": "HOUSE",
  "bedrooms": 3,
  "imageUrl": "https://images.unsplash.com/...",
  "agentName": "John Doe",
  "agentEmail": "john.doe@example.com"
}
```

#### 3. Get All Properties
```http
GET http://localhost:8080/api/properties
```

#### 4. Add to Favorites (Requires Token)
```http
POST http://localhost:8080/api/favorites
Authorization: Bearer {your_token}
Content-Type: application/json

{
  "propertyId": 1,
  "userId": 1
}
```

#### 5. Add a Review (Requires Token)
```http
POST http://localhost:8080/api/reviews
Authorization: Bearer {your_token}
Content-Type: application/json

{
  "propertyId": 1,
  "userId": 1,
  "rating": 5,
  "comment": "Excellent property!",
  "title": "Great buy!"
}
```

---

## Project Structure

```
PropertyListing/
│
├── pom.xml                                 ← Parent POM (multi-module)
├── docker-compose.yml                     ← Docker configuration
├── PropertyListingPlatform.postman_collection.json    ← Postman collection
├── PropertyListingPlatform.postman_environment.json   ← Postman environment
│
├── eureka-server/                          ← Service Discovery
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../EurekaServerApplication.java
│
├── api-gateway/                            ← API Gateway (Port 8080)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── ApiGatewayApplication.java
│       ├── config/GatewayConfig.java
│       ├── security/JwtAuthenticationFilter.java
│       ├── exception/GlobalExceptionHandler.java
│       └── controller/GatewayFallbackController.java
│
├── property-service/                      ← Property Management (Port 8081)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── PropertyServiceApplication.java
│       ├── entity/Property.java
│       ├── repository/PropertyRepository.java
│       ├── service/PropertyService.java
│       ├── controller/PropertyController.java
│       ├── exception/ResourceNotFoundException.java
│       └── config/DataLoader.java
│
├── user-service/                          ← User Management & Auth (Port 8082)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── UserServiceApplication.java
│       ├── entity/User.java, Favorite.java
│       ├── repository/UserRepository.java
│       ├── service/UserService.java
│       ├── controller/UserController.java
│       ├── security/JwtUtil.java, SecurityConfig.java
│       ├── dto/LoginRequest.java, AuthResponse.java
│       └── exception/DuplicateUserException.java
│
├── review-service/                        ← Review & Rating (Port 8084)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── ReviewServiceApplication.java
│       ├── entity/Review.java
│       ├── repository/ReviewRepository.java
│       ├── service/ReviewService.java
│       ├── controller/ReviewController.java
│       ├── client/PropertyClient.java
│       └── dto/ReviewDTO.java
│
├── notification-service/                  ← Notifications (Port 8083)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── NotificationServiceApplication.java
│       ├── entity/Notification.java
│       ├── service/NotificationService.java
│       ├── controller/NotificationController.java
│       ├── client/UserClient.java
│       └── dto/EmailRequest.java
│
└── frontend/                               ← Frontend (Optional - View only)
    ├── index.html
    ├── app.js
    └── styles.css
```

---

## Dependency Management

### Key Dependencies (All Services)
- **Spring Boot 3.4.5** - Framework
- **Spring Cloud 2024.0.1** - Microservices
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database ORM
- **JWT (jjwt) 0.12.5** - Token management
- **Validation (jakarta)** - Input validation
- **Lombok** (optional) - Code generation

### Service-Specific Dependencies

**API Gateway:**
- Spring Cloud Gateway
- Spring Cloud Circuit Breaker
- springdoc-openapi (Swagger UI)

**User Service:**
- Spring Security
- JWT Libraries

**Property Service:**
- Spring Data JPA
- PostgreSQL Driver
- H2 Database

**Notification Service:**
- Spring Mail
- Feign Client

**Review Service:**
- Feign Client (service-to-service calls)

---

## Configuration Details

### Application Properties

#### Property Service (Port 8081)
```yaml
spring:
  application:
    name: property-service
  datasource:
    url: jdbc:h2:mem:propertydb
  jpa:
    hibernate:
      ddl-auto: update

server:
  port: 8081

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

#### User Service (Port 8082)
```yaml
spring:
  application:
    name: user-service
  datasource:
    url: jdbc:h2:mem:userdb

server:
  port: 8082

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

#### API Gateway (Port 8080)
```yaml
spring:
  application:
    name: api-gateway
  cloud:
    gateway:
      routes:
        - id: property-service
          uri: lb://property-service
          predicates:
            - Path=/api/properties/**

server:
  port: 8080
```

---

## Troubleshooting

### ❌ "Services not registering with Eureka"
**Cause:** Eureka server not started first
**Solution:**
1. Start Eureka server first: `mvn spring-boot:run` in eureka-server
2. Wait 10-15 seconds
3. Then start other services
4. Check http://localhost:8761/

### ❌ "Connection refused on port 8080"
**Cause:** API Gateway not started
**Solution:**
1. Ensure all services started: Check terminal messages
2. Check Eureka: http://localhost:8761/
3. If services show as DOWN, restart them

### ❌ "JWT token not working"
**Cause:** Token expired or invalid format
**Solution:**
1. Get fresh token: POST /api/auth/login
2. Use format: `Authorization: Bearer {token}`
3. Check token expiry (default: 24 hours)

### ❌ "Compilation errors"
**Cause:** Java version mismatch
**Solution:**
1. Verify Java 17+: `java -version`
2. Set JAVA_HOME: 
   ```bash
   # Windows
   setx JAVA_HOME "C:\Program Files\Java\jdk-17"
   ```
3. Clean rebuild: `mvn clean install -U`

### ❌ "Maven build fails"
**Cause:** Missing dependencies or network issue
**Solution:**
1. Clean cache: `mvn clean`
2. Rebuild: `mvn install -U`
3. Check internet connection
4. Clear Maven cache:
   ```bash
   rmdir /s %USERPROFILE%\.m2\repository
   ```

### ❌ Docker build fails
**Cause:** Docker daemon not running
**Solution:**
```bash
# Windows
Start-Service Docker

# Or start Docker Desktop
```

---

## Performance Tips

1. **Use H2 Database** - In-memory, no setup needed
2. **Increase Heap Memory** (if needed):
   ```bash
   export MAVEN_OPTS="-Xmx1024m"
   ```
3. **Parallel Maven Build**:
   ```bash
   mvn -T 4 clean install
   ```
4. **Skip Tests** (if needed):
   ```bash
   mvn clean install -DskipTests
   ```

---

## Production Checklist

- ✅ Compile error check: **PASSED**
- ✅ Dependency management: **VERIFIED**
- ✅ Security configuration: **CONFIGURED**
- ✅ Database setup: **H2 + PostgreSQL option**
- ✅ Docker containerization: **READY**
- ✅ API documentation: **Swagger enabled**
- ✅ Service discovery: **Eureka configured**
- ✅ JWT authentication: **Implemented**
- ✅ Exception handling: **Global handlers configured**
- ✅ Postman testing: **Complete collection provided**
- ✅ Logging: **Configured for all services**

---

## Quick Start Summary

**Fastest Way to Run:**
```bash
# 1. Navigate to project
cd c:\Users\itzro\PropertyListing

# 2. Start all services
docker-compose up --build

# 3. In Postman, import collection & environment
# 4. Test: Authentication → Register User
# 5. All done! 🎉
```

**Time to Running:** ~2-3 minutes (first time) / ~1 minute (subsequent)

---

## Next Steps

1. ✅ Start services (Docker or local)
2. ✅ Import Postman collection
3. ✅ Test authentication flow
4. ✅ Create properties
5. ✅ Add reviews
6. ✅ View Eureka dashboard
7. ✅ Explore API documentation

---

## Support Resources

- 📚 **README.md** - Project overview
- 📮 **POSTMAN_SETUP.md** - Postman detailed guide
- 🔍 **Eureka Dashboard** - http://localhost:8761/
- 📖 **Swagger UI** - http://localhost:8080/swagger-ui.html
- 🐳 **Docker Compose Logs** - `docker-compose logs -f`

---

**Happy Coding! 🚀**

*For university project submission, ensure all services pass the Postman tests in the collection.*
