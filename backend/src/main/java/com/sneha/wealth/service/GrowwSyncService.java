package com.sneha.wealth.service;

import org.springframework.stereotype.Service;

/**
 * Stub for importing holdings from the Groww portfolio API.
 * TODO: call the API with GROWW_API_TOKEN, map the response to Asset/Transaction
 * (source = GROWW), and upsert by (symbol, source).
 */
@Service
public class GrowwSyncService {
    public String sync() {
        return "Groww sync is not implemented yet. See GrowwSyncService for the TODO.";
    }
}
