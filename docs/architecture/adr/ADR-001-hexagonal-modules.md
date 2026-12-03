# ADR-001: Three hexagonal modules plus the sensors

**Status:** Accepted

## Context

The repository is built by Anvil Coder, whose scaffold writes a Gradle project with the modules `domain`,
`application` and `adapter` and, with the sensor pack switched on, a fourth module `sensors`. The reference the
specifications come from is a single Maven module organised by feature.

## Decision

Keep the scaffold's four modules and the layer rules of [`../development.md`](../development.md); organise by area
inside each layer.

## Consequences

The factory's VERIFY gate and `ArchitectureTest` judge the same shape the factory produces; a resync of the build
files by the factory finds its own layout. The cost is more files per use case than the reference needs.
