# SETUP INSTRUCTIONS

## Prerequisites Missing

Your system needs:
1. **Maven** - Not found on PATH
2. **MySQL** - Not found on PATH

## Quick Setup Options

### Option 1: Install Maven
Download from: https://maven.apache.org/download.cgi
Add to PATH and run: `mvn spring-boot:run`

### Option 2: Use IDE (Recommended)

#### IntelliJ IDEA:
1. Open IntelliJ IDEA
2. File → Open → Select `userapp` folder
3. Wait for Maven dependencies to download
4. Right-click `Application.java` → Run

#### Eclipse:
1. Open Eclipse
2. File → Import → Existing Maven Projects
3. Select `userapp` folder
4. Right-click `Application.java` → Run As → Java Application

#### VS Code:
1. Install "Extension Pack for Java"
2. Install "Spring Boot Extension Pack"
3. Open `userapp` folder
4. Press F5 or click Run

### Option 3: Install MySQL
Download from: https://dev.mysql.com/downloads/mysql/
Then run the database.sql script

## After Setup

1. Start MySQL server
2. Run database.sql to create database
3. Update application.properties with your MySQL credentials
4. Run the application
5. Open browser: http://localhost:8080

## Current System Info
- Java: 19.0.1 ✓ (Compatible)
- Maven: Not installed ✗
- MySQL: Not installed ✗
