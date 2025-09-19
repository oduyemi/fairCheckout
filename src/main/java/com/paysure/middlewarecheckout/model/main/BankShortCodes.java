package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;


@Entity
@Table(name = "bank_short_codes")
public class BankShortCodes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name="bank", nullable=false)
    private String bank;

    @Column(name="code", nullable=false)
    private String code;

    public BankShortCodes() {
    }

    public BankShortCodes(String bankName, String bankCode) {
        this.bank = bankName;
        this.code = bankCode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "BankShortCodes{" +
                "id=" + id +
                ", bank='" + bank + '\'' +
                ", code='" + code + '\'' +
                '}';
    }
}