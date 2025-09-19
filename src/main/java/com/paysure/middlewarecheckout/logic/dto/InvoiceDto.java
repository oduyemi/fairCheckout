package com.paysure.middlewarecheckout.logic.dto;

import com.paysure.middlewarecheckout.model.main.InvoiceStatus;
import com.paysure.middlewarecheckout.model.main.InvoiceType;

import java.math.BigDecimal;
import java.util.Date;

public class InvoiceDto {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private BigDecimal amount;
    private String description;
    private String uniqueRef;
    private String paymentRef;
    private String requestLink;
    private Date modifiedDate;
    private Date initiatedDate;
    private String transactionRef;
    private InvoiceType invoiceType;
    private InvoiceStatus invoiceStatus;
    private long merchantId;
    private Date paymentDate;
    private Date dateExpired;
    private Date dateClosed;

//    public InvoiceDto() {
//    }
//    (id, firstName, lastName, email, phoneNumber, amount, description, invoiceStatus, uniqueRef, modifiedDate, initiatedDate, transactionRef, invoiceType, merchantId, paymentDate, dateExpired, dateClosed)
    public InvoiceDto(long id, String firstName, String lastName, String email, String phoneNumber, BigDecimal amount, String description, InvoiceStatus invoiceStatus, String uniqueRef, Date modifiedDate, Date initiatedDate, String transactionRef, InvoiceType invoiceType, long merchantId, Date paymentDate, Date dateExpired, Date dateClosed) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.amount = amount;
        this.description = description;
//        this.status = status;
        this.uniqueRef = uniqueRef;
//        this.requestLink = "https://bills.fairsurepayment.com.ng/invoice-payment/"+ uniqueRef;
        this.modifiedDate = modifiedDate;
        this.initiatedDate = initiatedDate;
        this.transactionRef = transactionRef;
        this.invoiceType = invoiceType;
        this.invoiceStatus = invoiceStatus;
        this.merchantId = merchantId;
        this.paymentDate = paymentDate;
        this.dateExpired = dateExpired;
        this.dateClosed = dateClosed;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUniqueRef() {
        return uniqueRef;
    }

    public void setUniqueRef(String uniqueRef) {
        this.uniqueRef = uniqueRef;
    }

    public String getRequestLink() {
        return requestLink;
    }

    public void setRequestLink(String requestLink) {
        this.requestLink = requestLink;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Date getInitiatedDate() {
        return initiatedDate;
    }

    public void setInitiatedDate(Date initiatedDate) {
        this.initiatedDate = initiatedDate;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public InvoiceType getInvoiceType() {
        return invoiceType;
    }

    public void setInvoiceType(InvoiceType invoiceType) {
        this.invoiceType = invoiceType;
    }

    public InvoiceStatus getInvoiceStatus() {
        return invoiceStatus;
    }

    public void setInvoiceStatus(InvoiceStatus invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }

    public long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(long merchantId) {
        this.merchantId = merchantId;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Date getDateExpired() {
        return dateExpired;
    }

    public void setDateExpired(Date dateExpired) {
        this.dateExpired = dateExpired;
    }

    public Date getDateClosed() {
        return dateClosed;
    }

    public void setDateClosed(Date dateClosed) {
        this.dateClosed = dateClosed;
    }

    public String getPaymentRef() {
        return paymentRef;
    }

    public void setPaymentRef(String paymentRef) {
        this.paymentRef = paymentRef;
    }
}

//firstName, lastName, email, phoneNumber, amount, description, invoiceStatus, uniqueRef, modifiedDate, initiatedDate, transactionRef, invoiceType, merchantId, paymentDate, dateExpired, dateClosed
