package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class TransferRequest {
//    private String merchantCode;
//    private String payableCode;
//    private String currencyCode;
    private BigDecimal amount;
    private String accountName;
    private String requestId;



    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
}

////
//          "merchantCode": "MX6072",
//          "payableCode": "9405967",
//          "currencyCode": "566",
//          "amount": "60000",
//          "accountName": "This transaction",
//          "transactionReference": "123456xxx"