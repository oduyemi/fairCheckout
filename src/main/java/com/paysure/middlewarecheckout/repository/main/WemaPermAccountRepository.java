package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.logic.dto.wema.VerifyAccountResponseDto;
import com.paysure.middlewarecheckout.model.main.WemaPemAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WemaPermAccountRepository extends JpaRepository<WemaPemAccount, Long> {
    WemaPemAccount findTopByOrderByIdDesc();

    WemaPemAccount findByAccountNumber(String accountnumber);
}
