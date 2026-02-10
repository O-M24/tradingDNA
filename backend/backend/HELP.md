# Read Me First

The following was discovered as part of building this project:

* The original package name 'com.example.backend' is replaced by 'com.tradingpsy.backend'.

# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/docs/3.2.3/maven-plugin/reference/html/)
* [Create an OCI image](https://docs.spring.io/spring-boot/docs/3.2.3/maven-plugin/reference/html/#build-image)
* [Spring Web](https://docs.spring.io/spring-boot/docs/3.2.3/reference/htmlsingle/index.html#web)
* [Spring Data JPA](https://docs.spring.io/spring-boot/docs/3.2.3/reference/htmlsingle/index.html#data.sql.jpa-and-spring-data)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)

## Application Setup

### Database (H2)
The application uses an in-memory H2 database for development.

- **Console URL**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User**: `sa`
- **Password**: (leave empty)

### Health Check
Verify the application is running:
- [http://localhost:8080/api/health](http://localhost:8080/api/health) -> Returns `{"status":"OK"}`

### Running the Application
```bash
./mvnw spring-boot:run
```

## Authentication

The API uses JWT (JSON Web Tokens) for authentication.

### Public Endpoints
- `POST /api/auth/register` - Create a new account.
- `POST /api/auth/login` - Authenticate and receive a token.

### Protected Endpoints
All other endpoints require a valid JWT token in the `Authorization` header:
`Authorization: Bearer <your_token>`

### User Roles
- `USER`: Default role for new registrations.
- `ADMIN`: Assigned manually or via database.
