package com.paysure.middlewarecheckout.logic.dto.ussd;

import java.math.BigDecimal;

public class VerifyUssdStatusRequest extends BaseRequestDetails {
    public String TransactionId;
    public BigDecimal Amount;

    public VerifyUssdStatusRequest(BigDecimal amount, String transactionId, BaseRequestDetails baseRequestDetails) {
        super(baseRequestDetails.TerminalId, baseRequestDetails.MerchantId, baseRequestDetails.TimeStamp, baseRequestDetails.Signature);
        Amount = amount;
        TransactionId = transactionId;
    }


    @Override
    public String toString() {
        return "VerifyUssdStatusRequest{" +
                "TransactionId='" + TransactionId + '\'' +
                ", Amount=" + Amount +
                ", TerminalId='" + TerminalId + '\'' +
                ", MerchantId='" + MerchantId + '\'' +
                ", TimeStamp=" + TimeStamp +
                ", Signature='" + Signature + '\'' +
                '}';
    }
}
