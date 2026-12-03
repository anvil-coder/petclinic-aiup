# Architecture

The architecture of PetClinic in the four views of Kruchten's 4+1 model, with the scenarios first: a use case is the
unit of work, and the other four views describe how a use case turns into code. The documents are context for the
coding agent that builds the use cases, so they are text (Mermaid or PlantUML), live in the repository, and stay short.

| View              | Question it answers                      | Where it lives                                                                      |
|-------------------|------------------------------------------|-------------------------------------------------------------------------------------|
| **Use Case (+1)** | What should the system do, and for whom? | [`../use_cases.puml`](../use_cases.puml), [`../use_cases/`](../use_cases), [`../test_cases/`](../test_cases) |
| **Logical**       | Which business building blocks exist?    | [`logical.md`](logical.md), [`../entity_model.md`](../entity_model.md)             |
| **Process**       | How does the system behave at runtime?   | [`process.md`](process.md)                                                          |
| **Development**   | How is the code organized and kept honest? | [`development.md`](development.md), [`testing.md`](testing.md)                    |
| **Physical**      | Where does the system run?               | [`physical.md`](physical.md)                                                        |

## What to read, and when

| Task                                     | Read first                                                            |
|------------------------------------------|-----------------------------------------------------------------------|
| Implement or change a use case           | its `UC-NNN-*.md`, then [`development.md`](development.md)            |
| Add an entity, attribute or domain rule  | [`logical.md`](logical.md), [`../entity_model.md`](../entity_model.md) |
| Touch a save, a transaction or a lookup  | [`process.md`](process.md)                                            |
| Write or change a test                   | [`testing.md`](testing.md)                                            |
| Make a decision that contradicts a view  | [`adr/`](adr): the question has probably been answered once           |

## One home per fact

Every rule is stated once, in the view it belongs to; a document that would repeat another links to it. A business
rule is not architecture: it lives in the use case that needs it, or in [`../business_rules.md`](../business_rules.md)
when several use cases share it.

## The sensors

Four JUnit tests in the `sensors` module keep this tree and the code linked and run with `gradle test`:
`ArchitectureTest` enforces the development view, `UseCaseTraceabilityTest`, `TestCaseTraceabilityTest` and
`BusinessRuleTraceabilityTest` the use-case view. A red sensor is a red build. [`testing.md`](testing.md) says what
each one demands.
