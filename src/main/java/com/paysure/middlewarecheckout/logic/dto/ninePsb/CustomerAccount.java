package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class CustomerAccount {
    private String name;
    private String bank;
    private String number;
    private String type;
    private ExpiryTime expiry;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ExpiryTime getExpiry() {
        return expiry;
    }

    public void setExpiry(ExpiryTime expiry) {
        this.expiry = expiry;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "CustomerAccount{" +
                "name='" + name + '\'' +
                ", bank='" + bank + '\'' +
                ", number='" + number + '\'' +
                ", type='" + type + '\'' +
                ", expiry=" + expiry +
                '}';
    }
}
