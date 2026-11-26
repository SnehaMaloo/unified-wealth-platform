package com.sneha.wealth.web;

import com.sneha.wealth.model.*;
import com.sneha.wealth.service.*;
import com.sneha.wealth.service.Views.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final PortfolioService portfolio;
    private final AssistantService assistant;
    private final GrowwSyncService groww;

    public ApiController(PortfolioService portfolio, AssistantService assistant, GrowwSyncService groww) {
        this.portfolio = portfolio; this.assistant = assistant; this.groww = groww;
    }

    @GetMapping("/portfolio") public List<HoldingView> holdings() { return portfolio.holdings(); }
    @GetMapping("/portfolio/summary") public SummaryView summary() { return portfolio.summary(); }
    @GetMapping("/portfolio/allocation") public List<AllocationSlice> allocation() { return portfolio.allocation(); }
    @GetMapping("/transactions") public List<Transaction> transactions() { return portfolio.allTransactions(); }

    @PostMapping("/assets") @ResponseStatus(HttpStatus.CREATED)
    public Asset addAsset(@Valid @RequestBody AssetForm form) { return portfolio.addAsset(form); }

    @PostMapping("/transactions") @ResponseStatus(HttpStatus.CREATED)
    public void addTransaction(@Valid @RequestBody TransactionForm form) { portfolio.addTransaction(form); }

    @PostMapping("/sync/groww") public Map<String, String> sync() { return Map.of("message", groww.sync()); }

    @GetMapping("/assistant/summary") public Map<String, String> aiSummary() { return Map.of("summary", assistant.summary()); }
    @PostMapping("/assistant/ask")
    public Map<String, String> ask(@RequestBody Map<String, String> body) {
        return Map.of("answer", assistant.ask(body.get("question")));
    }
}
