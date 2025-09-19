package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class TransferResponse {
    private String accountNumber;
    private String bankName;
    private BigDecimal amount;
    private String transactionReference;
    private String responseCode;
    private int validityPeriodMins;
    private String accountName;

//    {
//  "accountNumber": "7610104102",
//  "bankName": "Wema Bank",
//  "amount": 60000,
//  "transactionReference": "123456xxx",
//  "responseCode": "Z0",
//  "validityPeriodMins": 30,
//  "accountName": "QTB Test Account"
//}

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public int getValidityPeriodMins() {
        return validityPeriodMins;
    }

    public void setValidityPeriodMins(int validityPeriodMins) {
        this.validityPeriodMins = validityPeriodMins;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }
}
