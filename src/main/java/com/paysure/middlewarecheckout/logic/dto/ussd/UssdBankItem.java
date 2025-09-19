package com.paysure.middlewarecheckout.logic.dto.ussd;

import java.io.Serializable;

public class UssdBankItem implements Serializable {
    public String BankName;
    public String BankCode;
    public String UssdString;

    public UssdBankItem() {
    }

    public UssdBankItem(String bankName, String bankCode) {
        BankName = bankName;
        BankCode = bankCode;
    }

    public UssdBankItem(String bankName, String bankCode, String ussdString) {
        BankName = bankName;
        BankCode = bankCode;
        UssdString = ussdString;
    }

    @Override
    public String toString() {
        return "UssdBankItem{" +
                "BankName='" + BankName + '\'' +
                ", BankCode='" + BankCode + '\'' +
                ", UssdString='" + UssdString + '\'' +
                '}';
    }
}