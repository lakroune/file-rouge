# Project structure

## Classification

Backend Spring Boot/Maven, packaged as a WAR. No frontend module is present under the repository root; `docker-compose.yml` and the PostgreSQL configuration indicate a backend with a relational database dependency.

## Entry points and configuration

- `backend/src/main/java/youcode/ma/SkillCheckAI/SkillCheckAiApplication.java:7` — Spring Boot application entry point.
- `backend/src/main/java/youcode/ma/SkillCheckAI/ServletInitializer.java` — servlet-container/WAR bootstrap.
- `backend/src/main/resources/application.properties` — datasource, server port and Spring AI configuration.
- `backend/src/main/java/youcode/ma/SkillCheckAI/security/SecurityConfig.java:9` — HTTP security filter chain.

## Layers

| Layer/package | Files | Observed responsibility |
|---|---:|---|
| controllers | 19 | REST resources under `/api/v1`; `AuthController` uses `/api/v1/auth` |
| dto/requests | 17 | input DTOs for resource operations |
| dto/responses | 18 | output DTOs |
| entities | 18 | JPA persistent model |
| repositories | 18 | Spring Data persistence interfaces |
| services | 18 | service contracts |
| services/impls | 18 | service implementations |
| mappers | 18 | entity/DTO conversion |
| enums | 9 | domain status and type values |
| security | 1 | global HTTP security configuration |
| integrations/ai | present | DeepSeek/Spring AI integration |

## Functional areas

- Authentication and token lifecycle: `AuthController`.
- User, admin, learner and trainer management.
- Projects, requirements, deliverables and code analysis.
- Evaluation sessions, questions, answers, solutions and scoring.
- Competencies, promotions and practical situations.

The detailed implementation-fidelity unit in this analysis is the authentication API requested through `AuthController.java`; the other controllers are inventory evidence for the surrounding project boundary.
