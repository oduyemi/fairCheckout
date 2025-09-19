package com.paysure.middlewarecheckout.model.main;

public enum InvoiceStatus {
    ACTIVE("active"),
    CLOSED("closed"),
    PAID("paid"),
    EXPIRED("expired");

    private String status;

    InvoiceStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String channel) {
        this.status = channel;
    }
}
