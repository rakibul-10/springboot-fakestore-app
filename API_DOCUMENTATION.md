# API DOCUMENTATION

## Complete REST API Reference for FakeStore Storefront

---

## 📋 Base URL
```
http://localhost:8080/api
```

---

## 🔑 Authentication

### How Authentication Works
1. User logs in with username and password
2. Server returns JWT token
3. Client stores token in localStorage
4. Client includes token in Authorization header for subsequent requests

### Headers Required for Authenticated Requests
```
Authorization: Bearer <token>
Content-Type: application/json
```

---

## 📦 Product Endpoints

### 1. Get All Products (Paginated & Searchable)

**Endpoint:**
```
GET /products?page=0&size=10&search=keyword
```

**Query Parameters:**
| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | integer | 0 | Page number (0-indexed) |
| size | integer | 10 | Items per page |
| search | string | empty | Search keyword |

**Response Example:**
```json
{
  "success": true,
  "message": "Products fetched successfully",
  "data": {
    "content": [
      {
        "id": 1,
        "title": "Fjallraven - Backpack",
        "price": 109.95,
        "description": "Your perfect pack...",
        "category": "electronics",
        "image": "https://...",
        "rating": {
          "rate": 3.9,
          "count": 120
        }
      }
    ],
    "page": 0,
    "pageSize": 10,
    "totalElements": 20,
    "totalPages": 2,
    "hasNext": true,
    "hasPrevious": false
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `200 OK` - Success
- `400 Bad Request` - Invalid parameters
- `500 Internal Server Error` - Server error

---

### 2. Get Single Product by ID

**Endpoint:**
```
GET /products/{id}
```

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | long | Product ID |

**Response Example:**
```json
{
  "success": true,
  "message": "Product fetched successfully",
  "data": {
    "id": 1,
    "title": "Fjallraven - Backpack",
    "price": 109.95,
    "description": "Your perfect pack...",
    "category": "electronics",
    "image": "https://...",
    "rating": {
      "rate": 3.9,
      "count": 120
    }
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `200 OK` - Product found
- `404 Not Found` - Product not found
- `500 Internal Server Error` - Server error

---

### 3. Get Products by Category

**Endpoint:**
```
GET /products/category/{category}
```

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| category | string | Category name |

**Valid Categories:**
- `electronics`
- `jewelery`
- `men's clothing`
- `women's clothing`

**Response Example:**
```json
{
  "success": true,
  "message": "Products fetched successfully",
  "data": [
    {
      "id": 5,
      "title": "Solid Gold Petite Micropave",
      "price": 168.0,
      "description": "Satisfaction...",
      "category": "jewelery",
      "image": "https://...",
      "rating": {
        "rate": 4.6,
        "count": 400
      }
    }
  ],
  "timestamp": "2025-11-26T10:30:00"
}
```

---

### 4. Create New Product

**Endpoint:**
```
POST /products
```

**Request Headers:**
```
Content-Type: application/json
Authorization: Bearer <token>
```

**Request Body:**
```json
{
  "title": "New Awesome Product",
  "price": 199.99,
  "category": "electronics",
  "description": "This is an amazing product with great features",
  "image": "https://example.com/product.jpg"
}
```

**Request Body Schema:**
| Field | Type | Required | Description |
|-------|------|----------|-------------|
| title | string | Yes | Product name |
| price | number | Yes | Product price |
| category | string | Yes | Product category |
| description | string | Yes | Product description |
| image | string | No | Product image URL |

**Response Example:**
```json
{
  "success": true,
  "message": "Product created successfully",
  "data": {
    "id": 21,
    "title": "New Awesome Product",
    "price": 199.99,
    "category": "electronics",
    "description": "This is an amazing product with great features",
    "image": "https://example.com/product.jpg",
    "rating": null
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `201 Created` - Product created successfully
- `400 Bad Request` - Invalid input data
- `401 Unauthorized` - Authentication required
- `500 Internal Server Error` - Server error

---

### 5. Update Product

**Endpoint:**
```
PUT /products/{id}
```

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | long | Product ID |

**Request Headers:**
```
Content-Type: application/json
Authorization: Bearer <token>
```

**Request Body:**
```json
{
  "title": "Updated Product Title",
  "price": 179.99,
  "category": "electronics",
  "description": "Updated product description",
  "image": "https://example.com/updated-product.jpg"
}
```

**Response Example:**
```json
{
  "success": true,
  "message": "Product updated successfully",
  "data": {
    "id": 1,
    "title": "Updated Product Title",
    "price": 179.99,
    "category": "electronics",
    "description": "Updated product description",
    "image": "https://example.com/updated-product.jpg",
    "rating": {
      "rate": 3.9,
      "count": 120
    }
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `200 OK` - Product updated successfully
- `400 Bad Request` - Invalid input data
- `401 Unauthorized` - Authentication required
- `404 Not Found` - Product not found
- `500 Internal Server Error` - Server error

---

### 6. Delete Product

**Endpoint:**
```
DELETE /products/{id}
```

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | long | Product ID |

**Request Headers:**
```
Authorization: Bearer <token>
```

**Response Example:**
```json
{
  "success": true,
  "message": "Product deleted successfully",
  "data": null,
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `200 OK` - Product deleted successfully
- `401 Unauthorized` - Authentication required
- `404 Not Found` - Product not found
- `500 Internal Server Error` - Server error

---

### 7. Get All Categories

**Endpoint:**
```
GET /products/categories/all
```

**Response Example:**
```json
{
  "success": true,
  "message": "Categories fetched successfully",
  "data": [
    "electronics",
    "jewelery",
    "men's clothing",
    "women's clothing"
  ],
  "timestamp": "2025-11-26T10:30:00"
}
```

---

## 🔐 Authentication Endpoints

### 1. Login

**Endpoint:**
```
POST /auth/login
```

**Request Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response Example:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsInJvbGUiOiJBRE1JTiIsImlhdCI6MTczMjAxMDYwMCwiZXhwIjoxNzMyMDk3MDAwfQ.7U8z9k...",
    "type": "Bearer",
    "username": "admin",
    "role": "ADMIN"
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `200 OK` - Login successful
- `400 Bad Request` - Invalid credentials
- `500 Internal Server Error` - Server error

---

### 2. Register

**Endpoint:**
```
POST /auth/register
```

**Request Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "username": "newuser",
  "password": "securePassword123",
  "email": "user@example.com",
  "role": "USER"
}
```

**Request Body Schema:**
| Field | Type | Required | Description |
|-------|------|----------|-------------|
| username | string | Yes | Unique username |
| password | string | Yes | User password |
| email | string | No | User email |
| role | string | No | User role (USER, ADMIN) |

**Response Example:**
```json
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "username": "newuser",
    "role": "USER"
  },
  "timestamp": "2025-11-26T10:30:00"
}
```

**Status Codes:**
- `201 Created` - Registration successful
- `400 Bad Request` - Invalid input or username exists
- `500 Internal Server Error` - Server error

---

## 📊 Data Models

### Product DTO
```json
{
  "id": 1,
  "title": "Product Title",
  "price": 99.99,
  "description": "Product description",
  "category": "electronics",
  "image": "https://...",
  "rating": {
    "rate": 4.5,
    "count": 100
  }
}
```

### Rating DTO
```json
{
  "rate": 4.5,
  "count": 100
}
```

### Paginated Response
```json
{
  "content": [
    { /* array of products */ }
  ],
  "page": 0,
  "pageSize": 10,
  "totalElements": 100,
  "totalPages": 10,
  "hasNext": true,
  "hasPrevious": false
}
```

### Auth Response
```json
{
  "token": "jwt_token_here",
  "type": "Bearer",
  "username": "username",
  "role": "ADMIN"
}
```

---

## 🔄 HTTP Status Codes Reference

| Code | Meaning | Description |
|------|---------|-------------|
| 200 | OK | Request successful |
| 201 | Created | Resource created successfully |
| 400 | Bad Request | Invalid request data |
| 401 | Unauthorized | Authentication required |
| 403 | Forbidden | Access denied |
| 404 | Not Found | Resource not found |
| 500 | Internal Server Error | Server error |
| 503 | Service Unavailable | Service temporarily unavailable |

---

## 🔐 Security Notes

1. **Always use HTTPS** in production
2. **Store tokens securely** (preferably in secure cookies)
3. **Never expose tokens** in logs or public places
4. **Rotate secrets** regularly
5. **Validate input** on both client and server
6. **Use strong passwords** (minimum 12 characters)
7. **Implement rate limiting** to prevent abuse
8. **Log all API access** for security auditing

---

## 📞 Rate Limiting

Currently no rate limiting is implemented. Consider implementing in production:
- 100 requests per minute per IP
- 1000 requests per hour per user

---

## 🧪 Testing Checklist

- [ ] Fetch all products with pagination
- [ ] Search products by keyword
- [ ] Filter products by category
- [ ] Get single product details
- [ ] Create new product
- [ ] Update existing product
- [ ] Delete product
- [ ] Login with valid credentials
- [ ] Register new user
- [ ] Test with invalid token
- [ ] Test with expired token
- [ ] Test CORS from different origin

---

**Last Updated:** November 26, 2025
**API Version:** 1.0.0
