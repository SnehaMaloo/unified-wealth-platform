package com.sneha.wealth.web;

import com.sneha.wealth.model.AssetClass;
import com.sneha.wealth.model.TxnType;
import com.sneha.wealth.service.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {
    private final PortfolioService portfolio;
    private final AssistantService assistant;
    private final GrowwSyncService groww;

    public PageController(PortfolioService portfolio, AssistantService assistant, GrowwSyncService groww) {
        this.portfolio = portfolio; this.assistant = assistant; this.groww = groww;
    }

    @GetMapping("/")
    public String dashboard(Model m) {
        m.addAttribute("summary", portfolio.summary());
        m.addAttribute("allocation", portfolio.allocation());
        m.addAttribute("aiSummary", assistant.summary());
        return "dashboard";
    }

    @GetMapping("/holdings")
    public String holdings(Model m) {
        m.addAttribute("holdings", portfolio.holdings());
        return "holdings";
    }

    @GetMapping("/assets/new")
    public String newAsset(Model m) {
        m.addAttribute("form", new AssetForm());
        m.addAttribute("classes", AssetClass.values());
        return "asset-form";
    }

    @PostMapping("/assets")
    public String createAsset(@Valid @ModelAttribute("form") AssetForm form, BindingResult br,
                              Model m, RedirectAttributes ra) {
        if (br.hasErrors()) { m.addAttribute("classes", AssetClass.values()); return "asset-form"; }
        try {
            portfolio.addAsset(form);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            br.rejectValue("symbol", "duplicate", "This symbol already exists");
            m.addAttribute("classes", AssetClass.values());
            return "asset-form";
        }
        ra.addFlashAttribute("msg", "Asset added.");
        return "redirect:/holdings";
    }

    @PostMapping("/assets/{id}/value")
    public String updateValue(@PathVariable Long id, @RequestParam BigDecimal value, RedirectAttributes ra) {
        portfolio.updateValue(id, value);
        ra.addFlashAttribute("msg", "Value updated.");
        return "redirect:/holdings";
    }

    @GetMapping("/transactions")
    public String transactions(Model m) {
        m.addAttribute("transactions", portfolio.allTransactions());
        m.addAttribute("assets", portfolio.allAssets());
        m.addAttribute("types", TxnType.values());
        if (!m.containsAttribute("form")) m.addAttribute("form", new TransactionForm());
        return "transactions";
    }

    @PostMapping("/transactions")
    public String createTransaction(@Valid @ModelAttribute("form") TransactionForm form, BindingResult br,
                                    Model m, RedirectAttributes ra) {
        if (br.hasErrors()) {
            m.addAttribute("transactions", portfolio.allTransactions());
            m.addAttribute("assets", portfolio.allAssets());
            m.addAttribute("types", TxnType.values());
            return "transactions";
        }
        portfolio.addTransaction(form);
        ra.addFlashAttribute("msg", "Transaction recorded.");
        return "redirect:/transactions";
    }

    @GetMapping("/assistant")
    public String assistantPage(Model m) {
        m.addAttribute("summary", assistant.summary());
        return "assistant";
    }

    @PostMapping("/assistant")
    public String ask(@RequestParam String question, Model m) {
        m.addAttribute("summary", assistant.summary());
        m.addAttribute("question", question);
        m.addAttribute("answer", assistant.ask(question));
        return "assistant";
    }

    @PostMapping("/sync/groww")
    public String sync(RedirectAttributes ra) {
        ra.addFlashAttribute("msg", groww.sync());
        return "redirect:/holdings";
    }
}
