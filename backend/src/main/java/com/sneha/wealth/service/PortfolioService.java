package com.sneha.wealth.service;

import com.sneha.wealth.model.*;
import com.sneha.wealth.repo.*;
import com.sneha.wealth.service.Views.*;
import com.sneha.wealth.web.AssetForm;
import com.sneha.wealth.web.TransactionForm;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PortfolioService {
    private final AssetRepository assets;
    private final TransactionRepository txns;
    private final ValuationRepository valuations;

    public PortfolioService(AssetRepository assets, TransactionRepository txns, ValuationRepository valuations) {
        this.assets = assets; this.txns = txns; this.valuations = valuations;
    }

    /**
     * Holdings are derived from transactions.
     * Simplification: "invested" = total bought cost minus total sold proceeds.
     * Current value = latest valuation snapshot, falling back to invested if none exists.
     */
    @Transactional(readOnly = true)
    public List<HoldingView> holdings() {
        List<HoldingView> out = new ArrayList<>();
        for (Asset a : assets.findAll()) {
            BigDecimal qty = BigDecimal.ZERO, invested = BigDecimal.ZERO;
            for (Transaction t : txns.findByAssetId(a.getId())) {
                BigDecimal amount = t.getQuantity().multiply(t.getPrice());
                if (t.getType() == TxnType.BUY) { qty = qty.add(t.getQuantity()); invested = invested.add(amount); }
                else { qty = qty.subtract(t.getQuantity()); invested = invested.subtract(amount); }
            }
            BigDecimal current = valuations.findTopByAssetIdOrderByAsOfDateDesc(a.getId())
                    .map(Valuation::getValue).orElse(invested);
            BigDecimal gain = current.subtract(invested);
            out.add(new HoldingView(a, qty, invested, current, gain, pct(gain, invested)));
        }
        out.sort(Comparator.comparing(HoldingView::currentValue).reversed());
        return out;
    }

    public SummaryView summary() {
        BigDecimal invested = BigDecimal.ZERO, value = BigDecimal.ZERO;
        for (HoldingView h : holdings()) { invested = invested.add(h.invested()); value = value.add(h.currentValue()); }
        BigDecimal gain = value.subtract(invested);
        return new SummaryView(invested, value, gain, pct(gain, invested));
    }

    public List<AllocationSlice> allocation() {
        Map<AssetClass, BigDecimal> byClass = new EnumMap<>(AssetClass.class);
        BigDecimal total = BigDecimal.ZERO;
        for (HoldingView h : holdings()) {
            byClass.merge(h.asset().getAssetClass(), h.currentValue(), BigDecimal::add);
            total = total.add(h.currentValue());
        }
        List<AllocationSlice> out = new ArrayList<>();
        for (var e : byClass.entrySet()) out.add(new AllocationSlice(e.getKey(), e.getValue(), pct(e.getValue(), total)));
        out.sort(Comparator.comparing(AllocationSlice::value).reversed());
        return out;
    }

    public List<Asset> allAssets() { return assets.findAll(); }

    public List<Transaction> allTransactions() { return txns.findAllByOrderByTradedAtDesc(); }

    @Transactional
    public Asset addAsset(AssetForm f) {
        Asset a = new Asset();
        a.setSymbol(f.getSymbol().trim().toUpperCase());
        a.setName(f.getName().trim());
        a.setAssetClass(f.getAssetClass());
        a.setSource(Source.MANUAL);
        a = assets.save(a);
        if (f.getCurrentValue() != null) updateValue(a.getId(), f.getCurrentValue());
        return a;
    }

    @Transactional
    public void addTransaction(TransactionForm f) {
        Asset a = assets.findById(f.getAssetId()).orElseThrow(() -> new NoSuchElementException("Asset not found"));
        Transaction t = new Transaction();
        t.setAsset(a);
        t.setType(f.getType());
        t.setQuantity(f.getQuantity());
        t.setPrice(f.getPrice());
        t.setTradedAt(f.getTradedAt().atStartOfDay());
        txns.save(t);
    }

    /** Records (or overwrites) today's value snapshot for an asset. */
    @Transactional
    public void updateValue(Long assetId, BigDecimal value) {
        Asset a = assets.findById(assetId).orElseThrow(() -> new NoSuchElementException("Asset not found"));
        LocalDate today = LocalDate.now();
        Valuation v = valuations.findByAssetIdAndAsOfDate(assetId, today).orElse(null);
        if (v == null) valuations.save(new Valuation(a, value, today));
        else v.setValue(value);
    }

    private static BigDecimal pct(BigDecimal part, BigDecimal whole) {
        if (whole.signum() <= 0) return BigDecimal.ZERO;
        return part.multiply(BigDecimal.valueOf(100)).divide(whole, 2, RoundingMode.HALF_UP);
    }
}
