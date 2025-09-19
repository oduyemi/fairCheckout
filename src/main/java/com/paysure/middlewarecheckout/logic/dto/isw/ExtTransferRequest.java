package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class ExtTransferRequest {
    private String merchantCode;
    private String payableCode;
    private String currencyCode;
    private BigDecimal amount;
    private String accountName;
    private String transactionReference;

    public String getMerchantCode() {
        return merchantCode;
    }

    public void setMerchantCode(String merchantCode) {
        this.merchantCode = merchantCode;
    }

    public String getPayableCode() {
        return payableCode;
    }

    public void setPayableCode(String payableCode) {
        this.payableCode = payableCode;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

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

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }
}
////
//          "merchantCode": "MX6072",
//          "payableCode": "9405967",
//          "currencyCode": "566",
//          "amount": "60000",
//          "accountName": "This transaction",
//          "transactionReference": "123456xxx"