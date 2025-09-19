package com.paysure.middlewarecheckout.logic.dto.isw;

public class NewIswCardPay {
    private String customerId;
    private String amount;
    private String transactionRef;
    private String currency;
    private DeviceInfo deviceInformation;
    private String authData;
    private String callbackUrl;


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

    public String getAuthData() {
        return authData;
    }

    public void setAuthData(String authData) {
        this.authData = authData;
    }

    public DeviceInfo getDeviceInformation() {
        return deviceInformation;
    }

    public void setDeviceInformation(DeviceInfo deviceInformation) {
        this.deviceInformation = deviceInformation;
    }

    public String getCallbackUrl() {
        return callbackUrl;
    }

    public void setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
    }
}
