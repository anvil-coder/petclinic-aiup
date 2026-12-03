# Physical View

**Question:** Where does the system run?

## Deployment

```mermaid
flowchart LR
    subgraph client["Clinic network"]
        B["Browser<br/>Angular client (later increment)"]
    end
    subgraph host["Application host"]
        APP["petclinic-aiup<br/>Spring Boot · embedded Tomcat :8080<br/>JSON API under /api"]
    end
    DB[("Database<br/>H2 in the build · production decided with the hosting increment")]
    B <-->|HTTP · JSON| APP
    APP -->|JDBC| DB
```

Two nodes, one process each. No reverse proxy, no cache, no message broker.

## Environments

| Environment      | How it starts                                        | Database                      | Notes                                      |
|------------------|------------------------------------------------------|-------------------------------|--------------------------------------------|
| **Build / test** | `gradle test`                                        | H2, embedded, per test context | What the factory's VERIFY gate runs        |
| **Factory run**  | the Anvil Coder sandbox, builder image with Gradle 9 and JDK 25 | H2                 | Sonar measures the run branch where the organisation has it on |
| **Hosted**       | the Anvil Coder hosting increment                    | decided there                 | Not part of the UC-002 ticket              |

## Runtime constraints

- **Stateless server.** No session state; any number of instances could serve the API.
- **One database.** Every query goes to the primary.
- **Port 8080** by default. Nothing but the API is served; Actuator is not on the class path.

## Security and data

- **No authentication, no authorization** (C-010, GR-001). Whoever reaches the application can do everything a
  clinic user can; the application may not be exposed beyond the clinic's own network. Adding authentication is the
  first change a real deployment needs.
- **TLS** is terminated in front of the application, never by it.
- **Owner records are personal data** (name, address, telephone). Retention and hosting location are decided with
  the hosting increment, not here.
