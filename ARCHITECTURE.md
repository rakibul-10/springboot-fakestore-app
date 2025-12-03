# ARCHITECTURE & DESIGN DIAGRAMS

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT LAYER                             │
│                                                                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐            │
│  │ index.html   │  │ add-product  │  │ edit-product │            │
│  │ (Listing)    │  │ (Create)     │  │ (Update)     │            │
│  └──────────────┘  └──────────────┘  └──────────────┘            │
│                                                                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐            │
│  │ product-     │  │ login.html   │  │ User Profile │            │
│  │ detail.html  │  │ (Auth)       │  │ (Future)     │            │
│  └──────────────┘  └──────────────┘  └──────────────┘            │
│                                                                   │
│  ┌─────────────────────────────────────────────────────┐          │
│  │ Vanilla JavaScript + Fetch API + CSS3 Responsive    │          │
│  │ (No external frameworks - pure vanilla JS)          │          │
│  └─────────────────────────────────────────────────────┘          │
└─────────────────────────────────────────────────────────────────┘
                              ↓
                    (HTTP REST API Calls)
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                     API GATEWAY/PROXY LAYER                      │
│                   (Spring Boot 3.2.0 Backend)                    │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │          CORS Configuration (CorsConfig)            │        │
│  └──────────────────────────────────────────────────────┘        │
│         ↓         ↓         ↓         ↓         ↓                 │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │            API Controllers Layer                     │        │
│  │                                                       │        │
│  │  ┌────────────────────┐  ┌────────────────────┐     │        │
│  │  │ ProductController  │  │  AuthController    │     │        │
│  │  │                    │  │                    │     │        │
│  │  │ GET /products      │  │ POST /auth/login   │     │        │
│  │  │ POST /products     │  │ POST /auth/register│     │        │
│  │  │ PUT /products/{id} │  │                    │     │        │
│  │  │ DELETE /products   │  │                    │     │        │
│  │  └────────────────────┘  └────────────────────┘     │        │
│  └──────────────────────────────────────────────────────┘        │
│         ↓         ↓         ↓         ↓         ↓                 │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │          Service Layer (Business Logic)             │        │
│  │                                                       │        │
│  │  ┌────────────────────┐  ┌────────────────────┐     │        │
│  │  │ ProductService     │  │  AuthService       │     │        │
│  │  │                    │  │                    │     │        │
│  │  │ - Pagination       │  │ - Login Logic      │     │        │
│  │  │ - Search & Filter  │  │ - Registration     │     │        │
│  │  │ - CRUD Operations  │  │ - Token Management │     │        │
│  │  │ - API Proxy Calls  │  │                    │     │        │
│  │  └────────────────────┘  └────────────────────┘     │        │
│  └──────────────────────────────────────────────────────┘        │
│         ↓         ↓         ↓         ↓         ↓                 │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │         Security & Authentication Layer             │        │
│  │                                                       │        │
│  │  ┌────────────────────────────────────────────────┐  │        │
│  │  │   JwtTokenProvider (Token Generation)          │  │        │
│  │  │   JwtAuthenticationFilter (Token Validation)   │  │        │
│  │  │   SecurityConfig (Spring Security Setup)       │  │        │
│  │  └────────────────────────────────────────────────┘  │        │
│  └──────────────────────────────────────────────────────┘        │
│         ↓         ↓         ↓         ↓         ↓                 │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │    Data Transfer & Transformation Layer (DTOs)      │        │
│  │                                                       │        │
│  │  ProductDTO | CreateProductDTO | UpdateProductDTO   │        │
│  │  RatingDTO | PaginatedResponse | ApiResponse        │        │
│  │  AuthRequest | AuthResponse | RegisterRequest       │        │
│  └──────────────────────────────────────────────────────┘        │
│         ↓         ↓         ↓         ↓         ↓                 │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │    Global Exception Handling & Response Format      │        │
│  │                                                       │        │
│  │        GlobalExceptionHandler + ApiResponse         │        │
│  │   (Consistent error format across all endpoints)    │        │
│  └──────────────────────────────────────────────────────┘        │
└─────────────────────────────────────────────────────────────────┘
                              ↓
                    (RestTemplate HTTP Calls)
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                    EXTERNAL API LAYER                            │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐        │
│  │         FakeStoreAPI (Data Source)                   │        │
│  │      https://fakestoreapi.com/products               │        │
│  │                                                       │        │
│  │  - 20 Mock Products                                  │        │
│  │  - 4 Product Categories                              │        │
│  │  - Realistic Data Structure                          │        │
│  │  - No Database Required                              │        │
│  └──────────────────────────────────────────────────────┘        │
└─────────────────────────────────────────────────────────────────┘
```

---

## Request/Response Flow

```
USER REQUEST
    ↓
┌─ Frontend (Vanilla JS) ─┐
│  1. Fetch API Call      │
│  2. Include JWT Token   │
│  3. Serialize Data      │
└────────┬────────────────┘
         ↓
    HTTP Request
    (GET/POST/PUT/DELETE)
         ↓
┌─ Backend (Spring Boot) ────────┐
│  1. CorsFilter                 │
│  2. JwtAuthenticationFilter    │
│  3. SecurityConfig             │
│  4. Controller Routing         │
│  5. Service Processing         │
│  6. Exception Handling         │
│  7. Response Formatting        │
└────────┬────────────────────────┘
         ↓
    API Response (JSON)
    ↓
┌─ Frontend Processing ──────┐
│  1. Parse JSON             │
│  2. Update UI              │
│  3. Show Feedback          │
│  4. Error Handling         │
└────────────────────────────┘
    ↓
USER SEES RESULT
```

---

## Data Flow for Product CRUD

```
┌─── CREATE PRODUCT ────┐
│                       │
│ 1. User fills form    │
│ 2. Frontend validates │
│ 3. POST /products     │
│ 4. Backend creates    │
│ 5. Response with ID   │
│ 6. UI updates         │
└───────────────────────┘

┌─── READ PRODUCTS ─────┐
│                       │
│ 1. Frontend requests  │
│ 2. GET /products      │
│ 3. Backend fetches    │
│ 4. Apply pagination   │
│ 5. Response list      │
│ 6. UI displays grid   │
└───────────────────────┘

┌─── UPDATE PRODUCT ────┐
│                       │
│ 1. User edits form    │
│ 2. PUT /products/{id} │
│ 3. Backend updates    │
│ 4. Response updated   │
│ 5. Redirect to detail │
│ 6. Show success msg   │
└───────────────────────┘

┌─── DELETE PRODUCT ────┐
│                       │
│ 1. User clicks delete │
│ 2. Confirm dialog     │
│ 3. DELETE /products   │
│ 4. Backend removes    │
│ 5. Response success   │
│ 6. Reload list        │
└───────────────────────┘
```

---

## Authentication Flow

```
┌──────────────────────────────────────────┐
│         AUTHENTICATION FLOW              │
└──────────────────────────────────────────┘

USER REGISTRATION
    ↓
Frontend: /pages/login.html
    ↓
Click "Register" (future feature)
    ↓
POST /auth/register
{
  "username": "newuser",
  "password": "password123",
  "email": "user@example.com",
  "role": "USER"
}
    ↓
Backend: AuthService.register()
    ↓
1. Check if username exists
2. Hash password (BCrypt)
3. Save user
4. Generate JWT Token
    ↓
Response:
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "username": "newuser",
  "role": "USER"
}
    ↓
Frontend: Store token in localStorage
    ↓

USER LOGIN
    ↓
Frontend: /pages/login.html
    ↓
Enter credentials
    ↓
POST /auth/login
{
  "username": "admin",
  "password": "admin123"
}
    ↓
Backend: AuthService.login()
    ↓
1. Validate username exists
2. Compare password (BCrypt)
3. Generate JWT Token
    ↓
Response:
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "username": "admin",
  "role": "ADMIN"
}
    ↓
Frontend: Store token in localStorage
    ↓

USING AUTHENTICATED ENDPOINTS
    ↓
Every request includes:
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
    ↓
Backend: JwtAuthenticationFilter
    ↓
1. Extract token from header
2. Validate token (JwtTokenProvider)
3. Check expiration
4. Extract user & role
5. Set SecurityContext
    ↓
Allow/Deny request
    ↓

TOKEN EXPIRATION
    ↓
Default: 24 hours
    ↓
If expired: 401 Unauthorized
    ↓
Frontend: Redirect to login
    ↓
User must login again
```

---

## Pagination & Filtering Flow

```
USER ACTIONS
    ↓
┌─────────────────────────────────────────┐
│ 1. View all products (page 0)           │
│ 2. Search for "phone"                   │
│ 3. Filter by category "electronics"     │
│ 4. Go to next page                      │
│ 5. Reset filters                        │
└─────────────────────────────────────────┘
    ↓
Frontend JavaScript (main.js)
    ↓
┌─────────────────────────────────────────┐
│ 1. Parse user input                     │
│ 2. Build API URL with parameters:       │
│    /products?page=0&size=10&search=...  │
│ 3. Or /products/category/{cat}          │
│ 4. Make Fetch request                   │
└─────────────────────────────────────────┘
    ↓
Backend: ProductController
    ↓
┌─────────────────────────────────────────┐
│ 1. Extract query parameters             │
│ 2. Call ProductService.getPaginated()   │
│ 3. Service handles:                     │
│    - Get all products from API          │
│    - Filter by search term              │
│    - Calculate pagination               │
│    - Return page data                   │
└─────────────────────────────────────────┘
    ↓
Response:
{
  "content": [ /* products */ ],
  "page": 0,
  "pageSize": 10,
  "totalElements": 20,
  "totalPages": 2,
  "hasNext": true,
  "hasPrevious": false
}
    ↓
Frontend: Render products + Update pagination controls
    ↓
USER SEES: Products, page info, prev/next buttons
```

---

## Class Dependencies

```
Controller
    ↓
    └─→ Service (Interface)
        ↓
        ├─→ ServiceImpl
        ├─→ RestTemplate (HTTP calls)
        └─→ ModelMapper (DTO conversion)
        ↓
        ├─→ DTOs (Data)
        ├─→ Models (Domain)
        └─→ External API (FakeStoreAPI)

Security
    ↓
    ├─→ JwtTokenProvider
    ├─→ JwtAuthenticationFilter
    ├─→ SecurityConfig
    └─→ PasswordEncoder (BCrypt)

Exception Handling
    ↓
    └─→ GlobalExceptionHandler
        ├─→ ResourceNotFoundException
        ├─→ ApiException
        └─→ ApiResponse (Format)

Configuration
    ↓
    ├─→ CorsConfig
    ├─→ SecurityConfig
    └─→ RestTemplateConfig
```

---

## Frontend Component Structure

```
index.html (Main Page)
    ├── navbar (Navigation)
    ├── sidebar (Filters)
    │   ├── search box
    │   └── categories
    └── main-content
        ├── products-grid
        │   ├── product-card 1
        │   ├── product-card 2
        │   └── ...
        └── pagination-controls

pages/product-detail.html
    ├── back button
    ├── product image
    ├── product info
    └── action buttons (edit/delete)

pages/add-product.html
    └── product-form
        ├── title input
        ├── price input
        ├── category select
        ├── description textarea
        ├── image URL input
        └── submit button

pages/edit-product.html
    └── product-form (pre-filled)

pages/login.html
    └── login-form
        ├── username input
        ├── password input
        └── login button
```

---

## Database Schema (Future Implementation)

```
┌─────────────────────┐
│      USERS          │
├─────────────────────┤
│ id (PK)             │
│ username (UNIQUE)   │
│ password (HASHED)   │
│ email               │
│ role_id (FK)        │
│ created_at          │
│ updated_at          │
└─────────────────────┘
        ↓
┌─────────────────────┐
│      ROLES          │
├─────────────────────┤
│ id (PK)             │
│ name                │
│ description         │
└─────────────────────┘

┌─────────────────────┐
│    DEPARTMENTS      │
├─────────────────────┤
│ id (PK)             │
│ name                │
│ description         │
└─────────────────────┘

┌─────────────────────┐
│     PRODUCTS        │
├─────────────────────┤
│ id (PK)             │
│ title               │
│ price               │
│ description         │
│ category_id (FK)    │
│ image_url           │
│ created_by (FK)     │
│ created_at          │
│ updated_at          │
└─────────────────────┘

┌─────────────────────┐
│    CATEGORIES       │
├─────────────────────┤
│ id (PK)             │
│ name                │
│ description         │
└─────────────────────┘
```

---

## Error Handling Flow

```
API Request
    ↓
Try to process
    ↓
┌─ Exception Occurs ─┐
│                    │
│ ResourceNotFoundException
│ ApiException
│ ValidationException
│ Generic Exception
└────────┬───────────┘
         ↓
GlobalExceptionHandler
    ↓
┌─ Catch & Format ───┐
│                    │
│ 1. Identify type   │
│ 2. Set status code │
│ 3. Create message  │
│ 4. Build response  │
└────────┬───────────┘
         ↓
Response:
{
  "success": false,
  "message": "Product not found",
  "data": null,
  "timestamp": "2025-11-26T10:30:00"
}
    ↓
Frontend: Catch error
    ↓
Show error message to user
```

---

## Technology Stack Diagram

```
┌────────────────────────────────────────────────────────────┐
│                    FULL STACK ARCHITECTURE                 │
└────────────────────────────────────────────────────────────┘

PRESENTATION LAYER
┌─────────────────────────────────────────────────────────┐
│  HTML5 | CSS3 | Vanilla JavaScript (Fetch API)          │
│  Responsive Design | No External Frameworks             │
└─────────────────────────────────────────────────────────┘

API LAYER
┌─────────────────────────────────────────────────────────┐
│  Spring Boot 3.2.0 | Spring Web | Spring Security       │
│  REST API | CORS | JWT Authentication                  │
└─────────────────────────────────────────────────────────┘

BUSINESS LOGIC LAYER
┌─────────────────────────────────────────────────────────┐
│  Service Layer | DTOs | Pagination | Error Handling    │
│  Design Patterns | Dependency Injection                 │
└─────────────────────────────────────────────────────────┘

SECURITY LAYER
┌─────────────────────────────────────────────────────────┐
│  Spring Security | JWT Tokens | Role-Based Access      │
│  Password Hashing (BCrypt) | Stateless Design          │
└─────────────────────────────────────────────────────────┘

DATA SOURCE LAYER
┌─────────────────────────────────────────────────────────┐
│  FakeStoreAPI (External) | RestTemplate | JSON          │
│  Future: Database Integration (MySQL/PostgreSQL)        │
└─────────────────────────────────────────────────────────┘
```

---

## Deployment Architecture

```
┌─────────────────────────────────────────────────────────┐
│           PRODUCTION DEPLOYMENT SETUP                   │
└─────────────────────────────────────────────────────────┘

FRONTEND TIER
┌─────────────────────────────────────┐
│  Nginx / Apache                     │
│  Static File Serving                │
│  CDN (Optional)                     │
│  SSL/TLS Certificates               │
└──────────────┬──────────────────────┘
               ↓

BACKEND TIER
┌─────────────────────────────────────┐
│  Spring Boot Application Server     │
│  Load Balancer (if multiple)        │
│  Health Checks                      │
│  SSL/TLS Certificates               │
└──────────────┬──────────────────────┘
               ↓

DATABASE TIER (FUTURE)
┌─────────────────────────────────────┐
│  MySQL / PostgreSQL                 │
│  Connection Pooling                 │
│  Replication (Optional)             │
│  Backups                            │
└─────────────────────────────────────┘

MONITORING & LOGGING
┌─────────────────────────────────────┐
│  Application Logs                   │
│  Error Tracking (Sentry, etc.)      │
│  Performance Monitoring              │
│  Health Dashboards                  │
└─────────────────────────────────────┘
```

---

This architecture ensures:
- ✅ Clean separation of concerns
- ✅ Scalability
- ✅ Security
- ✅ Performance
- ✅ Maintainability
- ✅ Extensibility

**Last Updated:** November 26, 2025
