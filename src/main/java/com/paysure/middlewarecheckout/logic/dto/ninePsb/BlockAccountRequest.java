package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class BlockAccountRequest {
//    private TransactionRef transaction;
    private String transactionId;
//    private String name;
    private String number;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
