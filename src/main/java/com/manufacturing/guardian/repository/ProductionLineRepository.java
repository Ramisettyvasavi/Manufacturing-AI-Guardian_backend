package com.manufacturing.guardian.repository;

import com.manufacturing.guardian.model.ProductionLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionLineRepository extends JpaRepository<ProductionLine, Long> {
}
