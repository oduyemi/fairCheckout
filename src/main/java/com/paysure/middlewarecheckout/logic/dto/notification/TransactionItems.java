package com.paysure.middlewarecheckout.logic.dto.notification;

public class TransactionItems {
    private String name;
    private String value;


    public TransactionItems(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
