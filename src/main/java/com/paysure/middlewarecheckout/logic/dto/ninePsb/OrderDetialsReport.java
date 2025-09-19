package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class OrderDetialsReport {
    private String amount;
    private String description;
    private String amountpaid;
    private String status;
    private String currency;


    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    @Override
    public String toString() {
        return "OrderDetialsReport{" +
                "amount='" + amount + '\'' +
                ", description='" + description + '\'' +
                ", amountpaid='" + amountpaid + '\'' +
                ", status='" + status + '\'' +
                ", currency='" + currency + '\'' +
                '}';
    }
}
