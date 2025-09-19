package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.MerchantAccountsDto;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.GenerateAccountRequest;
import com.paysure.middlewarecheckout.logic.dto.wema.GenerateWemaAccountRequest;
import com.paysure.middlewarecheckout.logic.dto.wema.TransactionQueryRequest;
import com.paysure.middlewarecheckout.logic.dto.wema.VerifyAccountDto;
import com.paysure.middlewarecheckout.logic.dto.wema.WemaNotification;
import com.paysure.middlewarecheckout.model.main.IdWemaPermGen;
import com.paysure.middlewarecheckout.repository.main.*;

import java.util.List;

public interface WemaTransferService {
    Object GenerateNewAccount(GenerateAccountRequest generateAccountRequest);

    Object AccountEnquiry(VerifyAccountDto verifyAccountDto, WemaPermAccountRepository permAccountRepository, WemaTempAccountRepository wemaTempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository);

    Object NewTransactionNotification(WemaNotification notification, TransactionRepository transactionRepository,
                                      WemaPermAccountRepository wemaPermAccountRepository, MerchantBalanceRepository balanceRepository,
                                      BalanceHistoryRepository historyRepository, WemaTempAccountRepository wemaTempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception;

    Object TransactionQuery(TransactionQueryRequest queryRequest);

    Object GenerateNewTempAccount(GenerateWemaAccountRequest payReq, WemaTempAccountRepository tempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception;

    Object GenerateNewPermAccount(GenerateAccountRequest payReq, WemaPermAccountRepository permAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception;

    Object SetMerchantAccounts(MerchantAccountsDto accountDto, IdWemaPermGenRepository genRepository);

    List<IdWemaPermGen> ListMerchantAccountRange(IdWemaPermGenRepository genRepository);

    Object TempAccountStatus(String account, WemaTempAccountRepository wemaTempAccountRepository) throws Exception;
}
