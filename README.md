# Primary Health Centre Monitoring and Management System

A comprehensive web-based application for managing Primary Health Centre operations, built with Spring Boot, Thymeleaf, and MySQL.

## 🏥 Features

### User Authentication & Authorization
- Role-based access control (Admin, Doctor, Nurse, Receptionist)
- Secure login/logout functionality
- User registration with role assignment

### Patient Management
- Register new patients with complete demographic details
- Search and filter patients by name
- View and update patient records
- Medical history tracking

### Doctor Management
- Add and manage doctor profiles
- Specialization-based categorization
- Professional credentials tracking

### Appointment Scheduling
- Schedule, reschedule, and cancel appointments
- Doctor-wise appointment viewing
- Daily appointment statistics

### Medical Records
- Add diagnosis, prescriptions, and treatment notes
- Patient medical history tracking
- Visit date and vital signs recording

### Pharmacy & Inventory
- Medicine stock management
- Expiry date tracking
- Reorder level alerts
- Low stock notifications

### Dashboard & Analytics
- Real-time statistics
- Today's patient registrations
- Appointment counts
- Quick action buttons

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.5.7
- **Frontend**: Thymeleaf, Bootstrap 5.1.3
- **Database**: MySQL 8.0
- **Security**: Spring Security
- **Build Tool**: Maven
- **Java Version**: 17

## 📋 Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## 🚀 Setup Instructions

### 1. Database Setup
```sql
CREATE DATABASE phc_management;
```

### 2. Configure Database Connection
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/phc_management?createDatabaseIfNotExist=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Build and Run
```bash
# Clone the repository
git clone <repository-url>
cd demo

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### 4. Access the Application
- URL: http://localhost:8080
- The application will automatically create the database schema and populate sample data

## 👥 Default User Accounts

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Doctor | doctor1 | doctor123 |
| Nurse | nurse1 | nurse123 |
| Receptionist | receptionist1 | receptionist123 |

## 📁 Project Structure

```
src/main/java/com/example/demo/
├── config/                 # Configuration classes
│   ├── SecurityConfig.java
│   ├── CustomUserDetailsService.java
│   └── DataInitializer.java
├── controller/             # Web controllers
│   ├── AuthController.java
│   ├── DashboardController.java
│   └── PatientController.java
├── entity/                 # JPA entities
│   ├── User.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Appointment.java
│   ├── MedicalRecord.java
│   └── Medicine.java
├── repository/             # Data access layer
│   ├── UserRepository.java
│   ├── PatientRepository.java
│   ├── DoctorRepository.java
│   ├── AppointmentRepository.java
│   ├── MedicalRecordRepository.java
│   └── MedicineRepository.java
├── service/                # Business logic layer
│   ├── UserService.java
│   ├── PatientService.java
│   └── AppointmentService.java
└── DemoApplication.java    # Main application class

src/main/resources/
├── templates/              # Thymeleaf templates
│   ├── fragments/
│   │   └── layout.html
│   ├── auth/
│   │   ├── login.html
│   │   └── register.html
│   ├── dashboard/
│   │   └── index.html
│   └── patients/
│       ├── list.html
│       └── form.html
└── application.properties  # Application configuration
```

## 🔐 Security Features

- Password encryption using BCrypt
- Role-based access control
- CSRF protection
- Session management
- Secure authentication endpoints

## 📊 Database Schema

The application uses the following main entities:
- **Users**: System users with role-based access
- **Patients**: Patient demographic and medical information
- **Doctors**: Healthcare provider profiles
- **Appointments**: Scheduling system
- **Medical Records**: Patient visit records
- **Medicines**: Pharmacy inventory

## 🎯 Usage Guidelines

### For Administrators
- Manage all system users
- Access all modules and reports
- Configure system settings

### For Doctors
- View assigned appointments
- Add medical records and prescriptions
- Access patient medical history

### For Nurses
- Manage pharmacy inventory
- Track medicine stock levels
- Handle medicine dispensing

### For Receptionists
- Register new patients
- Schedule appointments
- Manage patient information

## 🔧 Customization

### Adding New Roles
1. Update `User.Role` enum in `User.java`
2. Modify security configuration in `SecurityConfig.java`
3. Update navigation templates

### Adding New Modules
1. Create entity classes
2. Add repository interfaces
3. Implement service classes
4. Create controllers
5. Design Thymeleaf templates

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials
   - Ensure database exists

2. **Port Already in Use**
   - Change server port in `application.properties`
   - Kill existing processes on port 8080

3. **Authentication Issues**
   - Clear browser cache
   - Check user credentials
   - Verify user roles

## 📝 License

This project is developed for educational purposes as part of Software Engineering coursework.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📞 Support

For support and questions, please contact the development team or create an issue in the repository.