package com.paysure.middlewarecheckout.repository.main;


import com.paysure.middlewarecheckout.model.main.WemaTempAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WemaTempAccountRepository extends JpaRepository<WemaTempAccount, Long> {
    Optional<WemaTempAccount> findByAccountNumberAndIsPaid(String account, boolean isPaid);

    WemaTempAccount findByAccountNumber(String craccount);
}
