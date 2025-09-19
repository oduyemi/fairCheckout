package com.paysure.middlewarecheckout.logic.dto.ussd;


import org.hibernate.validator.constraints.Length;
import org.springframework.lang.Nullable;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class UssdDto {

    @NotBlank(message = "amount required")
    @Min(value = 50, message = "amount must more than 50")
    private BigDecimal amount;
//    @NotBlank(message = "reference required")

    @Nullable
    @Length(min = 0, max = 20, message = "reference cannot be more than 10 characters")
    private String reference;
    @NotBlank(message = "bank code required")
    private String bankCode;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }
}
