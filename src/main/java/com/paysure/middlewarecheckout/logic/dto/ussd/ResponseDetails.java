package com.paysure.middlewarecheckout.logic.dto.ussd;

public class ResponseDetails {
    public String Reference;
    public String UssdString;

    public String Amount;
    public String TransactionId;
    public String TraceId;
    public long TimeStamp;
    public String Signature;

    public ResponseDetails() {
    }

    public ResponseDetails(String reference, String ussdString, String amount, String transactionId, String traceId, long timeStamp, String signature) {
        Reference = reference;
        UssdString = ussdString;
        Amount = amount;
        TransactionId = transactionId;
        TraceId = traceId;
        TimeStamp = timeStamp;
        Signature = signature;
    }
}
