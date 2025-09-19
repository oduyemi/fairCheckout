package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.AltCardPaymentNotification;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.isw.*;
import com.paysure.middlewarecheckout.model.main.TransactionCallback;
import com.paysure.middlewarecheckout.repository.main.*;

import java.math.BigDecimal;

public interface CheckoutService {

    Object NewCardPayment(AltCardPaymentNotification cardPay, MerchantVerResponse mer,FIRepository fiRepository,
                          MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception;

    Object NewCardPaymentReq(NewCardPayBlock cardPayReq, MerchantVerResponse mer, TransactionCallbackRepository callbackRepository) throws Exception;

    Object NewCardPaymentOtp(CompleteTransaction cardPayOtp, MerchantVerResponse merchantVerResponse,
                             FIRepository fiRepository, MerchantBalanceRepository balanceRepository,
                             BalanceHistoryRepository historyRepository, TransactionCallbackRepository callbackRepository) throws Exception;

//    String NewCardPaymentEnc(CardParams cardParams, MerchantVerResponse merchant) throws InvalidAlgorithmParameterException, NoSuchPaddingException, IllegalBlockSizeException, UnsupportedEncodingException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException;

    Object NewCardPaymentResendOtp(IswResendOtp cardPayOtp, MerchantVerResponse merchant);

    Object VerifyTransaction(String transRef, BigDecimal amount) throws Exception;

    void SetTransactionCallBack(TransactionCallbackRepository callbackRepository, Long md, String eciFlag, String callBackUrl, String transactionRef);

    TransactionCallback GetTransactionCallBack(TransactionCallbackRepository callbackRepository, Long md, String transactionId) throws Exception;

    TransferResponse PayWithTransfer(TransferRequest req, IswTransferRepository iswTransferRepository, long merchantId) throws Exception;
    TransferVerResponse VerifyTransfer(String req, IswTransferRepository iswTransferRepository, MerchantVerResponse merchant, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception;
}
