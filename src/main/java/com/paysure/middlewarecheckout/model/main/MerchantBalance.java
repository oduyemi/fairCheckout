package com.paysure.middlewarecheckout.model.main;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "merchant_balance")
public class MerchantBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="merchant_id", nullable=false)
    private Merchant merchant;
    @Column(name = "balance")
    private BigDecimal balance;
    @Column(name = "merchant_ctrl")
    private String balanceControl;
    @Column(name = "created_date", nullable = false)
    private long createdDate;
    @Column(name = "updated_date")
    private long updatedDate;


    public MerchantBalance() {
    }

    public MerchantBalance(Merchant merchant, BigDecimal balance, String balanceControl, long createdDate) {
        this.merchant = merchant;
        this.balance = balance;
        this.balanceControl = balanceControl;
        this.createdDate = createdDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getBalanceControl() {
        return balanceControl;
    }

    public void setBalanceControl(String balanceControl) {
        this.balanceControl = balanceControl;
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(long createdDate) {
        this.createdDate = createdDate;
    }

    public long getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(long updatedDate) {
        this.updatedDate = updatedDate;
    }
}
