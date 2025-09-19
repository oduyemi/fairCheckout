package com.paysure.middlewarecheckout.logic.dto.ussd;


import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class UssdStatusDto {
    private BigDecimal amount;
    @NotBlank(message = "transactionRef required")
    private String codeReference;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCodeReference() {
        return codeReference;
    }

    public void setCodeReference(String codeReference) {
        this.codeReference = codeReference;
    }


    @Override
    public String toString() {
        return "UssdStatusDto{" +
                "amount='" + amount + '\'' +
                ", transactionRef='" + codeReference + '\'' +
                '}';
    }
}
