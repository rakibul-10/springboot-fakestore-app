# API EXAMPLES - cURL, Postman & JavaScript

Complete examples for testing the FakeStore API

---

## 🔥 cURL Examples

### 1. Get All Products (Paginated)

```bash
curl -X GET "http://localhost:8080/api/products?page=0&size=10" \
  -H "Content-Type: application/json"
```

**Response:**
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
        "description": "Your perfect pack for everyday adventures",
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

---

### 2. Search Products

```bash
curl -X GET "http://localhost:8080/api/products?page=0&size=10&search=phone" \
  -H "Content-Type: application/json"
```

---

### 3. Get Single Product

```bash
curl -X GET "http://localhost:8080/api/products/1" \
  -H "Content-Type: application/json"
```

---

### 4. Get Products by Category

```bash
curl -X GET "http://localhost:8080/api/products/category/electronics" \
  -H "Content-Type: application/json"
```

---

### 5. Login

```bash
curl -X POST "http://localhost:8080/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

**Response:**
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

---

### 6. Create Product

**First, login and get token (see example 5)**

```bash
curl -X POST "http://localhost:8080/api/products" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -d '{
    "title": "New Awesome Laptop",
    "price": 1299.99,
    "category": "electronics",
    "description": "High-performance laptop with 16GB RAM and 512GB SSD",
    "image": "https://example.com/laptop.jpg"
  }'
```

---

### 7. Update Product

```bash
curl -X PUT "http://localhost:8080/api/products/1" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -d '{
    "title": "Updated Product Title",
    "price": 99.99,
    "category": "electronics",
    "description": "Updated description",
    "image": "https://example.com/updated.jpg"
  }'
```

---

### 8. Delete Product

```bash
curl -X DELETE "http://localhost:8080/api/products/20" \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

---

### 9. Get All Categories

```bash
curl -X GET "http://localhost:8080/api/products/categories/all" \
  -H "Content-Type: application/json"
```

**Response:**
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

### 10. Register New User

```bash
curl -X POST "http://localhost:8080/api/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "password": "securePassword123",
    "email": "newuser@example.com",
    "role": "USER"
  }'
```

---

## 📮 Postman Collection

### Import into Postman

1. Open Postman
2. Create new Collection: "FakeStore API"
3. Add the following requests:

### Request 1: Get All Products

```
Method: GET
URL: http://localhost:8080/api/products?page=0&size=10
Headers:
  Content-Type: application/json
```

### Request 2: Login

```
Method: POST
URL: http://localhost:8080/api/auth/login
Headers:
  Content-Type: application/json
Body (raw JSON):
{
  "username": "admin",
  "password": "admin123"
}
```

### Request 3: Create Product (After Login)

```
Method: POST
URL: http://localhost:8080/api/products
Headers:
  Content-Type: application/json
  Authorization: Bearer {{token}}
Body (raw JSON):
{
  "title": "Gaming Mouse",
  "price": 59.99,
  "category": "electronics",
  "description": "High precision gaming mouse with RGB lighting",
  "image": "https://example.com/mouse.jpg"
}
```

### Request 4: Update Product

```
Method: PUT
URL: http://localhost:8080/api/products/{{productId}}
Headers:
  Content-Type: application/json
  Authorization: Bearer {{token}}
Body (raw JSON):
{
  "title": "Updated Gaming Mouse",
  "price": 49.99,
  "category": "electronics",
  "description": "Updated description",
  "image": "https://example.com/mouse-updated.jpg"
}
```

### Request 5: Delete Product

```
Method: DELETE
URL: http://localhost:8080/api/products/{{productId}}
Headers:
  Authorization: Bearer {{token}}
```

---

## 🔗 JavaScript/Fetch Examples

### 1. Get All Products

```javascript
fetch('http://localhost:8080/api/products?page=0&size=10')
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

---

### 2. Search Products

```javascript
const searchQuery = 'phone';
fetch(`http://localhost:8080/api/products?page=0&size=10&search=${searchQuery}`)
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

---

### 3. Get Single Product

```javascript
const productId = 1;
fetch(`http://localhost:8080/api/products/${productId}`)
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

---

### 4. Login

```javascript
const loginData = {
  username: 'admin',
  password: 'admin123'
};

fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(loginData)
})
  .then(response => response.json())
  .then(data => {
    console.log('Login Response:', data);
    const token = data.data.token;
    localStorage.setItem('token', token);
  })
  .catch(error => console.error('Error:', error));
```

---

### 5. Create Product (With Authentication)

```javascript
const token = localStorage.getItem('token');

const newProduct = {
  title: 'Wireless Keyboard',
  price: 79.99,
  category: 'electronics',
  description: 'Mechanical wireless keyboard with RGB lighting',
  image: 'https://example.com/keyboard.jpg'
};

fetch('http://localhost:8080/api/products', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': `Bearer ${token}`
  },
  body: JSON.stringify(newProduct)
})
  .then(response => response.json())
  .then(data => console.log('Created:', data))
  .catch(error => console.error('Error:', error));
```

---

### 6. Update Product

```javascript
const token = localStorage.getItem('token');
const productId = 1;

const updatedProduct = {
  title: 'Updated Product Title',
  price: 89.99,
  category: 'electronics',
  description: 'Updated description',
  image: 'https://example.com/updated.jpg'
};

fetch(`http://localhost:8080/api/products/${productId}`, {
  method: 'PUT',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': `Bearer ${token}`
  },
  body: JSON.stringify(updatedProduct)
})
  .then(response => response.json())
  .then(data => console.log('Updated:', data))
  .catch(error => console.error('Error:', error));
```

---

### 7. Delete Product

```javascript
const token = localStorage.getItem('token');
const productId = 20;

fetch(`http://localhost:8080/api/products/${productId}`, {
  method: 'DELETE',
  headers: {
    'Authorization': `Bearer ${token}`
  }
})
  .then(response => response.json())
  .then(data => console.log('Deleted:', data))
  .catch(error => console.error('Error:', error));
```

---

### 8. Get Categories

```javascript
fetch('http://localhost:8080/api/products/categories/all')
  .then(response => response.json())
  .then(data => {
    console.log('Categories:', data.data);
    // data.data will be array of category strings
  })
  .catch(error => console.error('Error:', error));
```

---

### 9. Register User

```javascript
const registrationData = {
  username: 'newuser',
  password: 'securePassword123',
  email: 'newuser@example.com',
  role: 'USER'
};

fetch('http://localhost:8080/api/auth/register', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(registrationData)
})
  .then(response => response.json())
  .then(data => {
    console.log('Registration Response:', data);
    const token = data.data.token;
    localStorage.setItem('token', token);
  })
  .catch(error => console.error('Error:', error));
```

---

### 10. Async/Await Pattern

```javascript
async function getProducts() {
  try {
    const response = await fetch('http://localhost:8080/api/products?page=0&size=10');
    const data = await response.json();
    console.log('Products:', data.data.content);
    return data.data.content;
  } catch (error) {
    console.error('Error fetching products:', error);
  }
}

// Call the function
getProducts();
```

---

### 11. Complete CRUD Example (Async/Await)

```javascript
class ApiClient {
  constructor(baseUrl = 'http://localhost:8080/api') {
    this.baseUrl = baseUrl;
  }

  // Helper method to get token
  getToken() {
    return localStorage.getItem('token');
  }

  // Helper method to make requests
  async request(endpoint, options = {}) {
    const headers = {
      'Content-Type': 'application/json',
      ...options.headers
    };

    if (this.getToken()) {
      headers['Authorization'] = `Bearer ${this.getToken()}`;
    }

    const response = await fetch(`${this.baseUrl}${endpoint}`, {
      ...options,
      headers
    });

    if (!response.ok) {
      throw new Error(`HTTP Error: ${response.status}`);
    }

    return response.json();
  }

  // Get all products
  async getProducts(page = 0, size = 10) {
    return this.request(`/products?page=${page}&size=${size}`);
  }

  // Get product by ID
  async getProduct(id) {
    return this.request(`/products/${id}`);
  }

  // Create product
  async createProduct(product) {
    return this.request('/products', {
      method: 'POST',
      body: JSON.stringify(product)
    });
  }

  // Update product
  async updateProduct(id, product) {
    return this.request(`/products/${id}`, {
      method: 'PUT',
      body: JSON.stringify(product)
    });
  }

  // Delete product
  async deleteProduct(id) {
    return this.request(`/products/${id}`, {
      method: 'DELETE'
    });
  }

  // Login
  async login(username, password) {
    const response = await this.request('/auth/login', {
      method: 'POST',
      body: JSON.stringify({ username, password })
    });
    localStorage.setItem('token', response.data.token);
    return response;
  }
}

// Usage
const api = new ApiClient();

// Example: Get all products
api.getProducts()
  .then(response => console.log('Products:', response.data))
  .catch(error => console.error('Error:', error));

// Example: Create product (after login)
api.login('admin', 'admin123')
  .then(() => {
    return api.createProduct({
      title: 'New Product',
      price: 99.99,
      category: 'electronics',
      description: 'Amazing product',
      image: 'https://...'
    });
  })
  .then(response => console.log('Created:', response.data))
  .catch(error => console.error('Error:', error));
```

---

## 🧪 Testing Workflow

### 1. Login First
```javascript
const loginResponse = await api.login('admin', 'admin123');
console.log('Token:', loginResponse.data.token);
```

### 2. Create Product
```javascript
const newProduct = await api.createProduct({
  title: 'Test Product',
  price: 199.99,
  category: 'electronics',
  description: 'Test description',
  image: 'https://example.com/test.jpg'
});
console.log('Created Product ID:', newProduct.data.id);
```

### 3. Update Product
```javascript
const updated = await api.updateProduct(newProduct.data.id, {
  title: 'Updated Product',
  price: 179.99,
  category: 'electronics',
  description: 'Updated description',
  image: 'https://example.com/updated.jpg'
});
console.log('Updated:', updated.data);
```

### 4. Delete Product
```javascript
await api.deleteProduct(newProduct.data.id);
console.log('Product deleted');
```

---

## 📊 Common Response Patterns

### Success Response (200/201)
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { /* payload */ },
  "timestamp": "2025-11-26T10:30:00"
}
```

### Error Response (400/404/500)
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "timestamp": "2025-11-26T10:30:00"
}
```

---

## 🔐 Authentication Flow

1. **Register/Login:** Get JWT token
```javascript
const response = await api.login('username', 'password');
const token = response.data.token;
localStorage.setItem('token', token);
```

2. **Use Token in Requests:** Include in Authorization header
```javascript
headers: {
  'Authorization': `Bearer ${token}`
}
```

3. **Handle Token Expiration:** Re-login if needed
```javascript
if (response.status === 401) {
  // Token expired, re-login
  window.location.href = '/login.html';
}
```

---

**Last Updated:** November 26, 2025
**API Version:** 1.0.0
