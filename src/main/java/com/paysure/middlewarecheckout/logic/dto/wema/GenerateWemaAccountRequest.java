package com.paysure.middlewarecheckout.logic.dto.wema;

import com.paysure.middlewarecheckout.logic.dto.ninePsb.Customer;
import com.paysure.middlewarecheckout.model.main.TransferProvider;

public class GenerateWemaAccountRequest  {
//    private TransactionRef transaction;
    private String requestId;
    private String customerId;
    private String amount;
//    private String currency;
//    private String name;
//    private int hours;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    //    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getHours() {
//        return hours;
//    }
//
//    public void setHours(int hours) {
//        this.hours = hours;
//    }
}
