# spring-oauth2-impl

Spring Boot 3 OAuth2 client demo with Google, GitHub, and Facebook login, plus Logstash/ELK-friendly structured logging.

## What It Does
- OAuth 2.0 login via Spring Security for Google, GitHub, and Facebook.
- Public and protected REST endpoints.
- Logback configured to ship logs to Logstash over TCP (port 5044) and to console.

## Tech Stack
- Java 17
- Spring Boot 3.5.x
- Spring Security OAuth2 Client
- Logback + logstash-logback-encoder

## Endpoints
- `GET /api/public` - public endpoint
- `GET /api/public/test` - emits sample logs
- `GET /api/public/who` - shows server port
- `GET /api/private` - protected, requires OAuth2 login

## Configuration
This project loads secrets from a local `.env` file (not committed). The app imports it via `spring.config.import=optional:file:.env`.

Create a `.env` file in the project root:

```env
GOOGLE_CLIENT_ID=your_google_client_id
GOOGLE_CLIENT_SECRET=your_google_client_secret

GITHUB_CLIENT_ID=your_github_client_id
GITHUB_CLIENT_SECRET=your_github_client_secret

FACEBOOK_CLIENT_ID=your_facebook_client_id
FACEBOOK_CLIENT_SECRET=your_facebook_client_secret
```

## Logging (ELK)
Logback is configured in `src/main/resources/logback-spring.xml` with:
- Console appender
- Logstash TCP appender targeting `localhost:5044`

Start Logstash to receive logs, then run the app and hit `/api/public/test` to generate events.

## Run Locally
```bash
./mvnw spring-boot:run
```
Then open:
- `http://localhost:8080/api/public`
- `http://localhost:8080/api/private` (redirects to OAuth2 login)

## Notes
- CSRF is disabled for simplicity in this REST-only example.
- Default success URL is `/api/private` after login.
