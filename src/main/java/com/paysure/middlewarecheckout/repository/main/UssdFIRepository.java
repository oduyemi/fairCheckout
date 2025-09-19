package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.logic.dto.ussd.UssdBankItem;
import com.paysure.middlewarecheckout.model.main.BankShortCodes;
import com.paysure.middlewarecheckout.model.main.FinancialInstitution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UssdFIRepository extends JpaRepository<BankShortCodes, Integer> {

    Optional<BankShortCodes> findByCode(String code);


    @Query("SELECT new com.paysure.middlewarecheckout.logic.dto.ussd.UssdBankItem(bank, code) FROM BankShortCodes")
    List<UssdBankItem> findShortCodes();
}
