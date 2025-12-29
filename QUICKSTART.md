# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Setup MySQL Database
```bash
# Login to MySQL
mysql -u root -p

# Run these commands
CREATE DATABASE userapp_db;
USE userapp_db;

# Create users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    INDEX idx_email (email)
);

# Exit MySQL
exit;
```

### Step 2: Configure Database (if needed)
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Step 3: Run the Application
```bash
# Navigate to project directory
cd userapp

# Run with Maven
mvn spring-boot:run
```

### Step 4: Access the Application
Open browser: **http://localhost:8080**

---

## 📝 Test the Application

### Create a Test User:
1. Go to http://localhost:8080
2. Click "Sign up here"
3. Fill in the form:
   - Username: `testuser`
   - Email: `test@example.com`
   - Password: `password123`
   - Address: `123 Test Street`
4. Click "Sign Up"

### Login:
1. Use the credentials:
   - Email: `test@example.com`
   - Password: `password123`
2. Click "Login"

### Update Profile:
1. Click "Update Profile"
2. Change username or address
3. Click "Save Changes"

### Logout:
1. Click "Logout"
2. Confirm logout

---

## ⚡ Common Commands

### Build the project:
```bash
mvn clean install
```

### Run tests:
```bash
mvn test
```

### Create JAR file:
```bash
mvn clean package
```

### Run JAR:
```bash
java -jar target/userapp-1.0.0.jar
```

---

## 🔧 Troubleshooting

**MySQL Connection Error?**
- Check if MySQL is running: `mysql -u root -p`
- Verify credentials in `application.properties`

**Port 8080 in use?**
- Change port in `application.properties`: `server.port=8081`

**Build fails?**
- Check Java version: `java -version` (should be 11+)
- Check Maven: `mvn -version`

---

## 📱 Features Overview

✅ **Signup**: Register with username, email, password, address  
✅ **Login**: Authenticate with email and password  
✅ **Home**: View profile information  
✅ **Update**: Edit username and address  
✅ **Logout**: End session securely  
✅ **Validation**: Real-time JavaScript validation  
✅ **Session**: Secure session management  

---

## 🎯 Project Structure

```
userapp/
├── src/main/java/          # Java source code
├── src/main/resources/     # HTML templates & config
├── pom.xml                 # Maven dependencies
├── database.sql            # Database schema
└── README.md               # Full documentation
```

---

**Need help? Check README.md for detailed documentation!**
