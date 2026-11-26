package com.sneha.wealth.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Snapshot of an asset's total current value on a given date. */
@Entity
@Table(name = "valuations", uniqueConstraints = @UniqueConstraint(columnNames = {"asset_id", "as_of_date"}))
public class Valuation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private Asset asset;
    @Column(name = "total_value")
    private BigDecimal value;
    private LocalDate asOfDate;

    public Valuation() {}
    public Valuation(Asset asset, BigDecimal value, LocalDate asOfDate) {
        this.asset = asset; this.value = value; this.asOfDate = asOfDate;
    }
    public Long getId() { return id; }
    public Asset getAsset() { return asset; }
    public BigDecimal getValue() { return value; }
    public void setValue(BigDecimal value) { this.value = value; }
    public LocalDate getAsOfDate() { return asOfDate; }
}
