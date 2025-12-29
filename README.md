# User Application - Spring Boot Web Application

A complete user management web application built with **Java 11**, **Spring Boot**, **MySQL**, and **Thymeleaf** with JavaScript validation.

## Features

✅ User Registration (Signup)  
✅ User Login with Authentication  
✅ Session Management  
✅ Home Dashboard  
✅ Update Profile  
✅ Logout Functionality  
✅ Client-side JavaScript Validation  
✅ Responsive UI Design  

---

## Tech Stack

- **Backend**: Java 11, Spring Boot 2.7.14
- **Frontend**: HTML5, Thymeleaf, JavaScript, CSS3
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA (Hibernate)
- **Server**: Embedded Tomcat
- **Build Tool**: Maven

---

## Project Structure

```
userapp/
├── src/
│   └── main/
│       ├── java/com/ainexus/userapp/
│       │   ├── controller/
│       │   │   └── UserController.java
│       │   ├── service/
│       │   │   └── UserService.java
│       │   ├── repository/
│       │   │   └── UserRepository.java
│       │   ├── model/
│       │   │   └── User.java
│       │   └── Application.java
│       └── resources/
│           ├── templates/
│           │   ├── signup.html
│           │   ├── login.html
│           │   ├── home.html
│           │   └── update-profile.html
│           ├── static/
│           └── application.properties
├── pom.xml
├── database.sql
└── README.md
```

---

## Prerequisites

Before running this application, ensure you have:

1. **Java 11** or higher installed
   ```bash
   java -version
   ```

2. **Maven 3.6+** installed
   ```bash
   mvn -version
   ```

3. **MySQL 8.0+** installed and running
   ```bash
   mysql --version
   ```

---

## Database Setup

### Step 1: Start MySQL Server

Make sure your MySQL server is running on `localhost:3306`

### Step 2: Create Database and Table

Run the SQL script provided:

```bash
mysql -u root -p < database.sql
```

Or manually execute:

```sql
CREATE DATABASE IF NOT EXISTS userapp_db;
USE userapp_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### Step 3: Configure Database Credentials

Edit `src/main/resources/application.properties` if your MySQL credentials are different:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/userapp_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```

---

## How to Run the Application

### Method 1: Using Maven

1. Navigate to the project directory:
   ```bash
   cd userapp
   ```

2. Clean and build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

### Method 2: Using JAR file

1. Build the JAR:
   ```bash
   mvn clean package
   ```

2. Run the JAR:
   ```bash
   java -jar target/userapp-1.0.0.jar
   ```

### Method 3: Using IDE (Eclipse/IntelliJ)

1. Import the project as a Maven project
2. Right-click on `Application.java`
3. Select **Run As → Java Application**

---

## Access the Application

Once the application starts successfully, open your browser and navigate to:

```
http://localhost:8080
```

You will be redirected to the **Login** page.

---

## Application Flow

### 1. **Signup** (`/signup`)
- New users can register with:
  - Username (min 3 characters)
  - Email (unique, valid format)
  - Password (min 6 characters)
  - Address (min 5 characters)
- JavaScript validates all fields in real-time
- On success → Redirects to Login page

### 2. **Login** (`/login`)
- Existing users can login with:
  - Email
  - Password
- Credentials are authenticated against the database
- On success → Redirects to Home page
- On failure → Shows error message

### 3. **Home** (`/home`)
- Displays welcome message with username
- Shows user's email and address
- Options:
  - **Update Profile** button
  - **Logout** button (with confirmation)

### 4. **Update Profile** (`/update-profile`)
- Users can edit:
  - Username
  - Address
- Fields are pre-filled with current values
- JavaScript validation ensures data quality
- On save → Updates database and redirects to Home
- **Cancel** button returns to Home without saving

### 5. **Logout** (`/logout`)
- Invalidates the session
- Redirects to Login page

---

## API Endpoints

| Method | Endpoint           | Description              |
|--------|--------------------|--------------------------|
| GET    | `/`                | Redirect to login        |
| GET    | `/signup`          | Show signup page         |
| POST   | `/signup`          | Register new user        |
| GET    | `/login`           | Show login page          |
| POST   | `/login`           | Authenticate user        |
| GET    | `/home`            | Show home dashboard      |
| GET    | `/update-profile`  | Show update profile page |
| POST   | `/update-profile`  | Update user details      |
| GET    | `/logout`          | Logout user              |

---

## Validation Rules

### Signup Form:
- **Username**: Minimum 3 characters
- **Email**: Valid email format, must be unique
- **Password**: Minimum 6 characters
- **Address**: Minimum 5 characters

### Update Profile Form:
- **Username**: Minimum 3 characters
- **Address**: Minimum 5 characters

All validations are performed both on:
- **Client-side**: JavaScript (real-time feedback)
- **Server-side**: Spring Boot (security)

---

## Session Management

- Sessions are created upon successful login
- Session stores: `userId` and `username`
- Protected routes check for valid session
- Logout invalidates the session completely

---

## Troubleshooting

### Issue: Application fails to start

**Solution**: Check if MySQL is running and credentials are correct in `application.properties`

### Issue: Port 8080 already in use

**Solution**: Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue: Database connection error

**Solution**: Verify MySQL is running:
```bash
mysql -u root -p
```

### Issue: Email already exists error

**Solution**: The email must be unique. Use a different email or delete the existing user from the database.

---

## Future Enhancements

- Password encryption (BCrypt)
- Email verification
- Forgot password functionality
- Profile picture upload
- Admin panel
- Spring Security integration
- REST API endpoints
- Unit and Integration tests

---

## Author

**AI Nexus Development Team**

---

## License

This project is open-source and available for educational purposes.

---

## Support

For issues or questions, please create an issue in the repository or contact the development team.

---

**Happy Coding! 🚀**
