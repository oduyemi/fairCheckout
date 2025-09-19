package com.paysure.middlewarecheckout.logic.dto.ussd;

public class UssdBanks {
    public UssdBankItem[] bankItems;

    public UssdBanks() {
    }

    public UssdBanks(UssdBankItem[] bankItems) {
        this.bankItems = bankItems;
    }

    @Override
    public String toString() {
        return "UssdBanks{" +
                "bankItems=" + bankItems +
                '}';
    }
}
