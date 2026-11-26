package com.sneha.wealth.service;

import com.sneha.wealth.model.Asset;
import com.sneha.wealth.model.AssetClass;
import java.math.BigDecimal;

/** Read-only view objects used by pages and the REST API. */
public final class Views {
    private Views() {}

    public record HoldingView(Asset asset, BigDecimal quantity, BigDecimal invested,
                              BigDecimal currentValue, BigDecimal gain, BigDecimal gainPct) {}

    public record SummaryView(BigDecimal totalInvested, BigDecimal totalValue,
                              BigDecimal gain, BigDecimal gainPct) {}

    public record AllocationSlice(AssetClass assetClass, BigDecimal value, BigDecimal pct) {}
}
