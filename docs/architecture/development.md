# Development View

**Question:** How is the code organized, built and kept honest?
**For the agent:** the view to read before writing anything under `src/main/java`. Most of it is enforced by
`sensors/src/test/java/tech/anvilcoder/petclinic/sensors/ArchitectureTest.java` (ArchUnit); a rule that contradicts
this document is the rule that is wrong, and the two change in the same commit.

## Technology stack

| Concern               | Choice                                    | Decided in                                         |
|-----------------------|-------------------------------------------|----------------------------------------------------|
| Language / runtime    | Java 25 (Gradle toolchain)                | C-001                                              |
| Application framework | Spring Boot 3.5.6 (BOM import)            | C-002                                              |
| API                   | JSON over HTTP under `/api`, Spring MVC   | [ADR-002](adr/ADR-002-http-api-and-angular-client.md) |
| Persistence           | Spring Data JPA                           | [ADR-003](adr/ADR-003-spring-data-jpa.md)          |
| Database              | H2 in the build; production decided later | C-005                                              |
| Build                 | Gradle, four modules, no wrapper          | [ADR-001](adr/ADR-001-hexagonal-modules.md)        |
| Tests                 | JUnit 5, Spring Boot Test, MockMvc        | [`testing.md`](testing.md)                         |
| Architecture tests    | ArchUnit 1.4.2 in the `sensors` module    | [ADR-004](adr/ADR-004-sensors-in-the-build.md)     |

The build files win over this table. Only the libraries the build declares exist; an import without a declared
dependency fails the build.

## Module layout

Four Gradle modules under the base package `tech.anvilcoder.petclinic`:

```
domain/        records, value objects, domain services, ports (interfaces) — no framework, no Jakarta
application/   use-case services (@Service, @Transactional), request validation types
adapter/       Application (the @SpringBootApplication, root package), adapter.web (controllers),
               adapter.persistence (JPA entities, Spring Data repositories implementing the domain ports)
sensors/       the four sensors and the @UseCase / @TestCase annotations the tests carry
```

Inside each layer the code is grouped by area ([`logical.md`](logical.md)): `domain.vet`, `application.vet`,
`adapter.web.vet`, `adapter.persistence.vet`.

## Dependency rules (enforced)

1. `domain` depends on nothing of the framework and on no other layer: no `org.springframework`, no
   `jakarta.persistence`, no `jakarta.servlet`.
2. `application` does not reach into `adapter`. It talks to ports; which adapter answers is wiring.
3. The three layers form no cycles.

A rule can match no classes while an area does not exist yet; a layer must hold at least one class for ArchUnit
to evaluate the rule, which is why the start state builds UC-001 through all three.

## Conventions

- One controller per area, mapping `/api/<area>`; one application service per area; one JPA entity and one Spring
  Data repository per table of [`../entity_model.md`](../entity_model.md); the domain port the repository
  implements is named `<Entity>Port`.
- Domain types are records where they are values. Identifiers are server-assigned.
- A list endpoint takes `page` and `size` and answers `content`, `page`, `size`, `totalElements`, `hasNext`
  (GR-002).
- Error responses are problem documents ([`process.md`](process.md) › Errors).
- Names and comments are English. A comment says why, the code says what.

## Build

```
gradle test            # everything, the sensors included — the build the factory's VERIFY gate runs
gradle :sensors:test   # the four sensors alone
```

There is no Gradle wrapper: the build runs where `gradle` 9 and a JDK 25 are installed (the factory's builder
image, or `docker run --rm -v "$PWD":/w -w /w gradle:9-jdk25 gradle test`).
