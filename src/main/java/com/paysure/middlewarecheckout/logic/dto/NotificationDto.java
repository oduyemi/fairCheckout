package com.paysure.middlewarecheckout.logic.dto;

import java.math.BigDecimal;

public class NotificationDto {
    private String accountNumber;
    private BigDecimal amount;
    private String payingBank;
    private String transactionReference;
    private String transactionDate;
    private String narrations;
    private String accountName;
    private String transactionType;
    private String senderName;
    private String recipientName;
    private String channel;
    private String sessionId;

    public NotificationDto(String accountNumber, BigDecimal amount, String payingBank, String transactionReference, String transactionDate, String narrations, String accountName, String transactionType, String senderName, String recipientName, String channel, String sessionId) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.payingBank = payingBank;
        this.transactionReference = transactionReference;
        this.transactionDate = transactionDate;
        this.narrations = narrations;
        this.accountName = accountName;
        this.transactionType = transactionType;
        this.senderName = senderName;
        this.recipientName = recipientName;
        this.channel = channel;
        this.sessionId = sessionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getPayingBank() {
        return payingBank;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public String getNarrations() {
        return narrations;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getChannel() {
        return channel;
    }

    public String getSessionId() {
        return sessionId;
    }
}
