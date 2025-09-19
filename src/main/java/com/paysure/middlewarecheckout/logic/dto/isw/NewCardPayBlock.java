package com.paysure.middlewarecheckout.logic.dto.isw;

import org.springframework.lang.Nullable;

public class NewCardPayBlock {
    private String customerId;
    private String amount;
    private String transactionRef;
    private String currency;
    private String data;

    @Nullable
    private String callBackUrl;

    @Nullable
    private DeviceInfo deviceInformation;


    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public DeviceInfo getDeviceInformation() {
        return deviceInformation;
    }

    public void setDeviceInformation(DeviceInfo deviceInformation) {
        this.deviceInformation = deviceInformation;
    }

    @Nullable
    public String getCallBackUrl() {
        return callBackUrl;
    }

    public void setCallBackUrl(@Nullable String callBackUrl) {
        this.callBackUrl = callBackUrl;
    }
}
