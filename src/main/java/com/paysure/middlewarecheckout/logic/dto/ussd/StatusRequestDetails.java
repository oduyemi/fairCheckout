package com.paysure.middlewarecheckout.logic.dto.ussd;

public class StatusRequestDetails {
    public String TerminalId = "";
    public String Amount;
    public String MerchantId = "";
    public String TransactionID;
    public String SubMerchantName;

    public StatusRequestDetails(String amount, String traceID) {
        Amount = amount;
        TransactionID = traceID;
    }
}
