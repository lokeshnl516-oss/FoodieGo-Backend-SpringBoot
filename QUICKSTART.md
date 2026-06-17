# FoodieGo REST API - Quick Start Guide

## What Changed from MVC to REST API

The project has been fully converted from Spring MVC (Thymeleaf templates) to a modern REST API architecture:

### Key Changes:
- **@Controller** → **@RestController** (returns JSON, not HTML)
- **Sessions** → **JWT Tokens** (stateless authentication)
- **Thymeleaf templates** → Removed (no UI in backend)
- **Form submissions** → **REST endpoints** with JSON payloads
- **Server-side redirects** → HTTP status codes + JSON responses

---

## Setup Instructions

### Step 1: Configure Database
```bash
# Create MySQL database
mysql -u root -p
CREATE DATABASE foodiego;
```

### Step 2: Update Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foodiego
spring.datasource.username=root
spring.datasource.password=your_password

# Important: Change JWT secret in production!
jwt.secret=your-secret-key-minimum-256-bits-recommended
jwt.expiration=86400000
```

### Step 3: Run the Application
```bash
# Using Maven
mvn clean install
mvn spring-boot:run

# OR using Java directly
java -jar target/foodiego-canteen-1.0.0.jar
```

Application starts on: `http://localhost:8080`

---

## First API Call

### 1. Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "phone": "9876543210",
    "password": "password123"
  }'
```

### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

Response contains JWT token:
```json
{
  "data": {
    "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...",
    "userType": "USER"
  }
}
```

### 3. Use Token for Protected Endpoints
```bash
curl -X GET http://localhost:8080/api/user/profile \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9..."
```

---

## API Endpoints Overview

### Public Endpoints (No token required)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login
- `POST /api/auth/admin-login` - Admin login
- `GET /api/food-items` - Get all food items
- `GET /api/food-items/{id}` - Get single item
- `GET /api/food-items/category/{name}` - Get by category

### User Endpoints (Requires USER token)
- `GET /api/user/profile` - Get profile
- `GET /api/user/orders` - Get my orders
- `GET /api/user/orders/{id}` - Get order details
- `POST /api/user/orders` - Create new order

### Admin Endpoints (Requires ADMIN token)
- `GET /api/admin/dashboard` - Dashboard stats
- `GET /api/admin/food-items` - All food items
- `POST /api/admin/food-items` - Create item
- `PUT /api/admin/food-items/{id}` - Update item
- `DELETE /api/admin/food-items/{id}` - Delete item
- `GET /api/admin/orders` - All orders
- `PUT /api/admin/orders/{id}/status` - Update status

---

## Default Admin Credentials

For testing admin features:
```
Email: admin@foodiego.com
Password: admin123
```

---

## Project Structure

```
foodiego-springboot/
├── src/main/java/com/foodiego/
│   ├── controller/           # REST Controllers
│   │   ├── AuthController.java
│   │   ├── UserRestController.java
│   │   ├── AdminRestController.java
│   │   └── FoodItemController.java
│   ├── entity/              # JPA Entities
│   ├── dto/                 # Data Transfer Objects (8 classes)
│   ├── service/             # Business Logic
│   ├── repository/          # Spring Data JPA Repositories
│   ├── security/            # JWT & Security
│   │   ├── JwtUtil.java
│   │   └── JwtFilter.java
│   ├── exception/           # Global Exception Handler
│   └── config/              # Spring Configuration
├── src/main/resources/
│   ├── application.properties
│   └── schema.sql
└── pom.xml                 # Maven dependencies
```

---

## What You Can Build With This API

This REST API can be used by:
1. **Frontend Applications** (React, Angular, Vue.js)
2. **Mobile Apps** (Android, iOS)
3. **Web Clients** (any framework)
4. **Third-party integrations**

---

## Testing with Postman

1. **Create Workspace** → Import REST_API_DOCUMENTATION.md
2. **Set up Environment Variables**:
   - `base_url`: http://localhost:8080/api
   - `token`: (auto-populated after login)
3. **Test each endpoint** with provided examples
4. **Check response status codes** (200, 201, 400, 401, 404, 500)

---

## Key Features

✓ **JWT Authentication** - Stateless, secure token-based auth  
✓ **Role-Based Access** - USER and ADMIN roles  
✓ **Exception Handling** - Global error responses  
✓ **Validation** - Input validation on all endpoints  
✓ **CORS Support** - Frontend-friendly configuration  
✓ **Database JPA** - Automatic relationship mapping  
✓ **Password Encryption** - BCrypt hashing  
✓ **Consistent Responses** - Unified API response format  

---

## Troubleshooting

### Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Database Connection Error
- Check MySQL is running
- Verify database credentials
- Ensure database `foodiego` exists

### JWT Token Errors
- Token expired? Login again
- Missing "Bearer " prefix in Authorization header?
- Sending wrong token format?

---

## Next Steps

1. Deploy to production (change JWT secret!)
2. Build frontend application
3. Implement additional features (notifications, reports)
4. Add API rate limiting
5. Setup CI/CD pipeline

---

## Documentation Files

- `REST_API_DOCUMENTATION.md` - Complete API reference
- `README.md` - General project information
- `QUICKSTART.md` - This file

---

Enjoy building with FoodieGo REST API!
