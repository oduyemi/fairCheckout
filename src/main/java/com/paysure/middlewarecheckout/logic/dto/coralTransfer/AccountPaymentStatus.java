package com.paysure.middlewarecheckout.logic.dto.coralTransfer;

public class AccountPaymentStatus {
    private TransRequestHeader requestHeader;
    private String referenceNumber;

    public AccountPaymentStatus(TransRequestHeader requestHeader, String referenceNumber) {
        this.requestHeader = requestHeader;
        this.referenceNumber = referenceNumber;
    }

    public TransRequestHeader getRequestHeader() {
        return requestHeader;
    }

    public String getReferenceNumber() {
        return referenceNumber;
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
