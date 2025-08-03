# Spring Boot Employee Management System

A comprehensive employee management system built with Spring Boot 2.7.18, providing RESTful APIs for enterprise-level employee and department management.

## 🚀 Features

- **Employee Management**: Complete CRUD operations for employee records
- **Department Management**: Organize employees by departments with hierarchical structure
- **Authentication & Authorization**: JWT-based secure authentication system
- **File Upload**: Integrated MinIO support for file storage and management
- **Pagination**: Advanced pagination and filtering capabilities
- **RESTful APIs**: Clean, well-documented REST endpoints
- **Database Integration**: MySQL database with MyBatis ORM
- **Data Validation**: Comprehensive input validation and error handling

## 🛠️ Technology Stack

- **Backend**: Spring Boot 2.7.18
- **Database**: MySQL 8.0
- **ORM**: MyBatis 2.3.1
- **Security**: JWT (JSON Web Tokens)
- **File Storage**: MinIO Object Storage
- **Documentation**: SpringDoc/OpenAPI 3.0
- **Build Tool**: Maven
- **Java Version**: 1.8+

## 📋 Prerequisites

- Java 8 or higher
- Maven 3.6+
- MySQL 8.0+
- MinIO Server (for file storage)

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone https://github.com/CAIHee/-trae-.git
cd -trae-
```

### 2. Database Setup
Create a MySQL database and update the configuration in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/employee_db?useSSL=false&serverTimezone=UTC
    username: your_username
    password: your_password
```

### 3. MinIO Configuration
Configure MinIO settings in `application.yml`:

```yaml
minio:
  endpoint: http://localhost:9000
  access-key: your-access-key
  secret-key: your-secret-key
  bucket-name: employee-files
```

### 4. Build and Run

**Development Mode:**
```bash
# Using the provided script
bash entrypoint.sh

# Or manually
mvn spring-boot:run
```

**Production Mode:**
```bash
# Build JAR
mvn clean package

# Run production
java -jar target/hello-0.0.1-SNAPSHOT.jar
```

## 📁 Project Structure

```
src/main/java/com/example/hello/
├── HelloApplication.java          # Main application class
├── controller/                    # REST controllers
│   ├── EmpController.java        # Employee endpoints
│   ├── DeptController.java       # Department endpoints
│   ├── LoginController.java      # Authentication endpoints
│   └── FileUploadController.java # File upload endpoints
├── entity/                       # Database entities
│   ├── Emp.java                  # Employee entity
│   ├── Dept.java                 # Department entity
│   └── EmpExpr.java              # Employee experience entity
├── service/                      # Business logic
├── mapper/                       # MyBatis mappers
├── config/                       # Configuration classes
├── utils/                        # Utility classes
└── interceptor/                  # JWT interceptor
```

## 🔌 API Endpoints

### Authentication
- `POST /api/login` - User login
- `POST /api/logout` - User logout

### Employee Management
- `GET /api/emps` - Get all employees (with pagination)
- `GET /api/emps/{id}` - Get employee by ID
- `POST /api/emps` - Create new employee
- `PUT /api/emps/{id}` - Update employee
- `DELETE /api/emps/{id}` - Delete employee

### Department Management
- `GET /api/depts` - Get all departments
- `GET /api/depts/{id}` - Get department by ID
- `POST /api/depts` - Create new department
- `PUT /api/depts/{id}` - Update department
- `DELETE /api/depts/{id}` - Delete department

### File Management
- `POST /api/upload` - Upload file
- `GET /api/files/{filename}` - Download file

## 🧪 Testing

Run the test suite:
```bash
mvn test
```

## 🐳 Docker Support

Build Docker image:
```bash
docker build -t employee-management .
```

Run with Docker:
```bash
docker run -p 8080:8080 employee-management
```

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📞 Support

For support, please open an issue on GitHub or contact the development team.

---

**DevBox: Code. Build. Deploy. We've Got the Rest.**

With DevBox, you can focus entirely on writing great code while we handle the infrastructure, scaling, and deployment. Seamless development from start to production.