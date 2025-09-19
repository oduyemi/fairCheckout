package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "isw_transfer_account")
public class IswTransferPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @Column(name = "merchant_id")
    private long merchantId;
    @Column(name = "request_id", unique = true)
    private String requestId;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "account_name")
    private String accountName;
    @Column(name = "account_number")
    private String accountNumber;
    @Column(name = "bank_name")
    private String bank;
    @Column(name = "trans_ref", unique = true)
    private String transactionReference;
    @Column(name = "rem_amount")
    private BigDecimal remittanceAmount;
    @Column(name = "customer_name")
    private String customerName;
    @Column(name = "payment_ref")
    private String paymentReference;
    @Column(name = "account_status")
    private String accountStatus;

    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;

    @Column(name = "updated_date")
    private Timestamp updatedDate;

    public IswTransferPayment() {
    }

    public IswTransferPayment(String requestId, BigDecimal amount, String accountName, String transactionReference, Timestamp createdDate, long merchantId) {
        this.requestId = requestId;
        this.amount = amount;
        this.accountName = accountName;
        this.transactionReference = transactionReference;
        this.createdDate = createdDate;
        this.accountStatus = "REQUEST";
        this.merchantId = merchantId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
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

    public BigDecimal getRemittanceAmount() {
        return remittanceAmount;
    }

    public void setRemittanceAmount(BigDecimal remittanceAmount) {
        this.remittanceAmount = remittanceAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(long merchantId) {
        this.merchantId = merchantId;
    }
}
////
//          "merchantCode": "MX6072",
//          "payableCode": "9405967",
//          "currencyCode": "566",
//          "amount": "60000",
//          "accountName": "This transaction",
//          "transactionReference": "123456xxx"