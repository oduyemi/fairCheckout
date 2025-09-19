package com.paysure.middlewarecheckout.logic.dto.ninePsb;

import java.io.Serializable;

public class AccountResponseDto implements Serializable {
    private String requestId;
    private String linkingreference;
    private String account_number;
    private String bank;
    private String name;
    private String accountType;
    private ExpiryTime expiry;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getLinkingreference() {
        return linkingreference;
    }

    public void setLinkingreference(String linkingreference) {
        this.linkingreference = linkingreference;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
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

    public ExpiryTime getExpiry() {
        return expiry;
    }

    public void setExpiry(ExpiryTime expiry) {
        this.expiry = expiry;
    }
}
