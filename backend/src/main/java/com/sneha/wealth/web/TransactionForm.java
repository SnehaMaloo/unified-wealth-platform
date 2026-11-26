package com.sneha.wealth.web;

import com.sneha.wealth.model.TxnType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public class TransactionForm {
    @NotNull private Long assetId;
    @NotNull private TxnType type = TxnType.BUY;
    @NotNull @Positive private BigDecimal quantity;
    @NotNull @Positive private BigDecimal price;
    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate tradedAt = LocalDate.now();

    public Long getAssetId() { return assetId; }
    public void setAssetId(Long assetId) { this.assetId = assetId; }
    public TxnType getType() { return type; }
    public void setType(TxnType type) { this.type = type; }
    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public LocalDate getTradedAt() { return tradedAt; }
    public void setTradedAt(LocalDate tradedAt) { this.tradedAt = tradedAt; }
}
