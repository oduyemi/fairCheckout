package com.paysure.middlewarecheckout.logic.dto;


import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class AccountPaymentDto implements Serializable {

    private String accountName; //java.lang.String,

    private String accountNumber; //java.lang.String,

    private String bank; //java.lang.String,

    private BigDecimal amountRaised; //double,

    private String requestId; //java.lang.String,

    private String reference; //java.lang.String,

    private String linkingReference; //java.lang.String,

//    private Merchant merchant;


    private String customerName; //java.lang.String,


    private String customerEmail; //java.lang.String,


    private String customerPhone; //java.lang.String,


    private boolean isPaid; //boolean,


    private boolean isExpired; //boolean,

    private Date transactionDate; //java.util.Date,

    private BigDecimal amountPaid; //double,

    private Date createdDate; //java.util.Date,

    private Date updatedDate; //java.util.Date

//    private String merchantName;


    public AccountPaymentDto(String accountName, String accountNumber, String bank, BigDecimal amountRaised, String requestId, String reference, String linkingReference, String customerName, String customerEmail, String customerPhone, boolean isPaid, boolean isExpired, Date transactionDate, BigDecimal amountPaid, Date createdDate, Date updatedDate) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.bank = bank;
        this.amountRaised = amountRaised;
        this.requestId = requestId;
        this.reference = reference;
        this.linkingReference = linkingReference;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.isPaid = isPaid;
        this.isExpired = isExpired;
        this.transactionDate = transactionDate;
        this.amountPaid = amountPaid;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }



    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public BigDecimal getAmountRaised() {
        return amountRaised;
    }

    public void setAmountRaised(BigDecimal amountRaised) {
        this.amountRaised = amountRaised;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLinkingReference() {
        return linkingReference;
    }

    public void setLinkingReference(String linkingReference) {
        this.linkingReference = linkingReference;
    }

//    public Merchant getMerchant() {
//        return merchant;
//    }
//
//    public void setMerchant(Merchant merchant) {
//        this.merchant = merchant;
//    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public boolean isExpired() {
        return isExpired;
    }

    public void setExpired(boolean expired) {
        isExpired = expired;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }
}
