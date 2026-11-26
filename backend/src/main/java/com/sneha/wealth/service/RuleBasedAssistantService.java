package com.sneha.wealth.service;

import com.sneha.wealth.service.Views.*;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Placeholder assistant. An LLM version would build the same portfolio snapshot,
 * put it in the prompt with the user's question, and return the model's reply.
 */
@Service
public class RuleBasedAssistantService implements AssistantService {
    private final PortfolioService portfolio;

    public RuleBasedAssistantService(PortfolioService portfolio) { this.portfolio = portfolio; }

    @Override
    public String summary() {
        SummaryView s = portfolio.summary();
        List<AllocationSlice> alloc = portfolio.allocation();
        if (alloc.isEmpty()) return "Your portfolio is empty. Add an asset and a transaction to get started.";
        AllocationSlice top = alloc.get(0);
        return String.format("Your portfolio is worth ₹%s against ₹%s invested (%s%s%%). "
                        + "Your largest allocation is %s at %s%%.",
                s.totalValue(), s.totalInvested(), s.gain().signum() >= 0 ? "+" : "", s.gainPct(),
                top.assetClass(), top.pct());
    }

    @Override
    public String ask(String question) {
        String q = question == null ? "" : question.toLowerCase();
        List<HoldingView> holdings = portfolio.holdings();
        if (holdings.isEmpty()) return "I don't see any holdings yet.";

        if (q.contains("best") || q.contains("top") || q.contains("gain")) {
            HoldingView best = holdings.stream().max(Comparator.comparing(HoldingView::gainPct)).get();
            return best.asset().getName() + " is your best performer at " + best.gainPct() + "%.";
        }
        if (q.contains("worst") || q.contains("loss")) {
            HoldingView worst = holdings.stream().min(Comparator.comparing(HoldingView::gainPct)).get();
            return worst.asset().getName() + " is your weakest holding at " + worst.gainPct() + "%.";
        }
        if (q.contains("allocation") || q.contains("split") || q.contains("diversif")) {
            StringBuilder sb = new StringBuilder("Allocation: ");
            portfolio.allocation().forEach(a -> sb.append(a.assetClass()).append(" ").append(a.pct()).append("%; "));
            return sb.toString();
        }
        if (q.contains("total") || q.contains("worth") || q.contains("value") || q.contains("summary")) {
            return summary();
        }
        return "I can answer questions about your best/worst holding, allocation, and total value. "
                + "(An LLM-backed assistant would handle open-ended questions.)";
    }
}
