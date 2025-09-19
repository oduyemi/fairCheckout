package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class CustomerDetailsAlt {
    private CustomerAccountAlt account;

    public CustomerAccountAlt getAccount() {
        return account;
    }

    public void setAccount(CustomerAccountAlt account) {
        this.account = account;
    }


    @Override
    public String toString() {
        return "CustomerDetailsAlt{" +
                "account=" + account +
                '}';
    }
}
