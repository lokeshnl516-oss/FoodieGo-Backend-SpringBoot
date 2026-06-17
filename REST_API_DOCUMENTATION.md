# FoodieGo REST API Documentation

## Overview
Complete REST API for FoodieGo Smart Canteen Pre-Order System with JWT authentication, built with Spring Boot 3.1.5

## Base URL
```
http://localhost:8080/api
```

## Authentication
All protected endpoints require JWT token in Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

---

## Authentication Endpoints

### 1. User Registration
**POST** `/auth/register`
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "9876543210",
  "password": "password123"
}
```
**Response (201)**
```json
{
  "statusCode": 201,
  "message": "User registered successfully",
  "data": {
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "9876543210"
  },
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 2. User Login
**POST** `/auth/login`
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```
**Response (200)**
```json
{
  "statusCode": 200,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "userId": 1,
    "email": "john@example.com",
    "userType": "USER"
  },
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 3. Admin Login
**POST** `/auth/admin-login`
```json
{
  "email": "admin@foodiego.com",
  "password": "admin123"
}
```
**Response (200)**
```json
{
  "statusCode": 200,
  "message": "Admin login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "userId": 1,
    "email": "admin@foodiego.com",
    "userType": "ADMIN"
  },
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## Food Items Endpoints (Public)

### 4. Get All Food Items
**GET** `/food-items`

**Response (200)**
```json
{
  "statusCode": 200,
  "message": "Food items retrieved",
  "data": [
    {
      "itemId": 1,
      "name": "Biryani",
      "category": "Main Course",
      "description": "Delicious Biryani",
      "price": 150.0,
      "isAvailable": true
    }
  ],
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 5. Get Food Item by ID
**GET** `/food-items/{itemId}`

### 6. Get Food Items by Category
**GET** `/food-items/category/{category}`

---

## User Endpoints (Protected - Requires USER role)

### 7. Get User Profile
**GET** `/user/profile`

**Headers**
```
Authorization: Bearer <token>
```

### 8. Get User Orders
**GET** `/user/orders`

**Headers**
```
Authorization: Bearer <token>
```

**Response (200)**
```json
{
  "statusCode": 200,
  "message": "Orders retrieved",
  "data": [
    {
      "orderId": 1,
      "userId": 1,
      "totalAmount": 450.0,
      "status": "PENDING",
      "createdAt": "2024-01-15T10:30:00",
      "updatedAt": "2024-01-15T10:30:00",
      "items": [
        {
          "itemId": 1,
          "itemName": "Biryani",
          "quantity": 3,
          "price": 150.0
        }
      ]
    }
  ],
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 9. Get Order by ID
**GET** `/user/orders/{orderId}`

### 10. Create Order
**POST** `/user/orders`

**Headers**
```
Authorization: Bearer <token>
Content-Type: application/json
```

**Request Body**
```json
{
  "items": [
    {
      "itemId": 1,
      "quantity": 2
    },
    {
      "itemId": 2,
      "quantity": 1
    }
  ]
}
```

**Response (201)**
```json
{
  "statusCode": 201,
  "message": "Order created successfully",
  "data": {
    "orderId": 1,
    "userId": 1,
    "totalAmount": 450.0,
    "status": "PENDING",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00",
    "items": [...]
  },
  "success": true,
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## Admin Endpoints (Protected - Requires ADMIN role)

### 11. Get Dashboard Stats
**GET** `/admin/dashboard`

**Headers**
```
Authorization: Bearer <token>
```

### 12. Get All Food Items (Admin)
**GET** `/admin/food-items`

### 13. Create Food Item
**POST** `/admin/food-items`

**Headers**
```
Authorization: Bearer <token>
Content-Type: application/json
```

**Request Body**
```json
{
  "name": "Pani Puri",
  "category": "Appetizer",
  "description": "Street food special",
  "price": 50.0,
  "isAvailable": true
}
```

### 14. Update Food Item
**PUT** `/admin/food-items/{itemId}`

**Headers**
```
Authorization: Bearer <token>
Content-Type: application/json
```

**Request Body**
```json
{
  "name": "Updated Pani Puri",
  "category": "Appetizer",
  "description": "Updated description",
  "price": 60.0,
  "isAvailable": true
}
```

### 15. Delete Food Item
**DELETE** `/admin/food-items/{itemId}`

### 16. Get All Orders (Admin)
**GET** `/admin/orders`

### 17. Update Order Status
**PUT** `/admin/orders/{orderId}/status?status=COMPLETED`

**Query Parameters**
- `status`: PENDING, COMPLETED, CANCELLED

**Response (200)**
```json
{
  "statusCode": 200,
  "message": "Order status updated",
  "data": {
    "orderId": 1,
    "userId": 1,
    "totalAmount": 450.0,
    "status": "COMPLETED",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:35:00",
    "items": [...]
  },
  "success": true,
  "timestamp": "2024-01-15T10:35:00"
}
```

---

## Error Responses

### 400 Bad Request
```json
{
  "statusCode": 400,
  "message": "Validation failed or invalid input",
  "success": false,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 401 Unauthorized
```json
{
  "statusCode": 401,
  "message": "Invalid credentials or missing token",
  "success": false,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 404 Not Found
```json
{
  "statusCode": 404,
  "message": "Resource not found",
  "success": false,
  "timestamp": "2024-01-15T10:30:00"
}
```

### 500 Internal Server Error
```json
{
  "statusCode": 500,
  "message": "An unexpected error occurred",
  "success": false,
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## Setup & Running

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.6+

### Configuration
1. Create database:
```sql
CREATE DATABASE foodiego;
```

2. Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foodiego
spring.datasource.username=root
spring.datasource.password=your_password
jwt.secret=your-secret-key-change-in-production
jwt.expiration=86400000
```

3. Run application:
```bash
mvn spring-boot:run
```

4. Application will start on `http://localhost:8080`

---

## Default Credentials

**Admin User**
- Email: admin@foodiego.com
- Password: admin123

---

## Testing with Postman

1. Register a user
2. Login to get JWT token
3. Use token in Authorization header for protected endpoints
4. Test admin features with admin credentials

---

## CORS Configuration
The API supports CORS requests from all origins with the following methods:
- GET, POST, PUT, DELETE, OPTIONS

---

## API Features
- JWT Token-based authentication
- Role-based access control (USER, ADMIN)
- Comprehensive error handling
- Validation for all inputs
- Consistent JSON response format
- Password encryption with BCrypt
- Database relationships enforced at entity level
