package com.paysure.middlewarecheckout.logic.dto.ussd;

public class RequestDetails {
    public String TerminalId = "";
    public String Channel = "";
    public String Amount;
    public String MerchantId = "";
    public String TransactionType;
    public String SubMerchantName;
    public String TraceID = "";
    public String BankCode;
    public long TimeStamp;
    public String Signature;

    public RequestDetails(String amount, String traceID) {
        Amount = amount;
        TraceID = traceID;
    }
}
