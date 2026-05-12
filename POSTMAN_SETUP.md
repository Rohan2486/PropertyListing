# 📮 Postman Integration Guide

## Overview

This guide helps you import and test the Property Listing Platform API using Postman.

## Prerequisites

1. **Postman Installation** - Download from https://www.postman.com/downloads/
2. **Running Services** - Start the services using one of these methods:
   - Docker Compose: `docker-compose up --build`
   - Or run services individually (see SETUP_GUIDE.md)

## Step 1: Import the Collection

### Method A: Import from File (Recommended)
1. Open **Postman**
2. Click **File → Import** (or use Ctrl+O)
3. Select **File** tab
4. Navigate to `PropertyListingPlatform.postman_collection.json`
5. Click **Import**

### Method B: Import from Link
If shared via link, paste the URL in the **Link** tab during import.

## Step 2: Import the Environment

1. In Postman, click the **Settings** icon (gear) in top right
2. Select **Environments**
3. Click **Import**
4. Select `PropertyListingPlatform.postman_environment.json`
5. Click **Open**

## Step 3: Select Environment

1. In the **Environment** dropdown (top right), select **"Property Listing Platform"**
2. Your variables are now available: `{{base_url}}`, `{{jwt_token}}`, etc.

## Step 4: Testing Workflow

### ✅ Complete Flow (Recommended)

**1. Start Fresh (Clear Tokens)**
```
No action needed - tokens in environment are initially empty
```

**2. Register a New User**
- Open **Authentication → Register User**
- Modify the JSON body if desired (optional):
  ```json
  {
    "name": "Your Name",
    "email": "your.email@example.com",
    "password": "SecurePass123!",
    "role": "USER"
  }
  ```
- Click **Send**
- Check the response - `jwt_token` and `user_id` auto-populate in environment

**3. Authenticate Existing User**
- Use **Authentication → Login User**
- Same auto-population of JWT token

**4. Create a Property**
- Navigate to **Property Service → Create Property**
- Click **Send**
- `property_id` appears in response
- Save the ID or update `{{property_id}}` in environment

**5. Get All Properties**
- Use **Property Service → Get All Properties**
- Verify your created property is listed

**6. Add a Review**
- Use **Review Service → Add Review**
- Ensure `{{property_id}}` is set correctly
- Click **Send**

**7. Get Property Reviews**
- Use **Review Service → Get Reviews by Property**
- See all reviews for that property

## Endpoints Organized by Service

### 🔐 Authentication (No token required initially)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user
- `POST /api/auth/refresh` - Refresh JWT token

### 🏠 Property Service
- `POST /api/properties` - Create property (requires auth)
- `GET /api/properties` - Get all properties
- `GET /api/properties/{id}` - Get property by ID
- `PUT /api/properties/{id}` - Update property (requires auth)
- `DELETE /api/properties/{id}` - Delete property (requires auth)
- `GET /api/properties/search` - Search properties (query params: city, type, minPrice, maxPrice)

### 👤 User Service
- `POST /api/users` - Create user
- `GET /api/users/{id}` - Get user profile
- `PUT /api/users/{id}` - Update user profile (requires auth)
- `DELETE /api/users/{id}` - Delete user account (requires auth)

### ⭐ Favorites
- `POST /api/favorites` - Add property to favorites (requires auth)
- `GET /api/favorites` - Get all favorite properties (requires auth)
- `DELETE /api/favorites/{propertyId}` - Remove from favorites (requires auth)

### ⭐ Review Service
- `POST /api/reviews` - Add review (requires auth)
- `GET /api/reviews/property/{propertyId}` - Get reviews for property
- `GET /api/reviews/rating/{propertyId}` - Get average rating
- `PUT /api/reviews/{reviewId}` - Update review (requires auth)
- `DELETE /api/reviews/{reviewId}` - Delete review (requires auth)

### 📧 Notification Service
- `POST /api/notifications/email` - Send email notification
- `GET /api/notifications/{notificationId}` - Get notification status
- `GET /api/notifications/user/{userId}` - Get user's notifications

## Environment Variables Reference

| Variable | Description | Auto-Populated |
|----------|-------------|-----------------|
| `{{base_url}}` | API Gateway URL (http://localhost:8080) | ❌ |
| `{{jwt_token}}` | JWT token for authenticated requests | ✅ After login/register |
| `{{user_id}}` | Current user ID | ✅ After login/register |
| `{{property_id}}` | Property ID for testing | ✅ After create property |
| `{{review_id}}` | Review ID for testing | ✅ After add review |
| `{{email}}` | Test user email | ❌ |
| `{{password}}` | Test user password | ❌ |

## Troubleshooting

### ❌ "jwt_token is empty" Error
**Solution:** 
1. Run **Authentication → Register User** or **Login User** first
2. Verify the response status is 200 (OK)
3. Check that the response contains `token` field
4. Token auto-populates in environment

### ❌ 401 Unauthorized
**Cause:** JWT token is invalid or expired
**Solution:**
1. Re-run **Authentication → Login User**
2. Ensure environment has the new `jwt_token`

### ❌ 404 Not Found
**Cause:** Property/Review/User doesn't exist
**Solution:**
1. Create the resource first
2. Update `{{property_id}}` or `{{user_id}}` in environment
3. Or modify the endpoint URL with a valid ID

### ❌ Connection Refused (Port 8080)
**Cause:** API Gateway not running
**Solution:**
1. Start services: `docker-compose up --build`
2. Or run individually: `mvn spring-boot:run` in each service folder
3. Wait 30-60 seconds for services to register with Eureka

### ❌ "Service not found" in Gateway
**Cause:** Microservice didn't register with Eureka
**Solution:**
1. Check service startup logs - look for "Registered with Eureka"
2. Verify Eureka dashboard: http://localhost:8761/
3. Ensure all services are in **UP** status
4. Restart services if needed

## Testing Tips

### 💡 Save Test Data
1. After each successful request, copy the important IDs
2. Update environment variables manually if auto-population doesn't work
3. This makes subsequent tests faster

### 💡 Chain Tests Together
1. Use **Tests** tab in Postman
2. Add scripts like:
   ```javascript
   if (pm.response.code === 200) {
       var jsonData = pm.response.json();
       pm.environment.set("property_id", jsonData.id);
   }
   ```

### 💡 Test Validation
Use **Tests** tab to verify response:
```javascript
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Response has required fields", function () {
    pm.expect(pm.response.json()).to.have.property("id");
    pm.expect(pm.response.json()).to.have.property("title");
});
```

## Example Test Scenarios

### Scenario 1: Complete User Journey
1. Register → Get JWT token
2. Create property → Get property ID
3. Search properties → Find your property
4. Add to favorites → Confirm addition
5. Add review → Rate property
6. View reviews → Confirm review added

### Scenario 2: Authentication Flow
1. Register new user → Auto-get token
2. Try request with expired token → Get 401
3. Login again → Get new token
4. Repeat request → Success with new token

### Scenario 3: Property Management
1. Create property (authenticated)
2. Get all properties (public)
3. Get specific property details (public)
4. Update property (only as owner/admin)
5. Search by city/price (public)

## Postman Features Used

### Pre-request Scripts
```javascript
// Set variables before request
pm.environment.set("timestamp", new Date().getTime());
```

### Tests Scripts
```javascript
// Validate response and set variables
if (pm.response.code === 200) {
    pm.environment.set("jwt_token", pm.response.json().token);
}
```

### Variables
- **Collection Variables** - Shared across all requests in collection
- **Environment Variables** - Shared across multiple collections
- **Local Variables** - Used only in current request

## API Response Format

All endpoints return JSON with standard format:

### Success Response (200 OK)
```json
{
  "id": 1,
  "title": "Beautiful House",
  "price": 4500000,
  "city": "Bangalore",
  ...
}
```

### Error Response (4xx/5xx)
```json
{
  "timestamp": "2026-05-12T12:00:00.000Z",
  "status": 400,
  "message": "Validation failed",
  "error": "Bad Request"
}
```

## Monitoring & Debugging

### Check Service Health
```
GET http://localhost:8761/  (Eureka Dashboard)
GET http://localhost:8080/actuator/health  (Gateway health)
GET http://localhost:8081/actuator/health  (Property Service health)
```

### View Gateway Routes
In gateway response headers, look for routing information.

### Check Logs
- Docker: `docker logs api-gateway`
- Or run terminal: Watch console output

## Next Steps

1. ✅ Import collection and environment
2. ✅ Start the services
3. ✅ Test authentication flow
4. ✅ Test CRUD operations
5. ✅ Test search and filtering
6. ✅ Review error handling

## Support

For issues:
1. Check SETUP_GUIDE.md for service startup
2. Review API logs
3. Verify all services are registered in Eureka (http://localhost:8761/)
4. Ensure environment variables are correct

---

**Happy Testing! 🚀**
