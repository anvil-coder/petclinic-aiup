# ADR-002: HTTP API first, Angular client as a later increment

**Status:** Accepted (2026-10-03)

## Context

The reference renders its screens server-side with Vaadin Flow. Anvil Coder's stack profiles and guardrail packs cover
Spring Boot and Angular; a second UI technology would be maintained for one demo.

## Decision

The backend exposes a JSON API under `/api`. The use cases are specified against that API; the Angular client is a
later increment of the showcase and gets its own use-case steps when it is built.

## Consequences

Use cases UC-003 to UC-010 still carry the reference's screen flows with a note; each is re-specified when built.
End-to-end test cases (`TC-NNN`) need the client and stay `Specified` until then.
