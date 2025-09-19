package com.paysure.middlewarecheckout.logic.dto.ussd;

public class UssdResponse {
    public String reference;
    public String ussdString;
    public String amount;
    public String codeRef;

//    public String transactionId;


    public UssdResponse(String reference, String ussdString, String amount, String transactionRef) {
        this.reference = reference;
        this.ussdString = ussdString;
        this.amount = amount;
        this.codeRef = transactionRef;
    }


}
