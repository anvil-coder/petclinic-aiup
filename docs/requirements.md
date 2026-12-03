<!-- Adapted from the AIUP PetClinic reference (github.com/AI-Unified-Process/petclinic, Apache-2.0), see NOTICE. Generated-shape file of the Anvil Coder showcase: the sensors in the `sensors` module read it. -->

# Requirements

Requirements catalog for PetClinic, derived from [`vision.md`](vision.md).

The **Use Cases** column traces each requirement to the use cases that realize
it. It is the mirror of the `**Requirements:**` line in every
[`use_cases/UC-NNN-*.md`](use_cases/), which is where a link is made: list the
id there, then add the use case here. A `—` marks a requirement no use case
realizes because it constrains how the system is built or tested rather than
what a user does with it; [`architecture/`](architecture/README.md) answers for
those. No sensor reads this file or the use cases' `**Requirements:**` lines yet; this table is the mirror of those
lines.

Statuses reflect the current state of the implementation: a requirement is
**Verified** when every use case that realizes it is *Done* or *Tested*, and so
covered by a `UC*Test`.

## Functional Requirements

| ID     | Title                        | User Story                                                                                                                                              | Use Cases                              | Priority | Status   |
|--------|------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------|----------|----------|
| FR-001 | Welcome Page                 | As a visitor, I want to land on a welcome page that shows the clinic's identity so that I know I am in the right place.                                  | UC-001                                 | High     | Verified |
| FR-002 | Main Navigation              | As a visitor, I want a navigation menu that is present on every screen so that I can reach the home page, owner search, and vet directory from anywhere. | UC-001, UC-010                         | High     | Specified |
| FR-003 | Browse Veterinarians         | As a visitor, I want to see the clinic's veterinarians with the specialties each of them holds so that I know who treats what.                           | UC-002                                 | High     | Specified |
| FR-004 | Register Owner               | As a clinic user, I want to register a new owner with their contact details so that their pets and visits can be tracked from then on.                   | UC-003                                 | High     | Specified |
| FR-005 | Complete Contact Details     | As a clinic user, I want the system to insist on name, address, city, and telephone so that I can always reach an owner about their animal.              | UC-003, UC-006                         | High     | Specified |
| FR-006 | Usable Telephone Number      | As a clinic user, I want telephone numbers rejected unless they are exactly 10 digits so that the number I dial back is actually callable.               | UC-003, UC-006                         | High     | Specified |
| FR-007 | Find Owners by Last Name     | As a clinic user, I want to search owners by the beginning of a last name so that I can find a caller's record from the little they tell me.             | UC-004                                 | High     | Specified |
| FR-008 | Jump to Single Match         | As a clinic user, I want to be taken straight to an owner's record when the search matches only one owner so that I skip a pointless one-row list.       | UC-004                                 | Medium   | Specified |
| FR-009 | Browse All Owners            | As a clinic user, I want an empty search to list every owner so that I can browse the customer base without inventing a search term.                     | UC-004                                 | Low      | Specified |
| FR-010 | Report Unsuccessful Search   | As a clinic user, I want to be told when no owner matches my search so that I can correct the spelling instead of assuming the owner is unknown.         | UC-004                                 | High     | Specified |
| FR-011 | View Owner Record            | As a clinic user, I want one screen showing an owner's contact details, their pets, and each pet's visit history so that I can answer a caller at once.   | UC-005                                 | High     | Specified |
| FR-012 | Act From the Owner Record    | As a clinic user, I want every editing action reachable from the owner's record so that I never have to navigate back to a menu mid-call.                | UC-005                                 | High     | Specified |
| FR-013 | Update Owner                 | As a clinic user, I want to correct an owner's contact details so that the record stays accurate when the owner moves or changes number.                 | UC-006                                 | High     | Specified |
| FR-014 | Add Pet                      | As a clinic user, I want to record a pet's name, date of birth, and species under its owner so that visits can be logged against the right animal.       | UC-007                                 | High     | Specified |
| FR-015 | Distinguishable Pet Names    | As a clinic user, I want a pet name rejected when the same owner already has a pet with that name so that I never log a visit against the wrong animal.  | UC-007, UC-008                         | High     | Specified |
| FR-016 | Plausible Date of Birth      | As a clinic user, I want a date of birth in the future rejected so that an animal's age is never nonsensical.                                            | UC-007, UC-008                         | Medium   | Specified |
| FR-017 | Update Pet                   | As a clinic user, I want to correct a pet's name, date of birth, or species so that mistakes made at registration can be repaired.                       | UC-008                                 | High     | Specified |
| FR-018 | Book Visit                   | As a clinic user, I want to record a visit for a pet with a date and the reason for it so that the animal's history is complete.                         | UC-009                                 | High     | Specified |
| FR-019 | Visit Date Defaults to Today | As a clinic user, I want the visit date pre-filled with today's date so that recording a walk-in takes one field less.                                   | UC-009                                 | Medium   | Specified |
| FR-020 | Stated Reason per Visit      | As a clinic user, I want a visit rejected without a description so that the history explains why the animal came in.                                     | UC-009                                 | High     | Specified |
| FR-021 | Visit History in Context     | As a clinic user, I want a pet's previous visits shown while I book a new one so that I can see whether this is a follow-up.                             | UC-009                                 | Medium   | Specified |
| FR-022 | Confirm Successful Changes   | As a clinic user, I want an explicit confirmation after every saved change so that I know the record was stored and not silently lost.                   | UC-003, UC-006, UC-007, UC-008, UC-009 | High     | Specified |
| FR-023 | Field-Level Correction       | As a clinic user, I want rejected input reported on the offending field with my other entries preserved so that I fix one field instead of retyping all. | UC-003, UC-006, UC-007, UC-008, UC-009 | High     | Specified |
| FR-024 | Plain-Language Error Page    | As a visitor, I want an unexpected failure to produce a readable message with a way back to the home page so that I am never stranded.                   | UC-010                                 | High     | Specified |
| FR-025 | Error Page Demonstration     | As a visitor, I want a route that deliberately fails so that the error handling can be shown without breaking anything.                                  | UC-010                                 | Low      | Specified |

## Non-Functional Requirements

| ID      | Title                          | Requirement                                                                                                                                          | Category        | Use Cases                              | Priority | Status   |
|---------|--------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------|----------------------------------------|----------|----------|
| NFR-001 | Lists Load Incrementally       | Owner and veterinarian lists are served in pages the client asks for one after the other; no list endpoint returns the whole table at once.             | Performance     | UC-002, UC-004                         | High     | Specified |
| NFR-002 | Constant Query Cost per Page   | The rows fetched per page do not grow with the total number of records, so list performance is independent of database size.                          | Scalability     | UC-002, UC-004                         | High     | Specified |
| NFR-003 | Deterministic Ordering         | Every list has a defined sort order: an owner's pets alphabetically by name, a pet's visits by ascending date, a vet's specialties alphabetically.     | Usability       | UC-002, UC-005                         | High     | Specified |
| NFR-004 | No Technical Detail Exposed    | Error responses carry a readable message only; stack traces and other technical detail go to the server log and never to the client.                 | Security        | UC-010                                 | High     | Specified |
| NFR-005 | Navigation Survives Failure    | An error response is a structured problem document the client renders inside its shell, so navigation stays usable after any failure.               | Usability       | UC-010                                 | High     | Specified |
| NFR-006 | Use Case Test Coverage         | Every use case in `use_cases.puml` has at least one automated test, and each test method carries the `@UseCase` annotation naming the use case it covers. | Maintainability | —                                      | High     | Specified |
| NFR-007 | Tests Run in the Project Build | `gradle test` runs every test and the four sensors of the `sensors` module; a red sensor is a red build.                                              | Maintainability | —                                      | High     | Specified |
| NFR-008 | Specification Traceability     | Each use case specification maps to at least one `UC<NNN><Name>Test` class, so any use case can be verified by running one test class.             | Maintainability | —                                      | Medium   | Specified |
| NFR-009 | Schema Matches Entity Model    | The persistence model reproduces every entity, attribute, type, length and constraint in `entity_model.md`.                                           | Maintainability | —                                      | High     | Specified |

## Constraints

| ID    | Title                     | Constraint                                                                                                                                        | Category    | Use Cases                              | Priority | Status   |
|-------|---------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------|-------------|----------------------------------------|----------|----------|
| C-001 | Runtime Platform          | The application runs on Java 25 (the toolchain of the generated build).                                                                           | Technical   | —                                      | High     | Specified |
| C-002 | Application Framework     | The backend uses Spring Boot 3.5.6, the version the generated build pins.                                                                         | Technical   | —                                      | High     | Specified |
| C-003 | HTTP API First            | The backend exposes a JSON API under `/api`; the Angular client is a later increment of the showcase (ADR-002). No server-side UI.                | Technical   | —                                      | High     | Specified |
| C-004 | Persistence Technology    | Database access uses Spring Data JPA, the library the generated build declares for the `adapter` module.                                         | Technical   | —                                      | High     | Specified |
| C-005 | Database Platform         | Tests run against the embedded H2 database of the build; the production database is decided with the hosting increment.                           | Technical   | —                                      | Medium   | Specified |
| C-006 | Hexagonal Layering        | `domain` depends on no framework, `application` on no adapter, the modules form no cycles; `ArchitectureTest` in `sensors` enforces it.           | Technical   | —                                      | High     | Specified |
| C-007 | Sensors Are Part of the Build | The four sensors of the `sensors` module run with `gradle test`; a use case moves to `Done`/`Tested` only with tests behind it.                 | Operational | —                                      | High     | Specified |
| C-008 | Specifications Rule       | `docs/` is the source of truth. Where code and a use case specification disagree, the specification wins and the code is the defect.               | Business    | —                                      | High     | Specified |
| C-009 | Parity With Spring PetClinic | The domain model, terminology, screens, and business rules must follow the original Spring PetClinic sample; deviations require an explicit reason. | Business    | —                                      | High     | Specified |
| C-010 | No Authentication         | The application ships without authentication or enforced authorization; it is assumed to run on a trusted clinic network.                          | Operational | UC-001, UC-002, UC-010                 | High     | Specified |
| C-011 | Reference Data Maintained Externally | Veterinarians, specialties, and pet types are loaded directly into the database; the application provides no screens to maintain them.        | Business    | UC-002, UC-007                         | Medium   | Specified |

## Notes

- **C-010 versus the actor split.** The use case diagram distinguishes a
  *Visitor* (welcome page, vet directory, error page) from a *Clinic User* (all
  owner, pet, and visit management). With no authentication, that separation is
  a matter of which screens exist, not of enforced access control: anyone
  reaching the application can perform Clinic User actions. This is deliberate
  for the demo but would be the first thing to revisit for real deployment.
- **FR-007 is case-sensitive.** UC-004 BR-001 specifies a case-sensitive
  "starts with" match, so searching `smith` does not find *Smith*. Confirm
  whether that is intended before treating it as a requirement rather than a
  faithful reproduction of the original sample's behaviour.
- **NFR gaps.** The vision states no thresholds for page response time,
  availability, concurrent users, or accessibility conformance, and none can be
  recovered from the specifications or the code. If those matter, they need to
  be supplied rather than invented here.
