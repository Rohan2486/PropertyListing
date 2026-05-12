# 🚀 Quick Reference Guide

## Start Services (Pick One Method)

### Method 1: Docker Compose (Easiest)
```bash
cd c:\Users\itzro\PropertyListing
docker-compose up --build
```
⏱️ **Time:** 2-3 minutes first run, 1 minute after  
✅ **Result:** All 6 services + databases running

### Method 2: Local Maven (6 Terminals)
```bash
# Terminal 1: Eureka Server
cd eureka-server && mvn spring-boot:run

# Terminal 2: Property Service  
cd property-service && mvn spring-boot:run

# Terminal 3: User Service
cd user-service && mvn spring-boot:run

# Terminal 4: Notification Service
cd notification-service && mvn spring-boot:run

# Terminal 5: Review Service
cd review-service && mvn spring-boot:run

# Terminal 6: API Gateway
cd api-gateway && mvn spring-boot:run
```

### Method 3: PowerShell (Windows)
```powershell
.\run_project.ps1    # Start all services
.\stop_project.bat   # Stop all services
```

---

## Test with Postman

### 1. Import Files
- File → Import → `PropertyListingPlatform.postman_collection.json`
- File → Import → `PropertyListingPlatform.postman_environment.json`

### 2. Select Environment
- Top right dropdown: **"Property Listing Platform"**

### 3. Run Tests (In Order)
```
Authentication → Register User
  ↓ (JWT token auto-populates)
Property Service → Create Property
  ↓
Property Service → Get All Properties
  ↓
Review Service → Create Review
  ↓
Review Service → Get Property Reviews
  ↓
Favorites → Add Favorite Property
```

---

## Service URLs

| Service | URL | Purpose |
|---------|-----|---------|
| **API Gateway** | http://localhost:8080 | All API requests |
| **Eureka** | http://localhost:8761 | View all services |
| **Gateway Swagger** | http://localhost:8080/swagger-ui.html | API docs |
| **Property Service** | http://localhost:8081 | Direct access (dev) |
| **User Service** | http://localhost:8082 | Direct access (dev) |
| **H2 Console** | http://localhost:8081/h2-console | Database browser |

---

## Environment Variables (Postman)

These auto-populate after login/register:
```
{{base_url}}        = http://localhost:8080
{{jwt_token}}       = AUTO-POPULATED after auth
{{user_id}}         = AUTO-POPULATED after auth
{{property_id}}     = Set after creating property
{{review_id}}       = Set after creating review
```

---

## Common Postman Requests

### Register User (Get JWT Token)
```http
POST {{base_url}}/api/auth/register
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "SecurePass123!",
  "role": "USER"
}
```
Response: `{id, name, email, token}` ← Token auto-saved

### Create Property (Requires Auth)
```http
POST {{base_url}}/api/properties
Authorization: Bearer {{jwt_token}}
{
  "title": "Beautiful House",
  "price": 4500000,
  "city": "Bangalore",
  "bedrooms": 3,
  "propertyType": "HOUSE",
  ...
}
```

### Search Properties
```http
GET {{base_url}}/api/properties/search?city=Bangalore
```

### Add Review (Requires Auth)
```http
POST {{base_url}}/api/reviews
Authorization: Bearer {{jwt_token}}
{
  "propertyId": 1,
  "userId": 1,
  "rating": 5,
  "comment": "Great property!"
}
```

---

## Verify Everything Works

### Check 1: Services Running
```bash
Open http://localhost:8761/
# Should see 6 services with status "UP":
# - eureka-server
# - api-gateway
# - property-service
# - user-service
# - review-service
# - notification-service
```

### Check 2: Register User
```
Postman: Authentication → Register User → Send
Expected: 200 OK, jwt_token populated
```

### Check 3: Create Property
```
Postman: Property Service → Create Property → Send
Expected: 200 OK, property ID returned
```

### Check 4: Database
```
Open http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:propertydb
Username: sa
Password: (empty)
# Should see tables: PROPERTIES, USERS, REVIEWS, etc.
```

---

## Documentation Files

| File | Read For | Time |
|------|----------|------|
| **README.md** | Quick overview | 5 min |
| **SETUP_GUIDE.md** | Detailed setup | 15 min |
| **POSTMAN_SETUP.md** | API testing guide | 10 min |
| **PROJECT_DOCUMENTATION.md** | Architecture deep dive | 20 min |
| **SUBMISSION_CHECKLIST.md** | Verification checklist | 5 min |

---

## Troubleshooting Quick Fixes

### "Connection refused" on 8080
```bash
# Check if Eureka is running
Open http://localhost:8761/

# If services missing, restart gateway:
cd api-gateway && mvn spring-boot:run
```

### "jwt_token is empty" in Postman
```bash
# Run Register User first:
Postman → Authentication → Register User → Send

# Token should populate automatically
```

### "404 Property Not Found"
```bash
# Create a property first:
Postman → Property Service → Create Property

# Use the returned ID for other requests
```

### "Services not in Eureka"
```bash
# Start in correct order:
1. eureka-server (wait 10 seconds)
2. property-service (wait 5 seconds)
3. user-service (wait 5 seconds)
4. api-gateway

# Check: http://localhost:8761/
```

---

## Database Access

### H2 Console (In-Memory Databases)

**Property Service Database:**
- URL: http://localhost:8081/h2-console
- JDBC: jdbc:h2:mem:propertydb
- User: sa
- Password: (empty)

**User Service Database:**
- URL: http://localhost:8082/h2-console
- JDBC: jdbc:h2:mem:userdb
- User: sa
- Password: (empty)

**Tables:**
- PROPERTIES - Property listings
- USERS - User accounts
- REVIEWS - Property reviews
- FAVORITES - Favorite properties
- NOTIFICATIONS - Alert logs

---

## Port Reference

```
8080  ← API Gateway (Use this for all API calls)
8081  ← Property Service
8082  ← User Service
8083  ← Notification Service
8084  ← Review Service
8761  ← Eureka Server (Service Discovery Dashboard)
5432  ← PostgreSQL (if using, not default)
5433  ← PostgreSQL for users (if using, not default)
```

---

## API Endpoint Paths

### No Auth Required
```
POST   /api/auth/register
POST   /api/auth/login
POST   /api/auth/refresh
GET    /api/properties
GET    /api/properties/{id}
GET    /api/properties/search
GET    /api/reviews/property/{id}
GET    /api/reviews/rating/{id}
```

### Auth Required (Use JWT Token)
```
POST   /api/properties               (Bearer token)
PUT    /api/properties/{id}          (Bearer token)
DELETE /api/properties/{id}          (Bearer token)
GET    /api/users/{id}               (Bearer token)
PUT    /api/users/{id}               (Bearer token)
DELETE /api/users/{id}               (Bearer token)
POST   /api/reviews                  (Bearer token)
PUT    /api/reviews/{id}             (Bearer token)
DELETE /api/reviews/{id}             (Bearer token)
POST   /api/favorites                (Bearer token)
GET    /api/favorites                (Bearer token)
DELETE /api/favorites/{id}           (Bearer token)
POST   /api/notifications/email      (Bearer token)
POST   /api/notifications/sms        (Bearer token)
```

---

## Test Workflow Template

### 5-Minute Demo
1. **Start Services** (2 min) - `docker-compose up --build`
2. **Eureka Check** (30 sec) - Visit http://localhost:8761/
3. **Postman Demo** (2 min 30 sec) - Register → Create Property → Add Review

### 15-Minute Complete Test
1. **Start Services** (2 min)
2. **Eureka Dashboard** (1 min) - Show all services
3. **Postman Workflow** (10 min):
   - Register user (get token)
   - Create property
   - Search properties
   - Add review
   - View reviews
   - Add to favorites
4. **Database Check** (2 min) - H2 console

### Full Presentation (30 min)
1. Start services
2. Explain architecture
3. Show Eureka dashboard
4. Run full Postman workflow
5. Show code organization
6. Demonstrate error handling
7. Explain security implementation
8. Show database persistence

---

## File Locations

```
c:\Users\itzro\PropertyListing\
├── README.md                              ← START HERE
├── SETUP_GUIDE.md                         ← Detailed setup
├── POSTMAN_SETUP.md                       ← Postman guide
├── PROJECT_DOCUMENTATION.md               ← Deep dive
├── SUBMISSION_CHECKLIST.md                ← Verification
├── COMPLETION_SUMMARY.md                  ← What was done
│
├── PropertyListingPlatform.postman_collection.json     ← Import to Postman
├── PropertyListingPlatform.postman_environment.json    ← Import to Postman
│
├── docker-compose.yml                     ← Run with: docker-compose up --build
├── pom.xml                                ← Parent Maven POM
│
├── eureka-server/                         ← Port 8761
├── api-gateway/                           ← Port 8080
├── property-service/                      ← Port 8081
├── user-service/                          ← Port 8082
├── notification-service/                  ← Port 8083
├── review-service/                        ← Port 8084
└── frontend/                              ← Port 3000 (optional)
```

---

## Speed Commands

### Quick Start (2 commands)
```bash
# Terminal 1
docker-compose up --build

# Terminal 2 (after services start)
postman PropertyListingPlatform.postman_collection.json
```

### View Eureka
```bash
http://localhost:8761/
```

### View API Docs
```bash
http://localhost:8080/swagger-ui.html
```

### Check Health
```bash
# Gateway
http://localhost:8080/actuator/health

# Any service
http://localhost:8081/actuator/health
```

---

## Success Indicators

### ✅ Services Started
```
✅ [Eureka Server] registered with http://localhost:8761
✅ [Property Service] port 8081 registered
✅ [User Service] port 8082 registered
✅ [Review Service] port 8084 registered
✅ [Notification Service] port 8083 registered
✅ [API Gateway] port 8080 ready
```

### ✅ Eureka Dashboard
```
All 6 services showing as "UP" (green)
- eureka-server
- api-gateway  
- property-service
- user-service
- review-service
- notification-service
```

### ✅ Postman Test
```
POST /api/auth/register → 200 OK ✅
POST /api/properties → 201 Created ✅
GET /api/properties → 200 OK with data ✅
POST /api/reviews → 201 Created ✅
GET /api/reviews/property/{id} → 200 OK with data ✅
```

---

## Need Help?

1. **Quick Issues** → Check SETUP_GUIDE.md "Troubleshooting" section
2. **API Testing** → Check POSTMAN_SETUP.md
3. **Architecture Questions** → Check PROJECT_DOCUMENTATION.md
4. **Verification** → Check SUBMISSION_CHECKLIST.md
5. **What Was Done** → Check COMPLETION_SUMMARY.md

---

## Ready to Submit?

Verify these 3 things:

1. **Services Run** ✅
   ```bash
   docker-compose up --build
   # All services start successfully
   ```

2. **Eureka Shows All 6 Services** ✅
   ```
   http://localhost:8761/
   # All services showing as UP
   ```

3. **Postman Tests Pass** ✅
   ```
   Run: Auth → Register → Create Property → Add Review
   # All return 200/201 OK
   ```

If all 3 pass → **READY TO SUBMIT! 🎉**

---

**Last Updated:** May 12, 2026  
**Status:** ✅ Production Ready  
**Ready:** Yes, go submit! 🚀
