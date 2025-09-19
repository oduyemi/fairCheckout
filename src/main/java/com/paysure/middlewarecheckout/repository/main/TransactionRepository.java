package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<TransactionItem, Long> {
    Optional<TransactionItem> findByPaysureRef(String paysureRef);

    Optional<TransactionRequest> findByTransactionRef(String transactionRef);
}
