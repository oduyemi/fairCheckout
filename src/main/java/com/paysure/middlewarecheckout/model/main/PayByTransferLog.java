package com.paysure.middlewarecheckout.model.main;


import org.hibernate.annotations.Immutable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;

@Entity
@Immutable
//@Subselect("SELECT account_name AS accountName, account_number AS accountNumber, bank, amount_raised AS amountRaised, request_id AS requestId, account_reference AS reference, linking_reference AS linkingReference,\n" +
//        " dynamic_account_nine_psb.customer_name AS customerName, dynamic_account_nine_psb.customer_email AS customerEmail, dynamic_account_nine_psb.customer_phone AS customerPhone, is_paid AS isPaid, is_expired AS isExpired, transaction_item.transaction_date AS transactionDate,\n" +
//        " amount_paid AS amountPaid, dynamic_account_nine_psb.created_date AS createdDate, dynamic_account_nine_psb.updated_date AS updatedDate, transaction_id AS session_id, transaction_item.customer_name AS payerName, merchant_id AS merchantId\n" +
//        " FROM dynamic_account_nine_psb LEFT JOIN transaction_item ON linking_reference = transaction_ref;")
//@Subselect("SELECT account_name, account_number, bank, amount_raised, request_id, account_reference, linking_reference,\n" +
//        " dynamic_account_nine_psb.customer_name, dynamic_account_nine_psb.customer_email, dynamic_account_nine_psb.customer_phone, is_paid, is_expired, transaction_item.transaction_date,\n" +
//        " amount_paid, dynamic_account_nine_psb.created_date, dynamic_account_nine_psb.updated_date, transaction_id AS session_id, transaction_item.customer_name AS payer_name, merchant_id\n" +
//        " FROM dynamic_account_nine_psb LEFT JOIN transaction_item ON linking_reference = transaction_ref;")
@Table(name = "paybytransfer_report_view")
public class PayByTransferLog implements Serializable {
//
//    private long id;

    private String accountName;

    private String accountNumber;

    private String bank;

    private BigDecimal amountRaised;

    private String requestId;

//    @Id
    private String reference;

    @Id
    private String linkingReference;

    private String merchantId;

//    private String merchantName;

    private String merchantTerminalId;

    private String customerName;


    private String customerEmail;


    private String customerPhone;


    private boolean isPaid;


    private boolean isExpired;

    private Date transactionDate;

    private BigDecimal amountPaid;

    private Date createdDate;

    private Date updatedDate;

    private String sourceBank;

//    private String destinationBank;
    private String sessionId;

    private String payerName;


    public PayByTransferLog(String accountName, String accountNumber, String bank, BigDecimal amountRaised, String requestId, String reference, String linkingReference, String merchantId,
                            String merchantTerminalId, String customerName, String customerEmail, String customerPhone, boolean isPaid, boolean isExpired, Date transactionDate, BigDecimal amountPaid,
                            Date createdDate, Date updatedDate, String sourceBank, String sessionId, String payerName) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.bank = bank;
        this.amountRaised = amountRaised;
        this.requestId = requestId;
        this.reference = reference;
        this.linkingReference = linkingReference;
        this.merchantId = merchantId;
        this.merchantTerminalId = merchantTerminalId;//
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.isPaid = isPaid;
        this.isExpired = isExpired;
        this.transactionDate = transactionDate;
        this.amountPaid = amountPaid;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.sourceBank = sourceBank;
        this.sessionId = sessionId;
        this.payerName = payerName;
    }


    //    public long getId() {
//        return id;
//    }
//
//    public void setId(long id) {
//        this.id = id;
//    }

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

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

//    public String getMerchantName() {
//        return merchantName;
//    }
//
//    public void setMerchantName(String merchantName) {
//        this.merchantName = merchantName;
//    }

    public String getMerchantTerminalId() {
        return merchantTerminalId;
    }

    public void setMerchantTerminalId(String merchantTerminalId) {
        this.merchantTerminalId = merchantTerminalId;
    }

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

    public void setTransactionDate(Date transactionDate) throws ParseException {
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

    public String getSourceBank() {
        return sourceBank;
    }

    public void setSourceBank(String sourceBank) {
        this.sourceBank = sourceBank;
    }

//    public String getDestinationBank() {
//        return destinationBank;
//    }
//
//    public void setDestinationBank(String destinationBank) {
//        this.destinationBank = destinationBank;
//    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getPayerName() {
        return payerName;
    }

    public void setPayerName(String payerName) {
        this.payerName = payerName;
    }
}
