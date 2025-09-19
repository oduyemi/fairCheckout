package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class CustomerAccountAlt {
    private String name;
    private String bank;
    private String number;
    private String type;
    private String senderbankcode;
    private String senderbankname;
    private String senderaccountnumber;
    private String sendername;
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

    public String getSenderbankcode() {
        return senderbankcode;
    }

    public void setSenderbankcode(String senderbankcode) {
        this.senderbankcode = senderbankcode;
    }

    public String getSenderbankname() {
        return senderbankname;
    }

    public void setSenderbankname(String senderbankname) {
        this.senderbankname = senderbankname;
    }

    public String getSenderaccountnumber() {
        return senderaccountnumber;
    }

    public void setSenderaccountnumber(String senderaccountnumber) {
        this.senderaccountnumber = senderaccountnumber;
    }

    public String getSendername() {
        return sendername;
    }

    public void setSendername(String sendername) {
        this.sendername = sendername;
    }


    @Override
    public String toString() {
        return "CustomerAccountAlt{" +
                "name='" + name + '\'' +
                ", bank='" + bank + '\'' +
                ", number='" + number + '\'' +
                ", type='" + type + '\'' +
                ", senderbankcode='" + senderbankcode + '\'' +
                ", senderbankname='" + senderbankname + '\'' +
                ", senderaccountnumber='" + senderaccountnumber + '\'' +
                ", sendername='" + sendername + '\'' +
                ", expiry=" + expiry +
                '}';
    }
}
