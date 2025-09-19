package com.paysure.middlewarecheckout.logic.dto.wema;

import java.util.Date;

public class TransQueryItems {
    private String originatoraccountnumber;
    private String amount;
    private String originatorname;
    private String narration;
    private String craccountname;
    private String paymentreference;
    private String bankname;
    private String sessionid;
    private String craccount;
    private String bankcode;
    private Date requestdate;
    private String nibssresponse;
    private String sendstatus;
    private String sendresponse;

    public String getOriginatoraccountnumber() {
        return originatoraccountnumber;
    }

    public void setOriginatoraccountnumber(String originatoraccountnumber) {
        this.originatoraccountnumber = originatoraccountnumber;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getOriginatorname() {
        return originatorname;
    }

    public void setOriginatorname(String originatorname) {
        this.originatorname = originatorname;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getCraccountname() {
        return craccountname;
    }

    public void setCraccountname(String craccountname) {
        this.craccountname = craccountname;
    }

    public String getPaymentreference() {
        return paymentreference;
    }

    public void setPaymentreference(String paymentreference) {
        this.paymentreference = paymentreference;
    }

    public String getBankname() {
        return bankname;
    }

    public void setBankname(String bankname) {
        this.bankname = bankname;
    }

    public String getSessionid() {
        return sessionid;
    }

    public void setSessionid(String sessionid) {
        this.sessionid = sessionid;
    }

    public String getCraccount() {
        return craccount;
    }

    public void setCraccount(String craccount) {
        this.craccount = craccount;
    }

    public String getBankcode() {
        return bankcode;
    }

    public void setBankcode(String bankcode) {
        this.bankcode = bankcode;
    }

    public Date getRequestdate() {
        return requestdate;
    }

    public void setRequestdate(Date requestdate) {
        this.requestdate = requestdate;
    }

    public String getNibssresponse() {
        return nibssresponse;
    }

    public void setNibssresponse(String nibssresponse) {
        this.nibssresponse = nibssresponse;
    }

    public String getSendstatus() {
        return sendstatus;
    }

    public void setSendstatus(String sendstatus) {
        this.sendstatus = sendstatus;
    }

    public String getSendresponse() {
        return sendresponse;
    }

    public void setSendresponse(String sendresponse) {
        this.sendresponse = sendresponse;
    }
}
