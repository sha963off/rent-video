# rent-video

A Spring Boot RESTful API for managing an online video rental system. 

## Features
- User registration with BCrypt password hashing
- Stateless authentication using JWT tokens
- Role-based authorization (CUSTOMER, ADMIN)
- Public signup/login; private endpoints require `Bearer <token>`
- Video management (browse available videos for authenticated users, CRUD for ADMIN)
- Video rental/return with per‑user limit (max 2 active rentals)
- MySQL persistence via Spring Data JPA
- Global exception handling with appropriate HTTP codes

## Running
1. Ensure a MySQL server is running and create database `rent_video`.
2. Update `src/main/resources/application.properties` with proper credentials and optionally adjust `jwt.secret`/`jwt.expiration-ms`.
3. Build and start the application:
   ```bash
   mvn clean package
   java -jar target/rent-video-0.0.1-SNAPSHOT.jar
   ```

## Endpoints
### Public endpoints
- `POST /api/auth/register` – register a new user (email, password, firstName, lastName, role optional)
- `POST /api/auth/login` – obtain JWT by supplying JSON body `{ "email":"...", "password":"..." }`

### Private endpoints (require `Authorization: Bearer <token>`)
- `GET    /api/videos` – list available videos (any authenticated user)
- `GET    /api/videos/{id}` – view single video
- `POST   /api/videos` – create new video (ADMIN only)
- `PUT    /api/videos/{id}` – update video (ADMIN only)
- `DELETE /api/videos/{id}` – delete video (ADMIN only)
- `POST   /api/videos/{id}/rent` – rent a video (CUSTOMER or ADMIN)
- `POST   /api/videos/{id}/return` – return a previously rented video
- `GET    /api/rentals` – view rental history for authenticated user; admins may append `?userEmail=someone@example.com`
- `GET    /api/rentals/active` – view active rentals (same rules)

### Notes
- Users may have at most two active rentals. Attempting to rent a third video will result in a `400 Bad Request`.
- Only available videos are returned by the browse endpoints.

## Testing
Run unit tests with `mvn test`.

## Notes
Use Basic Auth headers with email as username and password. Role defaults to CUSTOMER if omitted during registration.
