# Primary Health Centre Management System - Setup Guide

## 📋 Prerequisites

Before setting up the application, ensure you have the following installed:

### Required Software
- **Java Development Kit (JDK) 17 or higher**
  - Download from: https://adoptium.net/
  - Verify installation: `java -version`

- **MySQL Server 8.0 or higher**
  - Download from: https://dev.mysql.com/downloads/mysql/
  - Alternative: Use XAMPP or WAMP for Windows

- **Maven 3.6 or higher**
  - Download from: https://maven.apache.org/download.cgi
  - Verify installation: `mvn -version`

- **IDE (Optional but recommended)**
  - IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## 🗄️ Database Setup

### Step 1: Start MySQL Server
```bash
# On Windows (if MySQL is installed as service)
net start mysql

# On macOS/Linux
sudo systemctl start mysql
# or
sudo service mysql start
```

### Step 2: Create Database
```sql
-- Connect to MySQL as root user
mysql -u root -p

-- Create database
CREATE DATABASE phc_management;

-- Create a dedicated user (optional but recommended)
CREATE USER 'phc_user'@'localhost' IDENTIFIED BY 'phc_password';
GRANT ALL PRIVILEGES ON phc_management.* TO 'phc_user'@'localhost';
FLUSH PRIVILEGES;

-- Exit MySQL
EXIT;
```

### Step 3: Import Schema (Optional)
If you want to manually create tables and sample data:
```bash
mysql -u root -p phc_management < database_schema.sql
```

## ⚙️ Application Configuration

### Step 1: Update Database Configuration
Edit `src/main/resources/application.properties`:

```properties
# For root user
spring.datasource.url=jdbc:mysql://localhost:3306/phc_management?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_mysql_root_password

# For dedicated user (recommended)
spring.datasource.url=jdbc:mysql://localhost:3306/phc_management?createDatabaseIfNotExist=true
spring.datasource.username=phc_user
spring.datasource.password=phc_password
```

### Step 2: Verify Other Settings
Ensure these settings are correct in `application.properties`:
```properties
# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Server Configuration
server.port=8080
```

## 🚀 Building and Running the Application

### Method 1: Using Maven Command Line

1. **Navigate to project directory**
   ```bash
   cd path/to/demo
   ```

2. **Clean and compile**
   ```bash
   mvn clean compile
   ```

3. **Run tests (optional)**
   ```bash
   mvn test
   ```

4. **Package the application**
   ```bash
   mvn clean package
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

### Method 2: Using IDE

1. **Import Project**
   - Open your IDE
   - Import as Maven project
   - Select the `demo` folder

2. **Run Application**
   - Locate `DemoApplication.java`
   - Right-click and select "Run"

### Method 3: Using JAR File

1. **Build JAR**
   ```bash
   mvn clean package -DskipTests
   ```

2. **Run JAR**
   ```bash
   java -jar target/demo-0.0.1-SNAPSHOT.jar
   ```

## 🌐 Accessing the Application

### Application URLs
- **Main Application**: http://localhost:8080
- **Login Page**: http://localhost:8080/login
- **Registration**: http://localhost:8080/register

### Default User Accounts

| Role | Username | Password | Access Level |
|------|----------|----------|--------------|
| Admin | admin | admin123 | Full system access |
| Doctor | doctor1 | doctor123 | Medical records, appointments |
| Nurse | nurse1 | nurse123 | Pharmacy, patient care |
| Receptionist | receptionist1 | receptionist123 | Appointments, patient registration |

## 🔧 Troubleshooting

### Common Issues and Solutions

#### 1. Database Connection Failed
**Error**: `Communications link failure`

**Solutions**:
- Verify MySQL server is running
- Check database credentials in `application.properties`
- Ensure database `phc_management` exists
- Check firewall settings

#### 2. Port 8080 Already in Use
**Error**: `Port 8080 was already in use`

**Solutions**:
- Change port in `application.properties`: `server.port=8081`
- Kill process using port 8080:
  ```bash
  # Windows
  netstat -ano | findstr :8080
  taskkill /PID <process_id> /F
  
  # macOS/Linux
  lsof -ti:8080 | xargs kill -9
  ```

#### 3. Maven Build Failures
**Error**: Various Maven-related errors

**Solutions**:
- Ensure Java 17+ is installed and JAVA_HOME is set
- Clear Maven cache: `mvn clean`
- Update Maven dependencies: `mvn clean install -U`
- Check internet connection for dependency downloads

#### 4. Application Starts but Login Fails
**Error**: Authentication errors

**Solutions**:
- Check if sample data was created (look for console logs)
- Verify password encoding is working
- Try creating a new user via registration page
- Check database for user records

#### 5. Thymeleaf Template Errors
**Error**: Template parsing errors

**Solutions**:
- Ensure all template files are in `src/main/resources/templates/`
- Check template syntax and Thymeleaf expressions
- Verify Bootstrap CDN links are accessible

## 📊 Verifying Installation

### 1. Check Application Startup
Look for these messages in the console:
```
=== Primary Health Centre Management System Started ===
Access the application at: http://localhost:8080
Default login credentials:
Admin: admin / admin123
...
```

### 2. Test Database Connection
- Navigate to http://localhost:8080
- If login page loads, database connection is working
- Try logging in with default credentials

### 3. Test Core Functionality
- Login as admin
- Navigate to Patients section
- Verify sample patients are displayed
- Try adding a new patient

## 🔄 Development Mode

For development with auto-reload:

1. **Enable DevTools** (add to `pom.xml`):
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-devtools</artifactId>
       <scope>runtime</scope>
   </dependency>
   ```

2. **Run with profile**:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```

## 📝 Next Steps

After successful setup:

1. **Explore the Application**
   - Login with different roles
   - Test patient registration
   - Schedule appointments
   - Add medical records

2. **Customize Configuration**
   - Update application properties
   - Modify security settings
   - Add custom validation rules

3. **Extend Functionality**
   - Add new modules
   - Create custom reports
   - Implement additional features

## 🆘 Getting Help

If you encounter issues not covered in this guide:

1. Check the main README.md file
2. Review application logs in the console
3. Verify all prerequisites are correctly installed
4. Ensure database permissions are properly set

## 📞 Support

For additional support:
- Check project documentation
- Review Spring Boot documentation
- Consult MySQL documentation
- Contact the development team