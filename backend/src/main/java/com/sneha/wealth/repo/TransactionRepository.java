package com.sneha.wealth.repo;

import com.sneha.wealth.model.Transaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAssetId(Long assetId);
    List<Transaction> findAllByOrderByTradedAtDesc();
}
