# 2026-spring-github-12-03

Spring Boot REST API project exposing `GET /api/me`.

## Endpoint

- `GET /api/me`
- Response (`200 OK`, `application/json`):
  ```json
  {
    "name": "여준황"
  }
  ```

## Run & Test

```bash
./gradlew test
./gradlew bootRun
```
