# 2026-spring-github-12-03

Spring Boot REST API project exposing `GET /api/me`, configured with `application.yml`, Docker, and GitHub Actions CI/CD (GHCR).

## Endpoint

- `GET /api/me`
- Response (`200 OK`, `application/json`):
  ```json
  {
    "name": "여준황"
  }
  ```

## Local Run & Test

```bash
./gradlew test
./gradlew bootRun
```

## Docker

```bash
docker compose up --build -d
curl http://localhost:8080/api/me
docker compose down
```

## CI/CD (GitHub Actions + GHCR)

On every push to `main` (or manual `workflow_dispatch`), `.github/workflows/ci-cd.yml`:
1. Runs `./gradlew test` with JDK 21.
2. Builds the multi-stage Docker image and pushes it to `ghcr.io/agheel/2026-spring-github-12-03:latest` (and `sha-<commit>`).
