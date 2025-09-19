package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "static_account_nine_psb")
public class StaticAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "account_name", length = 64, nullable = false)
    private String accountName;

    @Column(name = "account_number", length = 16, nullable = false)
    private String accountNumber;

    @Column(name = "bank", length = 32, nullable = false)
    private String bank;


    @Column(name = "request_id", length = 32)
    private String requestId;

    @Column(name = "account_reference", length = 32, nullable = false)
    private String reference;

    @Column(name = "linking_reference", length = 32, nullable = false)
    private String linkingReference;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="merchant_id", nullable=false)
    private Merchant merchant;


    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;

    @Column(name = "updated_date")
    private Timestamp updatedDate;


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

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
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
}
