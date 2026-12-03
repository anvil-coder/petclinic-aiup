<!-- Adapted from the AIUP PetClinic reference (github.com/AI-Unified-Process/petclinic, Apache-2.0), see NOTICE. Generated-shape file of the Anvil Coder showcase: the sensors in the `sensors` module read it. -->

# Use Case: View Welcome Page

## Overview

**Use Case ID:** UC-001
**Use Case Name:** View Welcome Page
**Primary Actor:** Visitor
**Goal:** Give a visitor the clinic's identity and the entry points of the application, so the welcome page of the
client can be rendered from one call.
**Status:** Done
**Requirements:** [FR-001, FR-002, C-010](../requirements.md)

The backend serves the welcome page as the API's root resource
([ADR-002](../architecture/adr/ADR-002-http-api-and-angular-client.md): HTTP API first, the Angular client renders it).
Built in the start state of the repository; `UC001ViewWelcomePageTest` proves it.

## Preconditions

None. The resource reads no data.

## Main Success Scenario

1. The client requests the root resource `GET /`.
2. The system answers `200 OK` with a JSON document that names the clinic (`clinic`) and links the areas a visitor
   can navigate to (`links.owners` → `/api/owners`, `links.veterinarians` → `/api/vets`).
3. The client renders the welcome page from that document: the clinic's identity and the main navigation.

## Alternative Flows

None. The root resource is static and has no failure mode of its own; see Failure Postconditions and UC-010.

## Postconditions

### Success Postconditions

- The client holds the clinic's name and the navigation links.
- No application state is changed.

### Failure Postconditions

- The welcome document is not delivered; the client shows the application error (UC-010).
- No application state is changed.

## Business Rules

### BR-001: Anonymous Access

Realizes [GR-001](../business_rules.md#gr-001-anonymous-access).
