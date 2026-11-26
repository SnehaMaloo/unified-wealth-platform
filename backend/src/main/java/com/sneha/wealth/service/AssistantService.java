package com.sneha.wealth.service;

/**
 * Contract for the portfolio assistant. The default implementation is rule-based so the app
 * runs offline; add an LLM-backed implementation and mark it @Primary to switch.
 */
public interface AssistantService {
    String summary();
    String ask(String question);
}
