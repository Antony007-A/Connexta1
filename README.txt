Connexta - Backend + Frontend package
=====================================

What I generated:
- A Spring Boot (Maven) backend scaffold in `backend/` implementing:
  * POST /api/auth/register/investor
  * POST /api/auth/register/company
  * POST /api/auth/login/investor
  * POST /api/auth/login/company
  The login endpoints return a JWT token (simple implementation).
- Your original frontend (extracted) placed into `frontend/` (so you can serve it statically or integrate).
- database.sql with CREATE DATABASE and table samples in `database.sql`.

How to run (local):
1. Install Java 11+ and Maven, and MySQL server.
2. Create a database and user or edit backend/src/main/resources/application.properties with your MySQL credentials.
   Example:
     spring.datasource.username=root
     spring.datasource.password=your_mysql_password
3. From backend/ run:
     mvn clean package
     java -jar target/connexta-backend-0.0.1-SNAPSHOT.jar
4. The backend will run on port 8080 by default. Your frontend uses fetch('/api/...') so serve frontend files from same origin
   (or enable CORS in the backend; this project already enables CORS for all origins).
5. Default JWT secret is in application.properties — change it for production.

Notes:
- Passwords are stored hashed (BCrypt).
- This is scaffold code — you should review and expand validation, error handling, and security for production use.
- If you want I can help further by adding more endpoints, Dockerfile, or building the jar here (but building requires network for Maven dependencies).

Files included:
- backend/   -> Spring Boot project
- frontend/  -> your website files (unchanged)
- database.sql
- connexta_package.zip (this archive)

