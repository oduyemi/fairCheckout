package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

@Entity
@Table(name = "wema_temporary_account")
public class WemaTempAccount implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "account_name", length = 64, nullable = false)
    private String accountName;

    @Column(name = "account_number", length = 16, nullable = false, unique = true)
    private String accountNumber;

    @Column(name = "bank", length = 32, nullable = false)
    private String bank;

    @Column(name = "amount_raised")
    private BigDecimal amountRaised;

    @Column(name = "request_id", length = 32)
    private String requestId;

    @Column(name = "account_reference", length = 32, nullable = false, unique = true)
    private String reference;

    @OneToOne(fetch = FetchType.LAZY)
//    @OneToOne
    @JoinColumn(name="merchant_id", nullable=false)
    private Merchant merchant;


    @Column(name = "customer_name", length = 64)
    private String customerName;


    @Column(name = "customer_email", length = 64)
    private String customerEmail;


    @Column(name = "customer_phone", length = 16)
    private String customerPhone;


    @Column(name = "is_paid")
    private boolean isPaid;


//    @Column(name = "is_expired")
//    private boolean isExpired;

    @Column(name = "transaction_date", length = 32)
    private Timestamp transactionDate;

    @Column(name = "amountPaid")
    private BigDecimal amountPaid;

    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;

    @Column(name = "updated_date")
    private Timestamp updatedDate;

    @Column(name = "expire_date")
    private Timestamp expireDate;

    public WemaTempAccount() {
    }

    public WemaTempAccount(String accountName, String accountNumber, String bank, BigDecimal amountRaised, String requestId, String reference, Merchant merchant, String customerName, String customerEmail, String customerPhone) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.bank = bank;
        this.amountRaised = amountRaised;
        this.requestId = requestId;
        this.reference = reference;
        this.merchant = merchant;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.isPaid = false;
//        this.transactionDate = transactionDate;
//        this.amountPaid = amountPaid;
        this.createdDate = DateTime();
//        this.updatedDate = updatedDate;
//        this.expireDate = expireDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }


    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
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

//    public boolean isExpired() {
//        return isExpired;
//    }
//
//    public void setExpired(boolean expired) {
//        isExpired = expired;
//    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }
}
