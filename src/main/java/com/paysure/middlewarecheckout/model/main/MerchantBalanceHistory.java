package com.paysure.middlewarecheckout.model.main;


import jakarta.persistence.*;
import java.math.BigDecimal;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

@Entity
@Table(name = "merchant_balance_log")
public class MerchantBalanceHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="balance_id", nullable=false)
    private MerchantBalance balance;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "cr_dr")
    private String action;
    @Column(name = "balance_before")
    private BigDecimal balanceBefore;
    @Column(name = "balance_after")
    private BigDecimal balance_after;
    @Column(name = "transaction_ref", length = 64)
    private String transactionRef;
    @Column(name = "transaction_desc", length = 64)
    private String transactionDesc;
    @Column(name = "created_date", nullable = false)
    private long createdDate;

    public MerchantBalanceHistory() {
    }

    public MerchantBalanceHistory(MerchantBalance balance, BigDecimal amount, String action, BigDecimal balanceBefore, BigDecimal balance_after, String transactionRef, String transactionDesc) {
        this.balance = balance;
        this.amount = amount;
        this.action = action;
        this.balanceBefore = balanceBefore;
        this.balance_after = balance_after;
        this.transactionRef = transactionRef;
        this.transactionDesc = transactionDesc;
        this.createdDate = DateTime().getTime();
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public MerchantBalance getBalance() {
        return balance;
    }

    public void setBalance(MerchantBalance balance) {
        this.balance = balance;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public BigDecimal getBalanceBefore() {
        return balanceBefore;
    }

    public void setBalanceBefore(BigDecimal balanceBefore) {
        this.balanceBefore = balanceBefore;
    }

    public BigDecimal getBalance_after() {
        return balance_after;
    }

    public void setBalance_after(BigDecimal balance_after) {
        this.balance_after = balance_after;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getTransactionDesc() {
        return transactionDesc;
    }

    public void setTransactionDesc(String transactionDesc) {
        this.transactionDesc = transactionDesc;
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(long createdDate) {
        this.createdDate = createdDate;
    }
}
