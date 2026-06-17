# FoodieGo - Smart Canteen Pre-Order System (Spring Boot)

A modern web application built with Spring Boot 3.1+ and MySQL for managing canteen food orders.

## Project Structure

```
foodiego-springboot/
├── pom.xml                           # Maven configuration
├── README.md                         # This file
├── src/
│   ├── main/
│   │   ├── java/com/foodiego/
│   │   │   ├── FoodiegoApplication.java       # Main Spring Boot class
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java        # Security & Password encryption
│   │   │   │   └── MvcConfig.java             # MVC configuration
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java        # Auth endpoints
│   │   │   │   ├── UserController.java        # User order endpoints
│   │   │   │   ├── AdminController.java       # Admin management
│   │   │   │   └── HomeController.java        # Home page
│   │   │   ├── entity/
│   │   │   │   ├── User.java                  # User entity
│   │   │   │   ├── Admin.java                 # Admin entity
│   │   │   │   ├── FoodItem.java              # Food item entity
│   │   │   │   ├── Order.java                 # Order entity
│   │   │   │   └── OrderItem.java             # Order items
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java        # User data access
│   │   │   │   ├── AdminRepository.java       # Admin data access
│   │   │   │   ├── FoodItemRepository.java    # Food item access
│   │   │   │   ├── OrderRepository.java       # Order access
│   │   │   │   └── OrderItemRepository.java   # Order item access
│   │   │   └── service/
│   │   │       ├── UserService.java           # User business logic
│   │   │       ├── AdminService.java          # Admin business logic
│   │   │       ├── FoodItemService.java       # Food item logic
│   │   │       └── OrderService.java          # Order management logic
│   │   └── resources/
│   │       ├── application.properties         # Spring Boot config
│   │       ├── schema.sql                     # Database schema
│   │       └── templates/
│   │           ├── index.html                 # Home page
│   │           ├── auth/
│   │           │   ├── login.html             # User login
│   │           │   ├── register.html          # User registration
│   │           │   └── admin-login.html       # Admin login
│   │           ├── user/
│   │           │   ├── menu.html              # Food menu
│   │           │   ├── cart.html              # Shopping cart
│   │           │   └── orders.html            # Order history
│   │           ├── admin/
│   │           │   ├── dashboard.html         # Admin dashboard
│   │           │   ├── manage-items.html      # Item management
│   │           │   └── manage-orders.html     # Order management
│   │           └── static/
│   │               └── css/
│   │                   └── style.css          # Global styles
│   └── test/                                  # Test files
└── target/                                    # Compiled output
```

## Technology Stack

- **Backend:** Spring Boot 3.1.5
- **Database:** MySQL 8.0+
- **ORM:** Spring Data JPA
- **Security:** Spring Security + BCrypt
- **View:** Thymeleaf Template Engine
- **Build Tool:** Maven
- **Java Version:** 17+

## Prerequisites

- Java 17 or higher
- MySQL Server 8.0+
- Maven 3.8+
- IDE (IntelliJ IDEA or VS Code)

## Setup Instructions

### 1. Clone or Extract Project
```bash
cd foodiego-springboot
```

### 2. Create MySQL Database
```sql
CREATE DATABASE foodiego;
USE foodiego;
```

### 3. Update Database Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foodiego
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Build Project
```bash
mvn clean install
```

### 5. Run Application
```bash
mvn spring-boot:run
```

Or:
```bash
java -jar target/foodiego-canteen-1.0.0.jar
```

### 6. Access Application
- **Home:** http://localhost:8080/
- **User Login:** http://localhost:8080/auth/login
- **Admin Login:** http://localhost:8080/auth/admin-login

### 7. Default Admin Credentials
- **Email:** admin@foodiego.com
- **Password:** admin123

## API Endpoints

### Authentication
- `GET /auth/login` - Show login page
- `POST /auth/login` - User login
- `GET /auth/register` - Show registration page
- `POST /auth/register` - User registration
- `GET /auth/admin-login` - Show admin login
- `POST /auth/admin-login` - Admin login
- `GET /auth/logout` - Logout (clears session)

### User Endpoints
- `GET /user/menu` - View food menu
- `POST /user/add-to-cart` - Add item to cart
- `GET /user/cart` - View shopping cart
- `POST /user/place-order` - Place order
- `GET /user/orders` - View order history

### Admin Endpoints
- `GET /admin/dashboard` - Admin dashboard
- `GET /admin/manage-items` - View food items
- `POST /admin/add-item` - Add new food item
- `POST /admin/update-item/{id}` - Update food item
- `GET /admin/delete-item/{id}` - Delete food item
- `GET /admin/manage-orders` - View all orders
- `POST /admin/update-order-status/{id}` - Update order status
- `GET /admin/order-details/{id}` - View order details

## Database Schema

### Users Table
- `user_id` - Primary key
- `email` - Unique email address
- `password` - BCrypt encrypted password
- `name` - Full name
- `phone` - Phone number (10 digits)
- `created_at` - Timestamp

### Admins Table
- `admin_id` - Primary key
- `email` - Unique email
- `password` - BCrypt encrypted
- `name` - Admin name

### Food Items Table
- `item_id` - Primary key
- `name` - Item name
- `category` - Food category
- `description` - Item description
- `price` - Item price
- `is_available` - Availability flag

### Orders Table
- `order_id` - Primary key
- `user_id` - Foreign key to users
- `total_amount` - Order total
- `status` - Order status (PENDING, CONFIRMED, etc.)
- `order_date` - Order timestamp
- `delivery_date` - Expected delivery date

### Order Items Table
- `order_item_id` - Primary key
- `order_id` - Foreign key to orders
- `item_id` - Foreign key to food_items
- `quantity` - Item quantity
- `price` - Item price at time of order

## Features

✅ User Registration & Authentication
✅ Food Menu Display with Categories
✅ Shopping Cart Management
✅ Order Placement & Tracking
✅ Order History with Status
✅ Admin Dashboard with Statistics
✅ Food Item Management (CRUD)
✅ Order Management & Status Updates
✅ Session-based Authentication
✅ Password Encryption with BCrypt
✅ Responsive Design

## Security Features

- BCrypt password hashing
- Session-based authentication
- CSRF protection (built-in with Thymeleaf)
- SQL injection prevention (JPA parameterized queries)
- Input validation on forms

## Testing

Run tests with:
```bash
mvn test
```

## Troubleshooting

### Database Connection Error
- Verify MySQL is running
- Check database credentials in `application.properties`
- Ensure `foodiego` database exists

### Template Not Found
- Check template files in `src/main/resources/templates/`
- Verify Thymeleaf template names match controller returns

### Port Already in Use
Change port in `application.properties`:
```properties
server.port=8081
```

## Deployment

### Package as JAR
```bash
mvn clean package
```

### Deploy to Server
1. Copy `target/foodiego-canteen-1.0.0.jar` to server
2. Ensure MySQL is configured
3. Run: `java -jar foodiego-canteen-1.0.0.jar`

### Environment Variables
Create `application-prod.properties` for production:
```properties
spring.datasource.url=jdbc:mysql://prod-server:3306/foodiego
spring.datasource.username=prod_user
spring.datasource.password=prod_password
spring.jpa.hibernate.ddl-auto=validate
```

Run with: `java -jar app.jar --spring.profiles.active=prod`

## Future Enhancements

- Payment gateway integration
- Email notifications for orders
- User reviews and ratings
- Promo codes and discounts
- Analytics dashboard
- Mobile app version
- Real-time order notifications

## Support

For issues or questions, create an issue in the project repository.

## License

This project is open source and available under the MIT License.
