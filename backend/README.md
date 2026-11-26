# Backend (Spring Boot)

Server-rendered Spring Boot app (Thymeleaf pages) plus a small REST API.

## Run

```bash
# Zero setup: in-memory H2 with demo data
mvn spring-boot:run

# Against Postgres (from repo root: docker compose up -d)
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

Open http://localhost:8080. H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:wealth`, user `sa`).

## Pages

| URL             | Page                                         |
|-----------------|----------------------------------------------|
| `/`             | Dashboard: totals, allocation, AI summary    |
| `/holdings`     | Holdings table, update value, Groww sync stub|
| `/assets/new`   | Add an asset manually                        |
| `/transactions` | Record and list transactions                 |
| `/assistant`    | Summary and ask-a-question                   |

## REST API

`GET /api/portfolio`, `GET /api/portfolio/summary`, `GET /api/portfolio/allocation`, `GET /api/transactions`,
`POST /api/assets`, `POST /api/transactions`, `POST /api/sync/groww`,
`GET /api/assistant/summary`, `POST /api/assistant/ask` (`{"question": "..."}`).

## Structure

```
com.sneha.wealth
├── model/    Asset, Transaction, Valuation + enums
├── repo/     Spring Data JPA repositories
├── service/  PortfolioService, AssistantService (rule-based), GrowwSyncService (stub), DemoDataSeeder
└── web/      PageController (Thymeleaf), ApiController (REST), form objects
```

## Next steps

- Implement `GrowwSyncService` against the Groww portfolio API.
- Add an LLM-backed `AssistantService` (build a portfolio snapshot, send it with the question).
- Add returns-over-time using the `valuations` history.
