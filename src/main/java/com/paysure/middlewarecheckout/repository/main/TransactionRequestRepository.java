package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.Optional;

public interface TransactionRequestRepository extends JpaRepository<TransactionRequest, Long> {
    Optional<TransactionRequest> findByTransactionRef(String transactionRef);

    Page<TransactionRequest> findByIsCompletedAndCreatedDateGreaterThan(boolean b, Date maxDate, Pageable paging);

    Optional<TransactionRequest> findByTransactionRefOrMerchantTransactionRef(String transactionRef, String transactionRef1);

    Optional<TransactionRequest> findByMerchantTransactionRef(String transactionRef);
}
