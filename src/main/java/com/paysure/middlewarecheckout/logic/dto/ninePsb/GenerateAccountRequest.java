package com.paysure.middlewarecheckout.logic.dto.ninePsb;

import com.paysure.middlewarecheckout.model.main.TransferProvider;

public class GenerateAccountRequest {
//    private TransactionRef transaction;
    private String requestId;
    private String amount;
    private String currency;
    private String description;
    private String country;
    private String name;
    private String accountType;
    private int hours;
    private Customer customer;
    private TransferProvider provider;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public TransferProvider getProvider() {
        return provider;
    }

    public void setProvider(TransferProvider provider) {
        this.provider = provider;
    }
}
