package com.paysure.middlewarecheckout.logic.dto;

import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;


public class AltCardPaymentNotification {
    private String TransactionId;
    private String TransactionRef;
//    private String Status;
    private String merchantName;
    private String CustomerName;
    private String CustomerPhone;
    private String CustomerEmail;
    private String Key;
    private String SubId;
    private BigDecimal AmountPaid;
    private BigDecimal TotalAmount;
    private String ProcessorId;
    private String CustomerIpAddress;
    private String MerchantTransactionRef;
    private JsonNode Meta;
    private String FairsureRef;
//    private boolean IsBill;
    private String Enabler;
    private String Narration;

    private String transactionCategoryId;


    public String getTransactionId() {
        return TransactionId;
    }

    public void setTransactionId(String transactionId) {
        TransactionId = transactionId;
    }

    public String getTransactionRef() {
        return TransactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        TransactionRef = transactionRef;
    }

//    public String getStatus() {
//        return Status;
//    }

//    public void setStatus(String status) {
//        Status = status;
//    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public String getCustomerPhone() {
        return CustomerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        CustomerPhone = customerPhone;
    }

    public String getCustomerEmail() {
        return CustomerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        CustomerEmail = customerEmail;
    }

    public String getKey() {
        return Key;
    }

    public void setKey(String key) {
        Key = key;
    }

    public String getSubId() {
        return SubId;
    }

    public void setSubId(String subId) {
        SubId = subId;
    }

    public BigDecimal getAmountPaid() {
        return AmountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        AmountPaid = amountPaid;
    }

    public BigDecimal getTotalAmount() {
        return TotalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        TotalAmount = totalAmount;
    }

    public String getProcessorId() {
        return ProcessorId;
    }

    public void setProcessorId(String processorId) {
        ProcessorId = processorId;
    }

    public String getCustomerIpAddress() {
        return CustomerIpAddress;
    }

    public void setCustomerIpAddress(String customerIpAddress) {
        CustomerIpAddress = customerIpAddress;
    }

    public String getMerchantTransactionRef() {
        return MerchantTransactionRef;
    }

    public void setMerchantTransactionRef(String merchantTransactionRef) {
        MerchantTransactionRef = merchantTransactionRef;
    }

    public Object getMeta() {
        return Meta;
    }

    public void setMeta(JsonNode meta) {
        Meta = meta;
    }

    public String getFairsureRef() {
        return FairsureRef;
    }

    public void setFairsureRef(String fairsureRef) {
        FairsureRef = fairsureRef;
    }

    public String getEnabler() {
        return Enabler;
    }

    public void setEnabler(String enabler) {
        Enabler = enabler;
    }

    public String getNarration() {
        return Narration;
    }

    public void setNarration(String narration) {
        Narration = narration;
    }

    public String getTransactionCategoryId() {
        return transactionCategoryId;
    }

    public void setTransactionCategoryId(String transactionCategoryId) {
        this.transactionCategoryId = transactionCategoryId;
    }
}
