package com.sneha.wealth.service;

import com.sneha.wealth.model.*;
import com.sneha.wealth.web.AssetForm;
import com.sneha.wealth.web.TransactionForm;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Loads sample data so the pages are not empty on first run. Disable via wealth.seed-demo-data=false. */
@Component
public class DemoDataSeeder implements CommandLineRunner {
    private final PortfolioService portfolio;
    private final boolean enabled;

    public DemoDataSeeder(PortfolioService portfolio, @Value("${wealth.seed-demo-data:false}") boolean enabled) {
        this.portfolio = portfolio; this.enabled = enabled;
    }

    @Override
    public void run(String... args) {
        if (!enabled || !portfolio.allAssets().isEmpty()) return;
        seed("INFY", "Infosys", AssetClass.EQUITY, "10", "1450", "17500");
        seed("NIFTYBEES", "Nifty 50 ETF", AssetClass.MUTUAL_FUND, "100", "230", "25800");
        seed("SGB", "Sovereign Gold Bond", AssetClass.GOLD, "5", "5800", "34000");
        seed("HDFCFD", "HDFC Fixed Deposit", AssetClass.FIXED_DEPOSIT, "1", "50000", "53500");
    }

    private void seed(String sym, String name, AssetClass cls, String qty, String price, String currentValue) {
        AssetForm af = new AssetForm();
        af.setSymbol(sym); af.setName(name); af.setAssetClass(cls); af.setCurrentValue(new BigDecimal(currentValue));
        Asset a = portfolio.addAsset(af);
        TransactionForm tf = new TransactionForm();
        tf.setAssetId(a.getId()); tf.setType(TxnType.BUY);
        tf.setQuantity(new BigDecimal(qty)); tf.setPrice(new BigDecimal(price));
        tf.setTradedAt(LocalDate.now().minusMonths(6));
        portfolio.addTransaction(tf);
    }
}
