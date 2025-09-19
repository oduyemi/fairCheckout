package com.paysure.middlewarecheckout.logic.dto.isw;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

//@JsonFormat()
@JsonIgnoreProperties(ignoreUnknown = true)
public class xTransactionStatusDto {
    public double Amount;
    public String CardNumber;
    public String MerchantReference;
    public String PaymentReference;
    public String RetrievalReferenceNumber;
    public List<String> SplitAccounts;
    public String TransactionDate;
    public String ResponseCode;
    public String ResponseDescription;
    public String BankCode;
    public String RemittanceAmount;
}
