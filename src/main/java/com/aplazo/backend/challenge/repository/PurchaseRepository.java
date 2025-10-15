package com.aplazo.backend.challenge.repository;

import com.aplazo.backend.challenge.Model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {}