package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class CustomerDetails {
    private CustomerAccount account;

    public CustomerAccount getAccount() {
        return account;
    }

    public void setAccount(CustomerAccount account) {
        this.account = account;
    }


    @Override
    public String toString() {
        return "CustomerDetails{" +
                "account=" + account +
                '}';
    }
}
