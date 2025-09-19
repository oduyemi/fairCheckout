package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class TransferVerResponse {
    private String responseCode;
    private String responseDescription;
    private String transactionReference;
    private String channelTransactionReference;
    private BigDecimal amount;
    private BigDecimal remittanceAmount;
    private String customerName;
    private String bank;

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDescription() {
        return responseDescription;
    }

    public void setResponseDescription(String responseDescription) {
        this.responseDescription = responseDescription;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getChannelTransactionReference() {
        return channelTransactionReference;
    }

    public void setChannelTransactionReference(String channelTransactionReference) {
        this.channelTransactionReference = channelTransactionReference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getRemittanceAmount() {
        return remittanceAmount;
    }

    public void setRemittanceAmount(BigDecimal remittanceAmount) {
        this.remittanceAmount = remittanceAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }
}
