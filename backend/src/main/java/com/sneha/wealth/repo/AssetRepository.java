package com.sneha.wealth.repo;

import com.sneha.wealth.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> { }
