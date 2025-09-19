package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.TransactionCallback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionCallbackRepository extends JpaRepository<TransactionCallback, Long> {
    Optional<TransactionCallback> findByMd(Long md);
}
