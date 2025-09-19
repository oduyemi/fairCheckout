package com.paysure.middlewarecheckout.logic.dto;

import java.math.BigDecimal;

public class VirtualAccountStatus {
    private boolean isPaid;
    private String message;
    private BigDecimal amountPaid;
    private String transactionRef;

    public VirtualAccountStatus(boolean isPaid, String message, BigDecimal amountPaid, String transactionRef) {
        this.isPaid = isPaid;
        this.message = message;
        this.amountPaid = amountPaid;
        this.transactionRef = transactionRef;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public String getMessage() {
        return message;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }
}
