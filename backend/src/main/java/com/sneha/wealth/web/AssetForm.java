package com.sneha.wealth.web;

import com.sneha.wealth.model.AssetClass;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class AssetForm {
    @NotBlank private String symbol;
    @NotBlank private String name;
    @NotNull private AssetClass assetClass;
    @PositiveOrZero private BigDecimal currentValue;

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public AssetClass getAssetClass() { return assetClass; }
    public void setAssetClass(AssetClass assetClass) { this.assetClass = assetClass; }
    public BigDecimal getCurrentValue() { return currentValue; }
    public void setCurrentValue(BigDecimal currentValue) { this.currentValue = currentValue; }
}
