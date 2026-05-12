# 🏠 Property Listing Platform - Microservices Case Study

> **A Production-Ready Real Estate Microservices Platform**  
> Built with Java 17, Spring Boot 3.4.5, Microservices Architecture & Spring Cloud

---

## 📋 Table of Contents

- [Quick Start](#-quick-start-tldr)
- [Architecture](#architecture)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Setup Instructions](#-setup-instructions)
- [API Documentation](#-api-documentation)
- [Testing with Postman](#-postman-testing)
- [Troubleshooting](#-troubleshooting)
- [Project Documentation](#-project-documentation)

---

## 🚀 Quick Start (TL;DR)

### Prerequisites
- Java 17+
- Docker & Docker Compose (optional, but easiest)
- Postman (for API testing)

### Start Everything (2 minutes)
```bash
# Navigate to project
cd c:\Users\itzro\PropertyListing

# Start all services with Docker
docker-compose up --build

# (Or for local development)
# Terminal 1: eureka-server/
mvn spring-boot:run

# Terminal 2: property-service/
mvn spring-boot:run

# Terminal 3: user-service/
mvn spring-boot:run

# (... and other services)
```

### Test the API
1. **Open Postman**
2. **Import:** PropertyListingPlatform.postman_collection.json
3. **Import:** PropertyListingPlatform.postman_environment.json
4. **Run:** Authentication → Register User
5. **Use:** JWT token auto-populates for subsequent requests

### Access Points
| Service | URL |
|---------|-----|
| API Gateway | http://localhost:8080 |
| Eureka Dashboard | http://localhost:8761 |
| Property Service Swagger | http://localhost:8081/swagger-ui.html |
| User Service Swagger | http://localhost:8082/swagger-ui.html |
| H2 Console (Property) | http://localhost:8081/h2-console |
| H2 Console (User) | http://localhost:8082/h2-console |

---

## Architecture

### System Design
```
┌─────────────────────────────────────────────┐
│         Browser / Postman Client            │
└────────────────────┬────────────────────────┘
                     │ HTTP REST
                     ▼
        ┌────────────────────────────┐
        │     API GATEWAY (8080)     │
        │ Route + Auth + CORS + FBK  │
        └────────┬───────────────────┘
                 │
     ┌───────────┼──────────┬──────────────┐
     │           │          │              │
     ▼           ▼          ▼              ▼
 ┌─────────┐┌─────────┐┌─────────┐┌────────────┐
 │Property ││  User   ││ Review  ││Notification│
 │Service  ││Service  ││Service  ││  Service   │
 │(8081)   ││(8082)   ││(8084)   ││   (8083)   │
 └────┬────┘└────┬────┘└────┬────┘└────┬───────┘
      │          │         │           │
      ▼          ▼         ▼           ▼
    H2 DB     H2 DB      H2 DB      H2 DB
   (props)   (users)  (reviews)  (notif)

    ↑         ↑          ↑          ↑
    └─────────┴──────────┴──────────┘
         ▲
         │ Service Registry
         │ & Discovery
    EUREKA SERVER (8761)
```

### Microservices

| Service | Port | Purpose | Key Features |
|---------|------|---------|--------------|
| **Eureka Server** | 8761 | Service Discovery | Auto-registration, health checks |
| **API Gateway** | 8080 | Single Entry Point | JWT auth, routing, CORS, circuit-breaker |
| **Property Service** | 8081 | Property CRUD | Search, filter, CRUD operations |
| **User Service** | 8082 | User & Auth | Registration, login, JWT tokens |
| **Review Service** | 8084 | Reviews & Ratings | Reviews, ratings, aggregation |
| **Notification Service** | 8083 | Alerts | Email/SMS notifications |

---

## ✨ Features

### 🔐 Authentication & Security
- ✅ User registration and login
- ✅ JWT token-based authentication
- ✅ Password hashing with BCrypt
- ✅ Stateless authentication
- ✅ Bearer token in Authorization header
- ✅ Token refresh capability

### 🏠 Property Management
- ✅ Create, Read, Update, Delete properties
- ✅ Search by city, price range, property type
- ✅ Detailed property information (bedrooms, images, agent details)
- ✅ Property availability status
- ✅ Image URL support

### ⭐ Reviews & Ratings
- ✅ Add reviews with ratings (1-5 stars)
- ✅ View all reviews for a property
- ✅ Calculate average ratings
- ✅ Edit and delete own reviews
- ✅ User authentication for reviews

### ❤️ Favorites
- ✅ Add properties to favorites
- ✅ View all favorite properties
- ✅ Remove from favorites
- ✅ Persistent storage

### 📧 Notifications
- ✅ Email notifications
- ✅ SMS alerts
- ✅ Notification status tracking
- ✅ User notification history
- ✅ Async queue processing

### 🏗️ Architecture
- ✅ Microservices architecture
- ✅ Service discovery with Eureka
- ✅ API Gateway with Spring Cloud Gateway
- ✅ Service-to-service communication
- ✅ Circuit breaker for resilience
- ✅ Docker containerization
- ✅ Database per service pattern

---

## 🛠️ Technology Stack

### Backend
- **Java 17** - Modern JVM language
- **Spring Boot 3.4.5** - Application framework
- **Spring Cloud 2024.0.1** - Microservices framework
  - Spring Cloud Gateway - Reactive API gateway
  - Spring Cloud Netflix Eureka - Service discovery
  - Spring Cloud OpenFeign - Service client
  - Spring Cloud Resilience4j - Circuit breaker
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - ORM and data access
- **Hibernate** - JPA implementation
- **JWT (jjwt 0.12.5)** - Token management
- **Validation** - Jakarta Bean Validation

### Database
- **H2 Database** - In-memory (default, no setup needed)
- **PostgreSQL** - Optional for production

### API Documentation
- **Springdoc OpenAPI** - Swagger UI & OpenAPI spec
- **Swagger UI** - Interactive API documentation

### Testing & API Client
- **JUnit 5** - Unit testing framework
- **Mockito** - Mocking framework
- **Postman** - API testing & documentation

### DevOps
- **Docker** - Containerization
- **Docker Compose** - Multi-container orchestration
- **Maven** - Build tool

---

## 📁 Project Structure

```
PropertyListing/
│
├── README.md                                    ← You are here
├── PROJECT_DOCUMENTATION.md                     ← Detailed documentation
├── SETUP_GUIDE.md                              ← Step-by-step setup
├── POSTMAN_SETUP.md                            ← Postman integration guide
│
├── pom.xml                                      ← Parent POM (multi-module)
├── docker-compose.yml                          ← Docker configuration
│
├── PropertyListingPlatform.postman_collection.json      ← Postman requests
├── PropertyListingPlatform.postman_environment.json     ← Postman variables
│
├── eureka-server/                              ← Service Discovery (Port 8761)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../EurekaServerApplication.java
│
├── api-gateway/                                ← API Gateway (Port 8080)
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/main/java/.../
│   │   ├── ApiGatewayApplication.java
│   │   ├── config/GatewayConfig.java           ← Routes configuration
│   │   ├── security/JwtAuthenticationFilter.java ← JWT validation
│   │   ├── exception/GlobalExceptionHandler.java
│   │   └── controller/GatewayFallbackController.java
│   └── src/main/resources/application.yml
│
├── property-service/                           ← Property CRUD (Port 8081)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── PropertyServiceApplication.java
│       ├── entity/Property.java
│       ├── repository/PropertyRepository.java
│       ├── service/PropertyService.java
│       ├── controller/PropertyController.java
│       ├── exception/ResourceNotFoundException.java
│       └── config/DataLoader.java              ← Sample data
│
├── user-service/                               ← Auth & Users (Port 8082)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── UserServiceApplication.java
│       ├── entity/User.java, Favorite.java
│       ├── repository/UserRepository.java
│       ├── service/UserService.java
│       ├── controller/UserController.java
│       ├── security/JwtUtil.java               ← JWT generation
│       ├── security/SecurityConfig.java
│       ├── dto/LoginRequest.java, RegisterRequest.java
│       └── exception/DuplicateUserException.java
│
├── review-service/                             ← Reviews (Port 8084)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── ReviewServiceApplication.java
│       ├── entity/Review.java
│       ├── repository/ReviewRepository.java
│       ├── service/ReviewService.java
│       ├── controller/ReviewController.java
│       ├── client/PropertyClient.java          ← Feign client
│       └── dto/ReviewDTO.java
│
├── notification-service/                       ← Email/SMS (Port 8083)
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/.../
│       ├── NotificationServiceApplication.java
│       ├── entity/Notification.java
│       ├── service/NotificationService.java
│       ├── controller/NotificationController.java
│       └── dto/EmailRequest.java
│
└── frontend/                                    ← (Optional) Web UI
    ├── index.html
    ├── app.js
    └── styles.css
```

---

## 🚀 Setup Instructions

### Option 1: Docker Compose (Recommended) ⭐

**Requirements:** Docker & Docker Compose

**Steps:**
```bash
# 1. Navigate to project
cd c:\Users\itzro\PropertyListing

# 2. Build and start all services
docker-compose up --build

# 3. Wait for all services to start (look for ✅ messages)

# 4. Access services:
#    Gateway: http://localhost:8080
#    Eureka:  http://localhost:8761
```

**To stop services:**
```bash
docker-compose down

# To remove all data
docker-compose down -v
```

### Option 2: Local Maven Development

**Requirements:** Java 17+, Maven 3.8+

**Steps:**

**Terminal 1 - Eureka Server:**
```bash
cd eureka-server
mvn spring-boot:run
```

**Terminal 2 - Property Service:**
```bash
cd property-service
mvn spring-boot:run
```

**Terminal 3 - User Service:**
```bash
cd user-service
mvn spring-boot:run
```

**Terminal 4 - Notification Service:**
```bash
cd notification-service
mvn spring-boot:run
```

**Terminal 5 - Review Service:**
```bash
cd review-service
mvn spring-boot:run
```

**Terminal 6 - API Gateway:**
```bash
cd api-gateway
mvn spring-boot:run
```

**Verify All Services:**
- Open http://localhost:8761/
- Should see all 6 services with status "UP"

### Option 3: PowerShell Script (Windows)

```powershell
# Automatic setup script
.\run_project.ps1

# Stop all services
.\stop_project.bat
```

---

## 📚 API Documentation

### Authentication Endpoints
```http
POST /api/auth/register
POST /api/auth/login
POST /api/auth/refresh
```

### Property Endpoints
```http
GET    /api/properties
GET    /api/properties/{id}
POST   /api/properties               (auth required)
PUT    /api/properties/{id}          (auth required)
DELETE /api/properties/{id}          (auth required)
GET    /api/properties/search        (query: city, minPrice, maxPrice)
```

### Review Endpoints
```http
POST   /api/reviews                  (auth required)
GET    /api/reviews/property/{id}
GET    /api/reviews/rating/{id}
PUT    /api/reviews/{id}             (auth required)
DELETE /api/reviews/{id}             (auth required)
```

### User Endpoints
```http
GET    /api/users/{id}               (auth required)
PUT    /api/users/{id}               (auth required)
DELETE /api/users/{id}               (auth required)
```

### Favorite Endpoints
```http
POST   /api/favorites                (auth required)
GET    /api/favorites                (auth required)
DELETE /api/favorites/{propertyId}   (auth required)
```

### Notification Endpoints
```http
POST   /api/notifications/email      (auth required)
POST   /api/notifications/sms        (auth required)
GET    /api/notifications/{id}
GET    /api/notifications/user/{id}
```

### Full Swagger Documentation
```
GET http://localhost:8080/v3/api-docs     (OpenAPI spec)
GET http://localhost:8080/swagger-ui.html (Swagger UI)
```

---

## 📮 Postman Testing

### Import Collections

**Step 1: Import Collection**
1. Open Postman
2. Click **File** → **Import**
3. Select `PropertyListingPlatform.postman_collection.json`
4. Click **Import**

**Step 2: Import Environment**
1. Click **File** → **Import**
2. Select `PropertyListingPlatform.postman_environment.json`
3. Click **Import**

**Step 3: Select Environment**
- Top right dropdown: Select **"Property Listing Platform"**

### Complete Test Workflow

**1. Register User**
- Collection: Authentication → Register User
- Click **Send**
- JWT token auto-populates in environment ✅

**2. Create Property**
- Collection: Property Service → Create Property
- Click **Send**
- Save property_id from response

**3. Get All Properties**
- Collection: Property Service → Get All Properties
- Verify your property is listed

**4. Add Review**
- Collection: Review Service → Create Review
- Click **Send**
- Your review is added

**5. Get Reviews**
- Collection: Review Service → Get Property Reviews
- View all reviews for the property

**6. Add to Favorites**
- Collection: Favorites → Add Favorite Property
- Property added to your favorites

See **POSTMAN_SETUP.md** for detailed guide.

---

## 🐳 Database

### Default: H2 In-Memory Database
- ✅ **No setup needed** - Starts automatically
- ✅ **No external dependencies** - Self-contained
- ✅ **Perfect for testing** - Data resets each restart
- ⚠️ **Data lost on restart** - Not persistent

### H2 Console Access
```
Property Service: http://localhost:8081/h2-console
User Service:     http://localhost:8082/h2-console

JDBC URL: jdbc:h2:mem:propertydb
Username: sa
Password: (empty)
```

---

## ✅ Health Checks

### Check Service Status
```bash
# Eureka Dashboard - See all services
http://localhost:8761/

# Gateway Health
http://localhost:8080/actuator/health

# Property Service Health
http://localhost:8081/actuator/health

# User Service Health
http://localhost:8082/actuator/health
```

---

## 🐛 Troubleshooting

### Problem: Connection refused on 8080
**Cause:** API Gateway not started  
**Solution:**
```bash
# Check if Eureka is running first
# Check Eureka dashboard: http://localhost:8761/
# Restart gateway and other services
```

### Problem: Services not registering with Eureka
**Cause:** Eureka server not started, or services started too early  
**Solution:**
```bash
# 1. Start Eureka server first
# 2. Wait 10-15 seconds
# 3. Then start other services
# 4. Verify at http://localhost:8761/
```

### Problem: JWT token empty
**Cause:** Register/Login not executed  
**Solution:**
```bash
# 1. Run: Authentication → Register User
# 2. Check response status is 200
# 3. Token auto-populates in environment
```

### Problem: 401 Unauthorized
**Cause:** Invalid or expired JWT token  
**Solution:**
```bash
# 1. Re-run: Authentication → Login User
# 2. Get fresh token
# 3. Environment updates automatically
```

### Problem: 404 Property Not Found
**Cause:** Property doesn't exist  
**Solution:**
```bash
# 1. Create property first (Create Property endpoint)
# 2. Note the property ID from response
# 3. Update {{property_id}} in Postman environment
```

### Problem: Docker image build fails
**Cause:** Docker daemon not running  
**Solution:**
```bash
# Windows: Start Docker Desktop
# Linux: sudo systemctl start docker
# Mac: open -a Docker
```

See **SETUP_GUIDE.md** for more troubleshooting.

---

## 📖 Documentation

| Document | Purpose |
|----------|---------|
| **README.md** | Quick start & overview (you are here) |
| **SETUP_GUIDE.md** | Detailed installation & configuration |
| **POSTMAN_SETUP.md** | API testing with Postman |
| **PROJECT_DOCUMENTATION.md** | Architecture, design patterns, tech stack |
| **Swagger UI** | Interactive API documentation |

---

## 🎓 University Project Checklist

- ✅ Microservices architecture implemented
- ✅ Service discovery with Eureka
- ✅ API Gateway pattern
- ✅ JWT authentication
- ✅ Database per service
- ✅ Docker containerization
- ✅ Comprehensive documentation
- ✅ Complete Postman collection
- ✅ Zero compilation errors
- ✅ Best practices followed
- ✅ Ready for demonstration

---

## 🚀 Next Steps

1. **Start Services**
   ```bash
   docker-compose up --build
   # or local Maven setup
   ```

2. **Open Postman**
   - Import collection & environment
   - Run Authentication → Register User

3. **Explore API**
   - Create properties
   - Add reviews
   - Manage favorites

4. **Check Documentation**
   - Read SETUP_GUIDE.md
   - Read POSTMAN_SETUP.md
   - Review PROJECT_DOCUMENTATION.md

5. **Verify Services**
   - Eureka: http://localhost:8761/
   - Gateway: http://localhost:8080/swagger-ui.html

---

**Status: ✅ Production Ready**

All code is clean, well-tested, and documented. Ready for university submission and demonstration.

---

*Last Updated: May 12, 2026*  
*Version: 1.0.0*  
*Status: Complete & Ready for Submission ✅*
