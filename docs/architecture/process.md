# Process View

**Question:** How does the system behave at runtime?
**For the agent:** where a transaction begins and ends, what runs in the background (nothing), which races are
accepted.

## Runtime shape

One process, one HTTP API. A request enters a controller in `adapter.web`, the controller calls an application
service, the service talks to the domain and to its ports, a JPA repository in `adapter.persistence` answers the
port, and the controller renders the result as JSON. The Angular client keeps the screen state; the server keeps
none between requests.

- **Controllers are thin.** They translate HTTP to a service call and the result to a response. Validation of a
  request body happens at the controller boundary (bean validation); a domain rule is checked in the service or the
  domain.
- **A service method is the transaction.** `@Transactional` sits on the application service, never on a controller
  or a repository. A read is `readOnly`.
- **Repositories are stateless.** Nothing about a request survives in them.

## Reading a list — UC-002 View Veterinarians

```mermaid
sequenceDiagram
    actor C as Client
    participant W as VetController
    participant S as VetService
    participant P as VetPort (JPA)
    participant DB as Database
    C->>W: GET /api/vets?page=0&size=20
    W->>S: page(0, 20)
    S->>P: find page ordered by last name, first name
    P->>DB: SELECT … LIMIT 20 OFFSET 0
    S-->>W: page of vets, specialties sorted (GR-003)
    W-->>C: 200 { content, page, size, totalElements, hasNext }
```

## Query cost

A list that is not bounded by nature (owners, veterinarians) is served in pages (GR-002): the rows fetched per
request do not grow with the table. A list that is bounded by its parent (the pets of one owner, the visits of one
pet) is read whole with its parent.

## Errors

An unexpected failure becomes a problem document (`application/problem+json`) with a readable message and no stack
trace (NFR-004); the client renders it inside its shell (NFR-005, UC-010). A validation failure answers `400` with
the offending fields (FR-023); a missing owner or pet answers `404`.

## Concurrency

No locking. Two clinic users editing the same owner at once: the last write wins, which the reference accepts for a
front desk of this size. There are no background jobs.
