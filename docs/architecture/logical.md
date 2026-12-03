# Logical View

**Question:** Which business building blocks does the system consist of?
**Artifacts:** this document, [`../entity_model.md`](../entity_model.md)
**For the agent:** where new code belongs, which entities exist, which rules hold for an attribute. The entity model
is the schema: do not invent a table when one fits.

## Feature areas

Five business areas, each owning its entities and the use cases it serves. They are areas inside the three layers of
the development view, not modules of their own: `domain.<area>`, `application.<area>`, `adapter.web.<area>` and
`adapter.persistence.<area>` hold one area's code.

```mermaid
flowchart LR
    clinic["clinic<br/>UC-001"]
    vet["vet<br/>UC-002<br/>Vet · Specialty"]
    owner["owner<br/>UC-003…006<br/>Owner"]
    pet["pet<br/>UC-007, UC-008<br/>Pet · PetType"]
    visit["visit<br/>UC-009<br/>Visit"]
    error["error handling<br/>UC-010"]
    owner --> pet
    pet --> visit
```

| Area      | Entities owned                      | Use cases       |
|-----------|-------------------------------------|-----------------|
| `clinic`  | `ClinicProfile` (no table)          | UC-001          |
| `vet`     | `VET`, `SPECIALTY`, `VET_SPECIALTY` | UC-002          |
| `owner`   | `OWNER`                             | UC-003 … UC-006 |
| `pet`     | `PET`, `PET_TYPE`                   | UC-007, UC-008  |
| `visit`   | `VISIT`                             | UC-009          |
| error     | — (the problem document)            | UC-010          |

The clinic is small enough that these are areas, not bounded contexts: one ubiquitous language, one schema. `Owner`
means the same thing everywhere.

## Boundaries

- The domain of one area may reference the domain of another (a `Pet` belongs to an `Owner`); it never references
  an application service or an adapter. `ArchitectureTest` enforces the layer direction, not the area graph.
- An area's use case reaches another area through that area's application service or domain port, never through
  its controller or repository.

## Where a business rule goes

A business rule is not architecture and is not stated here. It is stated in the use case that needs it, or, when
several use cases need it, once in [`../business_rules.md`](../business_rules.md) as a `GR-NNN` rule the use cases
reference.
