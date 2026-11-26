# Architecture

## Components

1. **Angular UI**: dashboard for holdings, allocation, returns, transactions, and a chat panel for the assistant.
2. **Spring Boot API**: REST layer and business logic for aggregation and returns calculation.
3. **Groww Sync Service**: pulls holdings from the Groww portfolio API and normalizes them into the common asset/transaction model.
4. **Manual Entry**: lets you add assets that have no API.
5. **LLM Assistant Service**: builds a compact snapshot of the consolidated portfolio and sends it with the user's question to the LLM, then returns the response.
6. **PostgreSQL**: stores assets, transactions, and historical valuations.

## Assistant flow

1. User asks a question (or requests a summary).
2. API loads the consolidated portfolio (holdings, allocation, returns).
3. A prompt is assembled from that data plus the question.
4. The LLM response is returned to the UI.

Grounding the prompt in the user's own data keeps answers relevant and reduces made-up figures. Numbers shown in the UI always come from the database, not the model.

## Design notes

- A single normalized model means a new data source only needs an adapter.
- Valuation snapshots are stored historically so returns and trends do not depend on re-fetching old prices.
