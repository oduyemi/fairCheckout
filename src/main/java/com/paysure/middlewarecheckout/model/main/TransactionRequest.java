package com.paysure.middlewarecheckout.model.main;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

@Entity()
//misspelling of db name
@Table(name="trnasaction_request")
public class TransactionRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "merchant_id")
    private Long merchantId;
    @Column(name = "transaction_ref", length = 64, unique = true)
    private String transactionRef;
    @Column(name = "merchant_transaction_ref", length = 64, unique = true)
    private String merchantTransactionRef;
    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "channel")
    private int channel;

    @Column(name = "is_completed")
    private boolean isCompleted;
    @Column(name = "is_successful")
    private boolean isSuccessful;
    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;
    @Column(name = "updated_date")
    private Timestamp updatedDate;

    public TransactionRequest() {
    }

    public TransactionRequest(String transactionRef, String merchantTransactionRef, BigDecimal amount, long merchantId) {
        this.transactionRef = transactionRef;
        this.merchantTransactionRef = merchantTransactionRef;
        this.amount = amount;
        this.createdDate = DateTime();
        this.channel = 0;
        this.merchantId = merchantId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getMerchantTransactionRef() {
        return merchantTransactionRef;
    }

    public void setMerchantTransactionRef(String merchantTransactionRef) {
        this.merchantTransactionRef = merchantTransactionRef;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public boolean isSuccessful() {
        return isSuccessful;
    }

    public void setSuccessful(boolean successful) {
        isSuccessful = successful;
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

    public int getChannel() {
        return channel;
    }

    public void setChannel(int channel) {
        this.channel = channel;
    }
}
