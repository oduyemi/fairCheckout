package com.paysure.middlewarecheckout.logic.dto.coralTransfer;

public class GenerateAccountByBank extends GenerateAccount{
    private String bankCode;

    public GenerateAccountByBank(TransRequestHeader requestHeader, String customerName, String referenceNumber, String transactionAmount, String bankCode) {
        super(requestHeader, customerName, referenceNumber, transactionAmount);
        this.bankCode = bankCode;
    }

    public String getBankCode() {
        return bankCode;
    }

}


//{
//    "requestHeader": {
//        "clientId": "b@b.com",
//        "requestType": "Bank Transfer"
//    },
//    "customerName": "James AY",
//    "referenceNumber": "49122280223047",
//    "transactionAmount": "7000",
//    "bankCode": "058"
//}
