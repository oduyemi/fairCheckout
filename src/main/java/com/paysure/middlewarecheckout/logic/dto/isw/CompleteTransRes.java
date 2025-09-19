package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class CompleteTransRes {
    private String paymentReference;
    private String transactionRef;
    private String message;
    private BigDecimal amount;

    private String callBackUrl;

    public CompleteTransRes(String paymentReference, String transactionRef, String message, BigDecimal amount, String callBackUrl) {
        this.paymentReference = paymentReference;
        this.transactionRef = transactionRef;
        this.message = message;
        this.amount = amount;
        this.callBackUrl = callBackUrl;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCallBackUrl() {
        return callBackUrl;
    }

    public void setCallBackUrl(String callBackUrl) {
        this.callBackUrl = callBackUrl;
    }
}
