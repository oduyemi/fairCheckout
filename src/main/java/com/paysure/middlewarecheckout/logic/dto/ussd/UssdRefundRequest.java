package com.paysure.middlewarecheckout.logic.dto.ussd;

import java.math.BigDecimal;

public class UssdRefundRequest extends BaseRequestDetails{
//    public String TraceID;
    public String TransactionId;
    public String Reference;
    public BigDecimal Amount;

    public UssdRefundRequest(BigDecimal amount, String transactionId, String reference, BaseRequestDetails baseRequestDetails) {
        super(baseRequestDetails.TerminalId, baseRequestDetails.MerchantId, baseRequestDetails.TimeStamp, baseRequestDetails.Signature);
        this.TransactionId = transactionId;
        this.Reference = reference;
        this.Amount = amount;
    }
}
