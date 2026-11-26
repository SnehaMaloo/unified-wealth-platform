CREATE TABLE IF NOT EXISTS assets (
    id           BIGSERIAL PRIMARY KEY,
    symbol       VARCHAR(50)  NOT NULL,
    name         VARCHAR(200),
    asset_class  VARCHAR(30)  NOT NULL,          -- e.g. EQUITY, MUTUAL_FUND, OTHER
    source       VARCHAR(20)  NOT NULL,          -- GROWW | MANUAL
    created_at   TIMESTAMP    NOT NULL DEFAULT now(),
    UNIQUE (symbol, source)
);

CREATE TABLE IF NOT EXISTS transactions (
    id          BIGSERIAL PRIMARY KEY,
    asset_id    BIGINT         NOT NULL REFERENCES assets(id) ON DELETE CASCADE,
    type        VARCHAR(10)    NOT NULL,         -- BUY | SELL
    quantity    NUMERIC(18,4)  NOT NULL,
    price       NUMERIC(18,4)  NOT NULL,
    traded_at   TIMESTAMP      NOT NULL
);

CREATE TABLE IF NOT EXISTS valuations (
    id           BIGSERIAL PRIMARY KEY,
    asset_id     BIGINT         NOT NULL REFERENCES assets(id) ON DELETE CASCADE,
    total_value  NUMERIC(18,2)  NOT NULL,
    as_of_date   DATE           NOT NULL,
    UNIQUE (asset_id, as_of_date)
);

CREATE INDEX IF NOT EXISTS idx_txn_asset ON transactions(asset_id);
CREATE INDEX IF NOT EXISTS idx_val_asset_date ON valuations(asset_id, as_of_date);
