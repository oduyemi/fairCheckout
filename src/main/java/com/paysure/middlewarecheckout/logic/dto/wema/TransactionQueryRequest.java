package com.paysure.middlewarecheckout.logic.dto.wema;

public class TransactionQueryRequest {
    private String sessionid;
    private String craccount;
    private double amount;
    private String txndate;
//  "": "2020-01-01"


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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTxndate() {
        return txndate;
    }

    public void setTxndate(String txndate) {
        this.txndate = txndate;
    }
}
