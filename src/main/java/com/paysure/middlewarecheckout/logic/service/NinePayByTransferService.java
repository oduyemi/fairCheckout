package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.ninePsb.*;
import com.paysure.middlewarecheckout.model.main.PayByTransferLog;
import com.paysure.middlewarecheckout.repository.main.*;

import java.sql.Timestamp;
import java.util.List;

public interface NinePayByTransferService {
    Object GenerateDynamic(GenerateAccountRequest dynamicAccount, DynamicAccountRepository dynamicAccountRepository) throws Exception;

    Object GenerateStatic(GenerateAccountRequest payReq, StaticAccountRepository staticAccountRepository) throws Exception;

    Object UpdateAccount(UpdateAccountRequest payReq) throws Exception;

    String BlockAccount(BlockAccountRequest payReq) throws Exception;

    String UnBlockAccount(BlockAccountRequest payReq) throws Exception;

    TransactionItemResponseDto GetStaticTransactionByLinkRef(String linkingreference, DynamicAccountRepository dynamicAccountRepository,
                                                             TransactionRepository transactionRepository, FIRepository fiRepository, QueryType queryType, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception;

    TransactionItemResponseDto GetStaticTransactionBySession(String linkingreference, FIRepository fiRepository) throws Exception;
    TransactionsListResponseDto GetStaticTransactionByAccountNumber(String accountNumber, int pageNumber, int pageSize, FIRepository fiRepository) throws Exception;

    void NewPaymentNotification(NotificationDto notificationDto, TransactionRepository transactionRepository, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception;

    List<PayByTransferLog> GetAllAccountTransations(TransferPaymentRepository transferPaymentRepository, Timestamp startDate, Timestamp endDate, boolean applyStatus, boolean isPaid) throws Exception;
}
