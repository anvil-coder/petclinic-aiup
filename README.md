# PetClinic (AIUP shape) — the Anvil Coder showcase

A specification-first PetClinic, built by [Anvil Coder](https://anvil-coder.tech) from one ticket. `docs/` is the
source of truth, the code is built from it, and four sensors in the `sensors` module keep the two linked. The
specifications follow Simon Martinelli's [AI Unified Process (AIUP)](https://github.com/AI-Unified-Process).

## What this repository shows

1. **The specification is complete.** Ten use cases, the shared business rules, the entity model, thirteen
   end-to-end test cases and the architecture views live under `docs/`. UC-001 View Welcome Page is `Done` and
   built; UC-003 to UC-010 and every test case are `Specified`.
2. **The specification claims more than the code does.** UC-002 View Veterinarians says `**Status:** Done`, but
   nothing of it is built. The sensor `UseCaseTraceabilityTest` is therefore red: a use case that claims completion
   needs a test behind its main success scenario, its alternative flow and each of its business rules, and UC-002
   has none.
3. **Anvil Coder builds it from one ticket.** The ticket asks for UC-002 as specified, every test carrying
   `@UseCase(id = "UC-002", …)`. Anvil Coder plans the steps, writes the code and the tests, and runs the
   repository's own build: a red sensor is a red build is a red run.
4. **The sensor turns green.** Once the run's pull request is merged, `gradle test` on `main` passes.

The branch `start` is the state before the run and stays frozen; `main` receives the run's pull request.

| Follow the run          |                     |
|-------------------------|---------------------|
| The run in Anvil Coder  | <!-- RUN_URL -->    |
| Its pull request        | <!-- PR_URL -->     |
| The running application | <!-- APP_URL -->    |

## Build it yourself

One command, from a clone:

```
gradle test
```

Gradle 9 and a JDK 25 are needed; there is no wrapper. Without them, in a container:

```
docker run --rm -v "$PWD":/home/gradle/project -w /home/gradle/project gradle:9-jdk25-corretto gradle test --continue
```

`--continue` lets every module report even when one is red. What to expect:

- **On `start`** the build is red, and exactly one test fails: `UseCaseTraceabilityTest` ›
  `a_use_case_that_claims_completion_has_a_test_behind_every_flow_and_rule`. It lists what UC-002 is missing:

  ```
  UC-002 (Done) has no test for its main success scenario
  UC-002 (Done) has no test for flow 'A1: No Veterinarians Registered'
  UC-002 (Done) has no test for rule BR-001
  UC-002 (Done) has no test for rule BR-002
  UC-002 (Done) has no test for rule BR-003
  ```

  Every other test, the other three sensors included, is green.
- **On `main`**, after the run, `gradle test` is green.

`gradle :sensors:test` runs the four sensors alone. How to write a test the sensors accept:
[`docs/architecture/testing.md`](docs/architecture/testing.md).

## What is in the tree

| Path | What |
|---|---|
| `docs/vision.md`, `docs/requirements.md`, `docs/entity_model.md` | the product, the `FR`/`NFR`/`C` catalogue, the data |
| `docs/use_cases.puml`, `docs/use_cases/UC-NNN-*.md` | ten use cases; the `**Status:**` line turns the sensors' coverage requirement on |
| `docs/business_rules.md` | the rules several use cases share (`GR-NNN`), referenced from the use cases |
| `docs/test_cases/TC-NNN-*.md` | end-to-end journeys across use cases, `Specified` until the client exists |
| `docs/architecture/` | the 4+1 views and the decision records; `development.md` is what `ArchitectureTest` enforces |
| `domain/`, `application/`, `adapter/` | the hexagonal modules of the generated build, UC-001 built through all three |
| `sensors/` | the four sensors and the `@UseCase` / `@TestCase` annotations (pack `platform/sensors-spring-boot@1.0.0`) |
| `LICENSE`, `NOTICE` | the Apache License 2.0 and where the specifications come from |

## Credits and licence

Built the AIUP way: the process is Simon Martinelli's
[AI Unified Process (AIUP)](https://github.com/AI-Unified-Process), and the specifications are adapted from its
[PetClinic reference](https://github.com/AI-Unified-Process/petclinic) under the Apache License 2.0. The sensors are
Anvil Coder's own, written against the contract of the reference's sensors. This repository is licensed under the
Apache License 2.0 ([`LICENSE`](LICENSE)); the provenance is in [`NOTICE`](NOTICE).
