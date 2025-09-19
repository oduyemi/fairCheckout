package com.paysure.middlewarecheckout.logic.dto.coralTransfer;

public class GenerateAccount {
    private TransRequestHeader requestHeader;
    private String customerName;
    private String referenceNumber;
    private String transactionAmount;

    public GenerateAccount(TransRequestHeader requestHeader, String customerName, String referenceNumber, String transactionAmount) {
        this.requestHeader = requestHeader;
        this.customerName = customerName;
        this.referenceNumber = referenceNumber;
        this.transactionAmount = transactionAmount;
    }

    public TransRequestHeader getRequestHeader() {
        return requestHeader;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getTransactionAmount() {
        return transactionAmount;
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
