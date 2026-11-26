package com.sneha.wealth.repo;

import com.sneha.wealth.model.Valuation;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValuationRepository extends JpaRepository<Valuation, Long> {
    Optional<Valuation> findTopByAssetIdOrderByAsOfDateDesc(Long assetId);
    Optional<Valuation> findByAssetIdAndAsOfDate(Long assetId, LocalDate date);
}
