package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.*;
import com.paysure.middlewarecheckout.model.main.Merchant;
import com.paysure.middlewarecheckout.repository.main.TransactionRequestRepository;

import java.math.BigDecimal;

public interface MerchantService {
    Object ListMerchant(String search, String sortBy, int pageNo, int pageSize, boolean applyStatusFilter, boolean status) throws Exception;
    MerchantVerResponse VerifyMerchant(String key) throws Exception;
    Merchant GetMerchantById(long i) throws Exception;
    void UpdateMerchant(Merchant merchant) throws Exception;

    Merchant GetMerchantByKey(String key) throws Exception;

    MerchantVerResponse VerifyMerchantById(long i, boolean isLive) throws Exception;

    Object VerifyMerchantExt(String key, BigDecimal amount, String requestId, TransactionRequestRepository transactionRequestRepository) throws Exception;
}
