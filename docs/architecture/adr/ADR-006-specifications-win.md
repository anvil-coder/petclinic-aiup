# ADR-006: Where code and specification disagree, the specification wins

**Status:** Accepted (C-008)

## Decision

`docs/` is the source of truth. A use case, business rule or test case that contradicts the code names a defect in
the code. The status line of a use case moves to `Done` or `Tested` only with the tests behind it; the sensor turns
the coverage requirement on at exactly that line.

## Consequences

The showcase of this repository is built on that rule: UC-002 is specified as `Done` without code, so the
build is red until the factory builds it with annotated tests.
