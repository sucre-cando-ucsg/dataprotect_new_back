# dataprotect_new_back

Spring Boot backend using **hexagonal architecture** with:
- token-based login (JWT)
- OAuth2 authentication
- Docker containerization
- GitLab CI pipeline

## Architecture

- `domain`: core business model
- `application`: use cases and ports
- `adapters/in`: REST API
- `infrastructure/adapters/out`: token generation and credential validation

## Run locally

```bash
mvn spring-boot:run
```

For stable token validation across restarts, set `APP_AUTH_JWT_SECRET` to a strong random value.

Login endpoint:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

Protected endpoint:

```bash
curl http://localhost:8080/api/auth/me -H "Authorization: Bearer <token>"
```

## OAuth2

Configure your OAuth2 provider (for example GitHub) with Spring Security properties, for example:

- `SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GITHUB_CLIENT_ID`
- `SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GITHUB_CLIENT_SECRET`

## Container

```bash
docker build -t dataprotect-new-back .
docker run -p 8080:8080 dataprotect-new-back
```
