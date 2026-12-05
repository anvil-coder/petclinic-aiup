<!-- Adapted from the AIUP PetClinic reference (github.com/AI-Unified-Process/petclinic, Apache-2.0), see NOTICE. Generated-shape file of the Anvil Coder showcase: the sensors in the `sensors` module read it. -->

# Use Case: View Veterinarians

## Overview

**Use Case ID:** UC-002
**Use Case Name:** View Veterinarians
**Primary Actor:** Visitor
**Goal:** Browse the list of veterinarians employed at the clinic along with their specialties.
**Status:** Implemented
**Requirements:** [FR-003, NFR-001, NFR-002, NFR-003, C-010, C-011](../requirements.md)

The status line is the assignment of this showcase: this use case is specified as done and is not
built yet, so `UseCaseTraceabilityTest` in the `sensors` module is red until the main success scenario, the
alternative flow and the three business rules each have a test behind them. Where this text and the code disagree,
this text wins (C-008).

## Preconditions

- Veterinarians and their specialties are reference data loaded directly into the database (C-011); the
  application offers no endpoint to maintain them.

## Main Success Scenario

1. The client requests the veterinarians `GET /api/vets`, optionally with the page it wants (`page`, zero-based,
   and `size`; defaults `0` and `20`).
2. The system retrieves that page of veterinarians, ordered by last name and then first name.
3. The system answers `200 OK` with a JSON page: `content` holds one entry per veterinarian with `firstName`,
   `lastName` and `specialties` (the names, alphabetically; an empty array when the veterinarian holds none);
   `page`, `size`, `totalElements` and `hasNext` describe the page.
4. The client requests the following pages while `hasNext` is `true`, until all veterinarians have been shown.

## Alternative Flows

### A1: No Veterinarians Registered

**Trigger:** The clinic has no veterinarians recorded (step 2).
**Flow:**

1. The system answers `200 OK` with an empty `content`, `totalElements` `0` and `hasNext` `false`.
2. Use case ends.

## Postconditions

### Success Postconditions

- The client holds the requested page of veterinarians with their specialties.
- No data is modified.

### Failure Postconditions

- On a data-access error the system answers with the application error (UC-010) and no list is delivered.

## Business Rules

### BR-001: Lazy Loading

Realizes [GR-002](../business_rules.md#gr-002-lazy-loading-of-lists).

The list in question is the veterinarians list: it is served page by page, never as a whole.

### BR-002: Specialty Ordering

Realizes [GR-003](../business_rules.md#gr-003-deterministic-ordering).

The order in question is a veterinarian's specialties, alphabetically by name.

### BR-003: Anonymous Access

Realizes [GR-001](../business_rules.md#gr-001-anonymous-access).
