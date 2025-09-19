package com.paysure.middlewarecheckout.logic.dto.ussd;


import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class UssdReversalDto extends UssdStatusDto {
    @NotBlank(message = "requestId required")
    private String requestId;
    @NotBlank(message = "transactionRef required")
    private String transactionRef;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }
}
