# ADR-003: Spring Data JPA

**Status:** Accepted

## Context

The reference uses jOOQ against a PostgreSQL schema owned by Flyway. The generated build declares
`spring-boot-starter-data-jpa` for the `adapter` module and nothing else for persistence; H2 is on the test class
path.

## Decision

Persistence through JPA entities and Spring Data repositories in `adapter.persistence`, implementing the domain
ports. The schema follows [`../../entity_model.md`](../../entity_model.md) (NFR-009).

## Consequences

Only the libraries the build declares exist for the factory's runs. The production database and schema migration
are decided with the hosting increment.
