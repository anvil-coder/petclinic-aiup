# ADR-005: No authentication

**Status:** Accepted (inherited from the reference, C-010)

## Decision

The application ships without authentication or authorization (GR-001). It is assumed to run on the clinic's own
network and must not be exposed beyond it.

## Consequences

Visitor and Clinic User are roles of the specification, not enforced roles. Adding authentication is the first
change a real deployment needs and changes the use-case view.
