# Airbnb Application

A backend application built using Spring Boot for managing hotels, rooms,
guests, bookings, payments, and users.

##  Features

- User management
- Hotel management
- Room management
- Guest management
- Booking management
- Payment management
- Inventory management
- Role-based access

##  Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Git & GitHub

## 📁 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.rakesh.project.airBnbApp
│   │       ├── entity
│   │       ├── controller
│   │       ├── service
│   │       └── repository
│   └── resources
│       └── application.properties
└── test

## 🚀 Getting Started

Follow these steps to set up and run the project locally.

### Prerequisites

Make sure you have the following installed:

* Java 25
* Maven
* PostgreSQL
* Git

### Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/airBnbApp.git
cd airBnbApp
```

### Configure the Database

Configure your PostgreSQL database details in `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```



### Run the Application

Using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application will start on the configured server port.

### Build the Project

```bash
./mvnw clean package
```

For Windows:

```powershell
.\mvnw.cmd clean package
```

### Run Tests

```bash
./mvnw test
```

---

## 🔮 Future Improvements

The following features are planned for future versions of the project:

* [ ] Implement REST APIs
* [ ] Add user authentication and authorization
* [ ] Implement role-based access control
* [ ] Add hotel and room search functionality
* [ ] Add booking and cancellation APIs
* [ ] Integrate online payment services
* [ ] Add email notifications
* [ ] Add API documentation using Swagger/OpenAPI
* [ ] Add global exception handling
* [ ] Add comprehensive unit and integration tests
* [ ] Add Docker support
* [ ] Set up CI/CD pipeline
* [ ] Deploy the application to AWS
* [ ] Improve application security and performance


## 👨‍💻 Author

**Rakesh Singh**

* GitHub: [@Rakesh-De-Coder](https://github.com/Rakesh-De-Coder)
* LinkedIn: [Rakesh Kumar Singh](https://www.linkedin.com/in/rakesh-kumar-singh-a98664282/)
