package com.paysure.middlewarecheckout.logic.dto;

public class MerchantApproval {
    private long id;
    private boolean receivePayment;
    private boolean canPayOut;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isReceivePayment() {
        return receivePayment;
    }

    public void setReceivePayment(boolean receivePayment) {
        this.receivePayment = receivePayment;
    }

    public boolean isCanPayOut() {
        return canPayOut;
    }

    public void setCanPayOut(boolean canPayOut) {
        this.canPayOut = canPayOut;
    }
}
