# Testing

Read this before writing or changing a test.

## Where tests live

Every module has its own `src/test/java`. A test sits in the module of the code it proves: a controller test in
`adapter`, a service test in `application`, a domain test in `domain`. The four sensors sit in `sensors` and are
never edited (the factory regenerates them).

## Test class naming — `UC<NNN><UseCaseName>Test`

A test that verifies a use case is named after the use case: `UC001ViewWelcomePageTest`,
`UC002ViewVeterinariansTest`. The `NNN` matches the `UC-NNN-*.md` file in `docs/use_cases/`. A class that verifies
no single use case (`ApplicationContextSmokeTest`) keeps its own name.

## `@UseCase` on every test method

Every `@Test` method that verifies use-case behaviour carries `tech.anvilcoder.petclinic.sensors.UseCase`:

```java
@Test
@UseCase(id = "UC-002", scenario = "A1: No Veterinarians Registered", businessRules = {"BR-001"})
void an_empty_clinic_answers_an_empty_page() { … }
```

- `id`: required, a `docs/use_cases/UC-NNN-*.md` file.
- `scenario`: defaults to `"Main Success Scenario"`; for an alternative flow the heading text after `### `, such
  as `"A1: No Veterinarians Registered"`.
- `businessRules`: the `BR-NNN` headings of that use case, as an array (`{"BR-001", "BR-002"}`), never one
  comma-separated string.

`@TestCase(id = "TC-NNN")` marks an end-to-end test that automates a `docs/test_cases/TC-NNN-*.md`.

## What the sensors demand (`gradle :sensors:test`)

| Sensor                        | Red when                                                                                                   |
|-------------------------------|------------------------------------------------------------------------------------------------------------|
| `ArchitectureTest`            | a dependency rule of [`development.md`](development.md) is broken                                          |
| `UseCaseTraceabilityTest`     | a `@UseCase` names a use case, flow or rule that does not exist; a use case with `Status: Done` or `Tested` lacks a test for its main scenario, one of its flows or one of its rules; no use case file is found at all |
| `TestCaseTraceabilityTest`    | a `@TestCase` names no test case file; a test case with `Status: Automated` has no test carrying its id    |
| `BusinessRuleTraceabilityTest`| a `Realizes [GR-NNN]` and the rule's `**Realized by:**` line disagree; a shared rule has fewer than two realising use cases |

The sensors read `docs/` relative to the repository root (the parent of the `sensors` module); the system property
`anvil.sensors.root` overrides it.

## The status line

`**Status:**` of a use case moves to `Done` or `Tested` only with the tests that prove it; the sensor turns the
coverage requirement on at exactly that line. `Specified` is the normal state of a use case nobody has built. A test
case moves to `Automated` only with a `@TestCase` test.

## Style

- Spring Boot slice or full-context tests through MockMvc for controllers; plain JUnit for the domain.
- One behaviour per test method, named as a sentence in snake case.
- Test data is created by the test; no shared mutable fixtures.
