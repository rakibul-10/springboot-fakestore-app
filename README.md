# FakeStore API - Full Stack Online Storefront

## 📋 Project Overview

A complete, production-ready full-stack online storefront application built with:
- **Backend:** Spring Boot 3.2.0 with Spring Security, JWT Authentication
- **Frontend:** Vanilla HTML5, CSS3, JavaScript (Fetch API)
- **Data Source:** FakeStoreAPI (https://fakestoreapi.com/)

This project demonstrates enterprise-level architecture patterns, CORS configuration, pagination, filtering, and CRUD operations.

---

## 🏗️ Project Structure

```
FakeStoreAPI/
├── backend/
│   ├── src/main/java/com/fakestoreapi/
│   │   ├── controller/
│   │   │   ├── ProductController.java
│   │   │   └── AuthController.java
│   │   ├── service/
│   │   │   ├── ProductService.java
│   │   │   ├── ProductServiceImpl.java
│   │   │   └── AuthService.java
│   │   ├── dto/
│   │   │   ├── ProductDTO.java
│   │   │   ├── CreateProductDTO.java
│   │   │   ├── UpdateProductDTO.java
│   │   │   ├── RatingDTO.java
│   │   │   ├── PaginatedResponse.java
│   │   │   ├── ApiResponse.java
│   │   │   ├── AuthRequest.java
│   │   │   ├── AuthResponse.java
│   │   │   └── RegisterRequest.java
│   │   ├── model/
│   │   │   ├── Product.java
│   │   │   └── Rating.java
│   │   ├── config/
│   │   │   ├── CorsConfig.java
│   │   │   ├── SecurityConfig.java
│   │   │   └── RestTemplateConfig.java
│   │   ├── security/
│   │   │   ├── JwtTokenProvider.java
│   │   │   └── JwtAuthenticationFilter.java
│   │   ├── exception/
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── ApiException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── FakeStoreApiApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── frontend/
│   ├── index.html
│   ├── pages/
│   │   ├── product-detail.html
│   │   ├── add-product.html
│   │   ├── edit-product.html
│   │   └── login.html
│   ├── css/
│   │   └── style.css
│   ├── js/
│   │   ├── config.js
│   │   ├── api-client.js
│   │   └── main.js
│   └── assets/
│
├── docs/
│   ├── README.md (this file)
│   ├── API_DOCUMENTATION.md
│   ├── SETUP_GUIDE.md
│   └── API_EXAMPLES.md
│
└── .gitignore
```

---

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.8+
- Node.js/npm (optional, for frontend development)
- Browser (Chrome, Firefox, Safari, Edge)

### Backend Setup & Run

#### 1. Build the Backend
```bash
cd backend
mvn clean install
```

#### 2. Run the Backend
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend Setup & Run

#### Option 1: Live Server (VS Code)
1. Install "Live Server" extension in VS Code
2. Right-click on `frontend/index.html`
3. Select "Open with Live Server"
4. Frontend will open on `http://127.0.0.1:5500`

#### Option 2: Python HTTP Server
```bash
cd frontend
python -m http.server 8000
```
Access at `http://localhost:8000`

#### Option 3: Node HTTP Server
```bash
cd frontend
npx http-server
```

---

## 📚 Core Features

### 1. Product Listing & Pagination
- Display products in responsive grid layout
- Pagination with page size control (default 12 products per page)
- Real-time product count display

### 2. Search & Filtering
- Text-based search across product title and description
- Category filtering (Electronics, Jewelry, Men's Clothing, Women's Clothing)
- Combined search + filter capabilities

### 3. Product Details
- Click on any product to view complete details
- Display image, price, category, description, and ratings
- Edit or delete from detail page

### 4. CRUD Operations
- **Create:** Add new products via form
- **Read:** View all products or specific product details
- **Update:** Edit existing product information
- **Delete:** Remove products with confirmation

### 5. Authentication & Authorization (JWT)
- User login/registration system
- JWT token-based authentication
- Role-based access control (ADMIN, USER)
- Demo credentials pre-configured

### 6. Responsive Design
- Mobile-first design approach
- Adapts to all screen sizes
- Touch-friendly interface

---

## 🔌 API Endpoints

### Product Endpoints

#### Get All Products (Paginated)
```
GET /api/products?page=0&size=10&search=query
```
Returns paginated products with search support

#### Get Product by ID
```
GET /api/products/{id}
```

#### Get Products by Category
```
GET /api/products/category/{category}
```
Categories: electronics, jewelery, men's clothing, women's clothing

#### Create Product
```
POST /api/products
Content-Type: application/json

{
  "title": "Product Title",
  "price": 99.99,
  "category": "electronics",
  "description": "Product description",
  "image": "https://..."
}
```

#### Update Product
```
PUT /api/products/{id}
Content-Type: application/json

{
  "title": "Updated Title",
  "price": 89.99,
  "category": "electronics",
  "description": "Updated description",
  "image": "https://..."
}
```

#### Delete Product
```
DELETE /api/products/{id}
```

#### Get All Categories
```
GET /api/products/categories/all
```

### Authentication Endpoints

#### Login
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "username": "admin",
    "role": "ADMIN"
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

#### Register
```
POST /api/auth/register
Content-Type: application/json

{
  "username": "newuser",
  "password": "password123",
  "email": "user@example.com",
  "role": "USER"
}
```

---

## 🔐 Authentication Details

### Demo Credentials

**Admin Account:**
- Username: `admin`
- Password: `admin123`
- Role: ADMIN

**User Account:**
- Username: `user`
- Password: `user123`
- Role: USER

### JWT Configuration

- **Secret Key:** `your-secret-key-change-this-in-production-at-least-32-characters-long-key`
- **Expiration:** 24 hours (86400000 ms)
- **Algorithm:** HS512

> ⚠️ **Security Note:** Change the JWT secret in `application.properties` before deploying to production

---

## 📋 Design Patterns Used

### 1. **Service Layer Pattern**
- Separates business logic from controllers
- ProductService interface with ProductServiceImpl
- Clean separation of concerns

### 2. **DTO Pattern (Data Transfer Object)**
- Separate models for API requests/responses
- ProductDTO, CreateProductDTO, UpdateProductDTO
- Prevents exposure of internal domain models

### 3. **Global Exception Handling**
- Centralized exception handling with @RestControllerAdvice
- Consistent error response format
- ResourceNotFoundException, ApiException

### 4. **Builder Pattern**
- Used with Lombok @Builder annotations
- Fluent object creation
- Used in DTOs and response models

### 5. **CORS Pattern**
- Centralized CORS configuration
- Allows cross-origin requests from frontend
- Configurable endpoints and methods

### 6. **JWT Authentication Pattern**
- Token-based stateless authentication
- JwtTokenProvider for token generation/validation
- JwtAuthenticationFilter for request processing

---

## 🛠️ Configuration

### Backend Configuration (`application.properties`)

```properties
# Server
server.port=8080
server.servlet.context-path=/api

# FakeStore API
fakestoreapi.base-url=https://fakestoreapi.com

# JWT
jwt.secret=your-secret-key-change-this-in-production
jwt.expiration=86400000

# Logging
logging.level.root=INFO
logging.level.com.fakestoreapi=DEBUG

# JSON
spring.jackson.default-property-inclusion=non_null
```

### Frontend Configuration (`js/config.js`)

```javascript
const API_CONFIG = {
    BASE_URL: 'http://localhost:8080/api',
    PRODUCTS_ENDPOINT: '/products',
    CATEGORIES_ENDPOINT: '/products/categories/all',
    AUTH_ENDPOINT: '/auth',
    TIMEOUT: 10000
};
```

---

## 🧪 Testing API Endpoints

### Using cURL

#### Get All Products
```bash
curl -X GET "http://localhost:8080/api/products?page=0&size=10" \
  -H "Content-Type: application/json"
```

#### Get Product by ID
```bash
curl -X GET "http://localhost:8080/api/products/1" \
  -H "Content-Type: application/json"
```

#### Get Products by Category
```bash
curl -X GET "http://localhost:8080/api/products/category/electronics" \
  -H "Content-Type: application/json"
```

#### Create Product
```bash
curl -X POST "http://localhost:8080/api/products" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "New Product",
    "price": 99.99,
    "category": "electronics",
    "description": "Test product",
    "image": "https://..."
  }'
```

#### Login
```bash
curl -X POST "http://localhost:8080/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

### Using Postman

1. Import the provided Postman collection
2. Set base URL to `http://localhost:8080/api`
3. Execute requests with pre-configured headers
4. Use token from login response for authenticated endpoints

---

## 📱 Frontend Features

### Main Page (index.html)
- Product grid display with pagination
- Category sidebar for filtering
- Search functionality
- Add/Edit/Delete product actions
- Responsive layout

### Product Detail Page
- Full product information
- Large image view
- Complete description
- Edit and delete options

### Add Product Page
- Form for creating new products
- Category selection dropdown
- Image URL input
- Form validation

### Edit Product Page
- Pre-filled product data
- Update capabilities
- Form validation

### Login Page
- User authentication
- Demo credentials displayed
- Token storage in localStorage

---

## 🎨 UI/UX Features

- **Modern Design:** Clean, professional interface
- **Color Scheme:** Professional blue primary color (#2563eb)
- **Typography:** Clear hierarchy and readability
- **Responsive Grid:** Auto-fit grid layout
- **Hover Effects:** Interactive feedback on elements
- **Loading States:** Visual feedback during API calls
- **Error Handling:** User-friendly error messages
- **Accessibility:** Semantic HTML, proper contrast ratios

---

## 📦 Dependencies

### Backend (pom.xml)
- Spring Boot 3.2.0
- Spring Web
- Spring Security
- Spring Boot Test
- JWT (jjwt-0.12.3)
- Lombok
- ModelMapper 3.1.1

### Frontend
- No external dependencies
- Pure HTML5, CSS3, JavaScript (Fetch API)
- No frameworks (vanilla JS)

---

## 🚨 Error Handling

### Global Exception Handler
All exceptions are caught and formatted consistently:

```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "timestamp": "2025-11-26T10:30:00"
}
```

### Common Error Scenarios

1. **Resource Not Found (404)**
   - Product doesn't exist
   - Invalid product ID

2. **Bad Request (400)**
   - Invalid input data
   - Malformed request

3. **Internal Server Error (500)**
   - Unexpected server errors
   - API connection issues

---

## 🔄 API Response Format

### Success Response
```json
{
  "success": true,
  "message": "Operation successful",
  "data": {
    // Actual data payload
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

### Paginated Response
```json
{
  "success": true,
  "message": "Products fetched successfully",
  "data": {
    "content": [
      { /* product objects */ }
    ],
    "page": 0,
    "pageSize": 10,
    "totalElements": 100,
    "totalPages": 10,
    "hasNext": true,
    "hasPrevious": false
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

---

## 🌐 CORS Configuration

Backend allows requests from:
- `http://localhost:3000`
- `http://localhost:5500`
- `http://127.0.0.1:5500`
- `*` (all origins)

Methods allowed: GET, POST, PUT, DELETE, OPTIONS

---

## 📈 Performance Optimizations

1. **Pagination:** Reduces data transfer for large datasets
2. **Search Filtering:** Client-side filtering for faster response
3. **Caching:** LocalStorage for user session
4. **Lazy Loading:** Products loaded on demand
5. **Responsive Images:** Proper image optimization

---

## 🔒 Security Features

1. **JWT Authentication:** Token-based security
2. **Password Encryption:** BCrypt password hashing
3. **CORS Protection:** Restricted origin access
4. **Input Validation:** Server-side validation
5. **Role-Based Access:** ADMIN and USER roles
6. **Stateless Design:** No server-side session storage

---

## 🐛 Troubleshooting

### Backend Issues

**CORS Error:**
- Check CORS configuration in CorsConfig.java
- Verify frontend URL is in allowedOrigins

**Connection Refused:**
- Ensure backend is running on port 8080
- Check firewall settings

**FakeStore API Not Responding:**
- Verify internet connection
- Check FakeStore API status: https://fakestoreapi.com/

**JWT Token Expired:**
- Clear localStorage
- Login again to get new token

### Frontend Issues

**Products Not Loading:**
- Open browser console for errors
- Check Network tab in DevTools
- Verify API_CONFIG.BASE_URL is correct

**Login Not Working:**
- Verify demo credentials
- Check backend is running
- Clear localStorage and try again

---

## 📞 Support & Documentation

- **API Documentation:** See `API_DOCUMENTATION.md`
- **API Examples:** See `API_EXAMPLES.md`
- **Setup Guide:** See `SETUP_GUIDE.md`

---

## 📝 License

This project is for educational purposes.

---

## 👨‍💻 Developer Notes

### Key Technologies:
- **Backend:** Spring Boot 3.2.0, Java 17
- **Frontend:** Vanilla JavaScript (No frameworks)
- **Security:** JWT + Spring Security
- **API:** RESTful with standardized responses

### Future Enhancements:
- Database integration (MySQL/PostgreSQL)
- Advanced filtering and sorting
- User profile management
- Order management system
- Payment integration
- Product reviews and ratings
- Wishlist functionality
- Admin dashboard
- Analytics and reporting

---

**Last Updated:** November 26, 2025
**Version:** 1.0.0
