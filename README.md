# Unified Personal Wealth Management Platform

A personal investment platform that consolidates holdings across asset classes into a single view, with an LLM-powered assistant that summarizes the portfolio and answers questions in natural language.

![Java](https://img.shields.io/badge/Java-Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-Frontend-DD0031?logo=angular&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql&logoColor=white)
![LLM](https://img.shields.io/badge/LLM-Assistant-8A2BE2)

## Why this project

Personal investments are usually scattered across brokers, mutual fund apps, and spreadsheets. This project pulls everything into one place so you can see total allocation, returns, and history at a glance, and simply *ask* questions about your portfolio instead of digging through screens.

## Highlights

- **Consolidated holdings**: aggregates positions across asset classes (e.g. stocks, mutual funds, and other assets) into one portfolio view.
- **Multiple data sources**: imports from the Groww portfolio API and supports manual entry for assets that have no API.
- **Portfolio analytics**: transactions, historical valuations, asset allocation, and returns, exposed through REST APIs.
- **LLM-powered assistant**: generates investment summaries and answers natural-language queries over your consolidated portfolio data.

## Architecture

```mermaid
flowchart LR
    UI[Angular UI] --> API[Spring Boot REST API]
    API --> DB[(PostgreSQL)]
    API --> SYNC[Groww Sync Service]
    SYNC --> GROWW[Groww Portfolio API]
    API --> LLM[LLM Assistant Service]
    LLM --> PROV[LLM Provider]
    LLM --> API
```

The assistant is given the consolidated portfolio data as context, so answers are grounded in your actual holdings rather than generic advice. See [docs/architecture.md](docs/architecture.md) for more detail.

## Tech stack

| Layer     | Technology                         |
|-----------|------------------------------------|
| Backend   | Java, Spring Boot, REST            |
| Frontend  | Thymeleaf pages (Angular planned)  |
| Database  | PostgreSQL                         |
| AI        | LLM integration for summaries & Q&A |

## Core data model

| Table              | Purpose                                              |
|--------------------|------------------------------------------------------|
| `assets`           | Each holding (symbol, asset class, source)           |
| `transactions`     | Buys, sells, and other movements per asset           |
| `valuations`       | Historical value snapshots for trend and returns     |

The starter schema lives in [`db/schema.sql`](db/schema.sql).

## API overview

| Method | Endpoint                    | Description                                   |
|--------|-----------------------------|-----------------------------------------------|
| GET    | `/api/portfolio`            | Consolidated holdings                         |
| GET    | `/api/portfolio/allocation` | Asset allocation breakdown                    |
| GET    | `/api/portfolio/summary`    | Totals, invested amount, gain/loss            |
| GET    | `/api/transactions`         | Transaction history                           |
| POST   | `/api/assets`               | Add an asset manually                         |
| POST   | `/api/sync/groww`           | Import holdings from the Groww portfolio API  |
| GET    | `/api/assistant/summary`    | Portfolio summary (rule-based for now)        |
| POST   | `/api/assistant/ask`        | Ask a question about the portfolio            |

## Getting started

```bash
# 1. (Optional) Start PostgreSQL, then add -Dspring-boot.run.profiles=postgres below
docker compose up -d

# 2. Backend
cd backend && mvn spring-boot:run   # H2 + demo data by default; see backend/README.md

```

Configure secrets via environment variables (never commit them):

```bash
export GROWW_API_TOKEN=...
export LLM_API_KEY=...
```

## Roadmap

- [ ] Real Groww sync (currently a stub)
- [ ] LLM-backed assistant (currently rule-based)
- [ ] Angular frontend
- [ ] Benchmark comparison (e.g. against an index)
- [ ] Goal tracking and rebalancing suggestions
- [ ] Export reports (CSV / PDF)

## Disclaimer

This is a personal project for learning and tracking. AI-generated summaries are informational only and are not financial advice.

## Author

**Sneha Maloo**: [LinkedIn](https://linkedin.com/in/sneha-maloo) · maloosneha3@gmail.com

## License

MIT. See [LICENSE](LICENSE).
