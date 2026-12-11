# Architecture index

This index is not the full contract. Do not implement from this file alone; follow the artifact paths below.

## Analysis scope

The project-level views inventory the backend. Implementation-fidelity artifacts are scoped to the requested `AuthController` boundary and its directly visible identity model. No migration seam was inferred because the request did not declare a partial migration or rewrite target.

## Implementation Guide

### Global artifacts

- `unit_graph.yaml` — read for the `auth-api` route boundary, exported method signatures and dynamic Spring annotation entry point.
- `wire_contracts.yaml` — filter `unit: auth-api`; preserve the five route groups and their HTTP methods, paths, request shapes and return shapes.
- `shared_modules.yaml` — no shared module was found within the scoped unit; the identity model is documented in `data-model.md` but is not injected into the controller.
- `cross_unit_state.yaml` — no flows were found statically.
- `project-structure.md`, `tech-stack.md`, `data-model.md` — read for the surrounding Spring/JPA architecture and existing runtime configuration.

### Unit: auth-api

- external trigger: REST routes under `/api/v1/auth`.
- `units/auth-api/behavior.yaml` — preserve observable framework error behavior and the synchronous/no-transaction boundary recorded from source.
- `units/auth-api/bindings.yaml` — preserve `@RestController`, base route, OpenAPI metadata and route declarations.
- `units/auth-api/unit_decomposition.yaml` — advisory split candidates only; `commit: false` means no split is decided here.
- `wire_contracts.yaml` rows for `auth-api` — preserve external route contracts.
- `shared_modules.yaml` rows where `used_by_units` includes `auth-api` — none currently exist; revisit if an authentication service is introduced.

Before DONE, report: artifacts read, each implemented `must_preserve`/`must_appear_in_target` item, unresolved token/password/email semantics, and build/test/runtime evidence.
