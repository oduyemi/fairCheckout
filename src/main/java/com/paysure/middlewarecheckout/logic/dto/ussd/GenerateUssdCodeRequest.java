package com.paysure.middlewarecheckout.logic.dto.ussd;

import java.math.BigDecimal;

public class GenerateUssdCodeRequest extends BaseRequestDetails {
    public String TraceID;
    public String SubMerchantName;
    public String BankCode;
    public BigDecimal Amount;

    public GenerateUssdCodeRequest(BigDecimal amount, String traceID, String bankCode,
                                   String subMerchantName, BaseRequestDetails baseRequestDetails) {
        super(baseRequestDetails.TerminalId,
                baseRequestDetails.MerchantId,
                baseRequestDetails.TimeStamp,
                baseRequestDetails.Signature);
        Amount = amount;
        TraceID = traceID;
        BankCode = bankCode;
        SubMerchantName = subMerchantName;
    }

    @Override
    public String toString() {
        return "GenerateUssdCodeRequest{" +
                "TraceID='" + TraceID + '\'' +
                ", SubMerchantName='" + SubMerchantName + '\'' +
                ", BankCode='" + BankCode + '\'' +
                ", Amount=" + Amount +
                ", TerminalId='" + TerminalId + '\'' +
                ", MerchantId='" + MerchantId + '\'' +
                ", TimeStamp=" + TimeStamp +
                ", Signature='" + Signature + '\'' +
                '}';
    }
}
