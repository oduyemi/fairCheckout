package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TransactionItemResponseDto {
    private String reference;
    private String linkingreference;
    private String sessionId;
    private String account_number;
    private String bank;
    private String name;
    private String amount;
    private String currency;
    private String description;
    private String amountpaid;
    private String status;
//    private String number;
    private String type;
    private String senderbankcode;
    private String senderbankname;
    private String senderaccountnumber;
    private String sendername;
    private String code;
    private String message;
    private String date;

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLinkingreference() {
        return linkingreference;
    }

    public void setLinkingreference(String linkingreference) {
        this.linkingreference = linkingreference;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAmountpaid() {
        return amountpaid;
    }

    public void setAmountpaid(String amountpaid) {
        this.amountpaid = amountpaid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

//    public String getNumber() {
//        return number;
//    }
//
//    public void setNumber(String number) {
//        this.number = number;
//    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "TransactionItemResponseDto{" +
                "reference='" + reference + '\'' +
                ", linkingreference='" + linkingreference + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", account_number='" + account_number + '\'' +
                ", bank='" + bank + '\'' +
                ", name='" + name + '\'' +
                ", amount='" + amount + '\'' +
                ", currency='" + currency + '\'' +
                ", description='" + description + '\'' +
                ", amountpaid='" + amountpaid + '\'' +
                ", status='" + status + '\'' +
                ", type='" + type + '\'' +
                ", senderbankcode='" + senderbankcode + '\'' +
                ", senderbankname='" + senderbankname + '\'' +
                ", senderaccountnumber='" + senderaccountnumber + '\'' +
                ", sendername='" + sendername + '\'' +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
