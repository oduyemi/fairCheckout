package com.paysure.middlewarecheckout.logic.dto.ussd;

public class BaseRequestDetails {
    public String TerminalId;
    public String MerchantId;
    public long TimeStamp;
    public String Signature;

    public BaseRequestDetails(String terminalId, String merchantId, long timeStamp, String signature) {
        TerminalId = terminalId;
        MerchantId = merchantId;
        TimeStamp = timeStamp;
        Signature = signature;
    }
}
