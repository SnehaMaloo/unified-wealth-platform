package com.sneha.wealth.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "assets", uniqueConstraints = @UniqueConstraint(columnNames = {"symbol", "source"}))
public class Asset {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String symbol;
    private String name;
    @Enumerated(EnumType.STRING)
    private AssetClass assetClass;
    @Enumerated(EnumType.STRING)
    private Source source = Source.MANUAL;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public AssetClass getAssetClass() { return assetClass; }
    public void setAssetClass(AssetClass assetClass) { this.assetClass = assetClass; }
    public Source getSource() { return source; }
    public void setSource(Source source) { this.source = source; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
