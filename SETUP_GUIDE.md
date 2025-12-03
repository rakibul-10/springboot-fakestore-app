# SETUP GUIDE - Step-by-Step Installation & Configuration

---

## 📋 Prerequisites

### System Requirements
- **OS:** Windows, macOS, or Linux
- **RAM:** Minimum 4GB
- **Disk Space:** 2GB free

### Required Software

#### 1. Java Development Kit (JDK 17+)

**Windows:**
```bash
# Using Chocolatey (if installed)
choco install openjdk17

# Or download from: https://adoptium.net/
```

**macOS:**
```bash
# Using Homebrew
brew install openjdk@17

# Set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get update
sudo apt-get install openjdk-17-jdk
```

**Verify Installation:**
```bash
java -version
javac -version
```

Expected output:
```
openjdk version "17.0.x" ...
javac 17.0.x
```

---

#### 2. Apache Maven

**Windows:**
```bash
# Using Chocolatey
choco install maven

# Or download from: https://maven.apache.org/download.cgi
```

**macOS:**
```bash
# Using Homebrew
brew install maven
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get update
sudo apt-get install maven
```

**Verify Installation:**
```bash
mvn -version
```

Expected output:
```
Apache Maven 3.8.x (or higher)
```

---

#### 3. Git (Optional but recommended)

**Windows:**
```bash
choco install git
```

**macOS:**
```bash
brew install git
```

**Linux:**
```bash
sudo apt-get install git
```

---

## 🚀 Backend Setup

### Step 1: Navigate to Backend Directory

```bash
cd path/to/FakeStoreAPI/backend
```

### Step 2: Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/api

# FakeStore API
fakestoreapi.base-url=https://fakestoreapi.com

# JWT Configuration
jwt.secret=your-secret-key-change-this-in-production-at-least-32-characters-long-key
jwt.expiration=86400000

# Logging
logging.level.root=INFO
logging.level.com.fakestoreapi=DEBUG

# Jackson
spring.jackson.default-property-inclusion=non_null
```

### Step 3: Build the Project

```bash
mvn clean install
```

This will:
- Clean previous builds
- Download dependencies
- Compile source code
- Run tests
- Create JAR file

**Expected Output:**
```
[INFO] BUILD SUCCESS
[INFO] Total time: XX.XXs
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/fakestoreapi-backend-1.0.0.jar
```

**Expected Output:**
```
Started FakeStoreApiApplication in X.XXX seconds
```

### Step 5: Verify Backend is Running

**Option 1: Browser**
```
Navigate to: http://localhost:8080/api/products
```

**Option 2: cURL**
```bash
curl http://localhost:8080/api/products?page=0&size=5
```

**Option 3: Postman**
- Create GET request to `http://localhost:8080/api/products`

---

## 🌐 Frontend Setup

### Option 1: Using VS Code Live Server (Recommended for Development)

#### Step 1: Install Live Server Extension
1. Open VS Code
2. Go to Extensions (Ctrl+Shift+X)
3. Search for "Live Server"
4. Install "Live Server" by Ritwick Dey

#### Step 2: Start Live Server
1. Navigate to `frontend/index.html`
2. Right-click on the file
3. Select "Open with Live Server"
4. Browser will open at `http://127.0.0.1:5500`

#### Step 3: Verify Frontend
- You should see the FakeStore homepage with products loading

---

### Option 2: Using Python HTTP Server

#### Step 1: Navigate to Frontend Directory
```bash
cd path/to/FakeStoreAPI/frontend
```

#### Step 2: Start HTTP Server

**Python 3:**
```bash
python -m http.server 8000
```

**Python 2:**
```bash
python -m SimpleHTTPServer 8000
```

#### Step 3: Open in Browser
```
http://localhost:8000
```

---

### Option 3: Using Node HTTP Server

#### Step 1: Install http-server globally
```bash
npm install -g http-server
```

#### Step 2: Navigate to Frontend Directory
```bash
cd path/to/FakeStoreAPI/frontend
```

#### Step 3: Start Server
```bash
http-server
```

#### Step 4: Open in Browser
```
http://localhost:8080
```

---

### Option 4: Using nginx (Production-like)

#### Step 1: Install nginx
**Windows:** Download from https://nginx.org/en/download.html

**macOS:**
```bash
brew install nginx
```

**Linux:**
```bash
sudo apt-get install nginx
```

#### Step 2: Configure nginx

Create/Edit nginx configuration:

**Windows:** `C:\nginx\conf\nginx.conf`
**Linux/macOS:** `/usr/local/etc/nginx/nginx.conf`

```nginx
server {
    listen 8080;
    server_name localhost;

    root /path/to/FakeStoreAPI/frontend;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080/api;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

#### Step 3: Start nginx
```bash
nginx
# or: sudo systemctl start nginx
```

#### Step 4: Access Application
```
http://localhost:8080
```

---

## 📝 Verify Setup

### Backend Verification Checklist

- [ ] Java 17 is installed: `java -version`
- [ ] Maven is installed: `mvn -version`
- [ ] Backend runs without errors: `mvn spring-boot:run`
- [ ] API responds to requests:
  ```bash
  curl http://localhost:8080/api/products
  ```
- [ ] Response shows JSON with products

### Frontend Verification Checklist

- [ ] Frontend loads in browser
- [ ] Products are displayed in grid
- [ ] Categories load in sidebar
- [ ] Search functionality works
- [ ] Pagination controls visible
- [ ] "Add Product" button navigates correctly

---

## 🔧 Configuration Customization

### Changing Backend Port

Edit `application.properties`:
```properties
server.port=9090  # Change from 8080 to 9090
```

Then update `frontend/js/config.js`:
```javascript
BASE_URL: 'http://localhost:9090/api'
```

### Changing JWT Secret

Edit `application.properties`:
```properties
jwt.secret=your-very-long-secret-key-at-least-32-characters
```

### Increasing JWT Expiration

Edit `application.properties`:
```properties
jwt.expiration=604800000  # 7 days instead of 24 hours
```

### Changing Log Level

Edit `application.properties`:
```properties
logging.level.com.fakestoreapi=DEBUG  # TRACE, DEBUG, INFO, WARN, ERROR
```

---

## 🐛 Troubleshooting

### Java Not Found

**Error:**
```
'java' is not recognized as an internal or external command
```

**Solution:**
1. Install JDK 17 from https://adoptium.net/
2. Add Java to PATH environment variable
3. Restart terminal/IDE

**Windows:**
```
System Properties → Environment Variables → PATH
Add: C:\Program Files\OpenJDK\jdk-17\bin
```

---

### Maven Not Found

**Error:**
```
'mvn' is not recognized as an internal or external command
```

**Solution:**
1. Install Maven from https://maven.apache.org/download.cgi
2. Add Maven to PATH environment variable

**Windows:**
```
System Properties → Environment Variables → PATH
Add: C:\apache-maven-3.8.x\bin
```

---

### Port Already in Use

**Error:**
```
Address already in use: bind
```

**Solution - Option 1:** Kill process on port 8080
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <process_id> /F

# macOS/Linux
lsof -i :8080
kill -9 <process_id>
```

**Solution - Option 2:** Use different port
```properties
server.port=8081
```

---

### CORS Error in Frontend

**Error:**
```
Access to XMLHttpRequest blocked by CORS policy
```

**Solution:**
1. Ensure backend is running on `http://localhost:8080`
2. Check `CorsConfig.java` has correct origins
3. Clear browser cache
4. Try incognito/private mode

---

### Products Not Loading

**Steps to Debug:**
1. Open browser DevTools (F12)
2. Go to Network tab
3. Reload page
4. Check if API call to `/api/products` is made
5. Look for errors in Console tab
6. Verify API_CONFIG in `js/config.js`

---

### Login Not Working

**Check:**
1. Is backend running? `mvn spring-boot:run`
2. Are demo credentials correct?
   - Admin: `admin` / `admin123`
   - User: `user` / `user123`
3. Check browser console for errors
4. Clear localStorage: `localStorage.clear()`

---

## 🔑 Demo Credentials

After setup, use these credentials to log in:

**Admin Account:**
- Username: `admin`
- Password: `admin123`
- Role: ADMIN (can CRUD operations)

**User Account:**
- Username: `user`
- Password: `user123`
- Role: USER (view only)

---

## 📱 Testing Different Browsers

Test the application in:
- Chrome/Chromium ✅
- Firefox ✅
- Safari ✅
- Edge ✅

### Browser Console Debugging

1. Open DevTools: `F12` or `Right-click → Inspect`
2. Go to Console tab
3. Check for JavaScript errors
4. Try API calls directly:
```javascript
// In Console
fetch('http://localhost:8080/api/products?page=0&size=5')
  .then(r => r.json())
  .then(d => console.log(d))
```

---

## 🚀 Production Deployment Checklist

Before deploying to production:

- [ ] Change JWT secret in `application.properties`
- [ ] Set `logging.level` to `INFO`
- [ ] Update CORS allowed origins
- [ ] Configure database (MySQL/PostgreSQL)
- [ ] Enable HTTPS/SSL certificates
- [ ] Set up environment variables for sensitive data
- [ ] Configure production API URLs
- [ ] Run security tests
- [ ] Enable rate limiting
- [ ] Set up monitoring and logging
- [ ] Create database backups
- [ ] Test all features thoroughly
- [ ] Document deployment process

---

## 📚 Additional Resources

- **Java Documentation:** https://docs.oracle.com/javase/17/
- **Spring Boot:** https://spring.io/projects/spring-boot
- **FakeStore API:** https://fakestoreapi.com
- **Maven:** https://maven.apache.org
- **JWT:** https://jwt.io

---

## ✅ Completion Checklist

After completing setup:

- [ ] Backend running on port 8080
- [ ] Frontend accessible and loading products
- [ ] Login functionality working
- [ ] Can view product details
- [ ] Can add/edit/delete products
- [ ] Search and filter working
- [ ] Pagination working correctly
- [ ] Responsive design working on mobile
- [ ] No console errors
- [ ] API documentation reviewed

---

**Setup Complete!** 🎉

You now have a fully functional full-stack Online Storefront using FakeStoreAPI.

**Last Updated:** November 26, 2025
