# Existing technology stack

- Language/runtime: Java 17 (`backend/pom.xml`, `java.version`).
- Build: Maven Wrapper and Maven; packaging type `war`.
- Framework: Spring Boot `4.2.0` parent.
- Web: `spring-boot-starter-webmvc`.
- Persistence: Spring Data JPA and PostgreSQL JDBC runtime driver.
- Security: Spring Security and OAuth2 Resource Server starter are declared, but the current security configuration permits every request.
- Validation: Spring Boot validation starter.
- API documentation: Springdoc OpenAPI `3.2.0`.
- AI integration: Spring AI BOM `2.1.0`, OpenAI starter configured with DeepSeek base URL.
- Code generation: Lombok.
- Tests: Spring Boot test starters and one context-load test.

## Runtime configuration observed

- HTTP port: `8080`.
- PostgreSQL URL: `jdbc:postgresql://localhost:5432/skillcheck`.
- AI key: `${DEEPSEEK_API_KEY}`.
- JPA schema mode: `update`.

## Authentication-specific finding

No JWT issuer/secret, token encoder/decoder, authentication manager, password encoder, refresh-token store, mail sender, or authentication service was found in the inspected Java source. The OAuth2 resource-server dependency is therefore not sufficient evidence that the declared authentication endpoints are implemented.

## Security-sensitive configuration

`backend/src/main/resources/application.properties` contains a literal PostgreSQL password. This is an observed configuration issue, not a redesign recommendation; it should be treated as a secret exposure during operational review.
