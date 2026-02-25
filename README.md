# rent-video

A Spring Boot RESTful API for managing an online video rental system. 

## Features
- User registration with BCrypt password hashing
- Basic Authentication for all private endpoints
- Role-based authorization (CUSTOMER, ADMIN)
- Video management (browse for any authenticated user, CRUD for ADMIN)
- MySQL persistence via Spring Data JPA
- Global exception handling with appropriate HTTP codes

## Running
1. Ensure a MySQL server is running and create database `rent_video`.
2. Update `src/main/resources/application.properties` with proper credentials.
3. Build and start the application:
   ```bash
   mvn clean package
   java -jar target/rent-video-0.0.1-SNAPSHOT.jar
   ```

## Endpoints
### Public
- `POST /api/auth/register` – register a new user (email, password, firstName, lastName, role optional)
- `GET  /api/auth/login` – simple authentication check (requires Basic Auth header)

### Private (require Basic Auth)
- `GET    /api/videos` – list all videos (any authenticated user)
- `GET    /api/videos/{id}` – view single video
- `POST   /api/videos` – create new video (ADMIN only)
- `PUT    /api/videos/{id}` – update video (ADMIN only)
- `DELETE /api/videos/{id}` – delete video (ADMIN only)

## Testing
Run unit tests with `mvn test`.

## Notes
Use Basic Auth headers with email as username and password. Role defaults to CUSTOMER if omitted during registration.
