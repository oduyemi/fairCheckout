package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.ussd.*;
import com.paysure.middlewarecheckout.repository.main.*;

import java.util.List;

public interface UssdService {

    Object GenerateUssdCode(UssdDto ussd, MerchantVerResponse merchant, String trace, AppLogRepository logRepository)
            throws Exception;

    Object VerifyUssdTransaction(UssdStatusDto transDetails, MerchantBalanceRepository balanceRepository,
                                 BalanceHistoryRepository historyRepository) throws Exception;

    void NewCoralPayPaymentNotification(CoralpayNotificationDto payload, FIRepository fiRepository,
            MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository,
            TransactionRepository transactionRepository) throws Exception;

    void UpdateUssdBanks(UssdFIRepository ussdFiRepository) throws Exception;

    List<UssdBankItem> ListUssdBanks(UssdFIRepository ussdFiRepository);

    Object RequestUssdRefund(UssdReversalDto ussd) throws Exception;
}
