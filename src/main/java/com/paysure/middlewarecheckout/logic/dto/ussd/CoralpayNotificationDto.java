package com.paysure.middlewarecheckout.logic.dto.ussd;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CoralpayNotificationDto {
    // "MerchantId": "2057M6620011300", "TerminalId": "17019513", "SubMerchantName":
    // "Mount Weather", "TransactionId": "20102020029299002999", "TraceId":
    // "100023023023",
    // "CustomerId": "29039290",
    // "Reference": "1234",
    // "Amount": 100.00,
    // "BankCode": "000966",
    // "BankName": "Arkadia Bank",
    // "CustomerMobile": "0703****684", "ResponseCode": "00",
    // "ResponseMessage": "Success",
    // "TimeStamp": 20000393884,
    // "Signature": "9993kwdkklrj5n2neek5k6nnb53mnbhn"
    public String ResponseCode;
    public String ResponseMessage;
    public String Reference;
    public BigDecimal Amount;
    public String TerminalId;
    public String MerchantId;
    public String BankCode;
    public String BankName;
    public String CustomerMobile;
    public String SubMerchantName;
    public String TransactionId;
    public String CustomerId;
    public String TraceId;
    // public String Tnx;
    public long TimeStamp;
    public String Signature;

}
