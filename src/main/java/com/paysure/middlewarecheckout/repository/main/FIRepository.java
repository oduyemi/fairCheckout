package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.FinancialInstitution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FIRepository extends JpaRepository<FinancialInstitution, Integer> {

    Optional<FinancialInstitution> findByCode(String code);
}
