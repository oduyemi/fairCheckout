package com.paysure.middlewarecheckout.logic.dto.isw;

import java.math.BigDecimal;

public class IswAuthTransResponse {
    private String transactionRef;
    private String message;
    private String token;
    private String tokenExpiryDate;
    private String panLast4Digits;
    private String transactionIdentifier;
    private BigDecimal amount;
    private String responseCode;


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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenExpiryDate() {
        return tokenExpiryDate;
    }

    public void setTokenExpiryDate(String tokenExpiryDate) {
        this.tokenExpiryDate = tokenExpiryDate;
    }

    public String getPanLast4Digits() {
        return panLast4Digits;
    }

    public void setPanLast4Digits(String panLast4Digits) {
        this.panLast4Digits = panLast4Digits;
    }

    public String getTransactionIdentifier() {
        return transactionIdentifier;
    }

    public void setTransactionIdentifier(String transactionIdentifier) {
        this.transactionIdentifier = transactionIdentifier;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }
}
