package com.paysure.middlewarecheckout.model.main;

public enum InvoiceType {
    SINGLE("single"),
    MULTIPLE("multiple"),
    MULTIPLE_EXACT("fixed_multiple");

    private String invoiceType;

    InvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }

    public String getInvoiceType() {
        return invoiceType;
    }

    public void setInvoiceType(String channel) {
        this.invoiceType = invoiceType;
    }
}
