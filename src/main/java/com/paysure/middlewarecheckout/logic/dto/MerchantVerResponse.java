package com.paysure.middlewarecheckout.logic.dto;

import java.math.BigDecimal;

public class MerchantVerResponse {
    private long id;
    private String name;
    private String code;
    private String merchantCatId;
    private String transactionCode;
    private String callBack;
    private BigDecimal charge;
    private boolean applyChargeByPercent;
    private double maxCharge;
    private boolean shouldChargeCard;
    private BigDecimal cardCharge;
    private String feeBearer;
    private String cardFeeBearer;

    private boolean applyDefaultCharge;
    private boolean isLive;
    private String testWebhook;
    private String webHook;
    private String testCallback;
    private String callback;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(String transactionCode) {
        this.transactionCode = transactionCode;
    }

    public BigDecimal getCharge() {
        return charge;
    }

    public void setCharge(BigDecimal charge) {
        this.charge = charge;
    }

    public boolean isApplyChargeByPercent() {
        return applyChargeByPercent;
    }

    public void setApplyChargeByPercent(boolean applyChargeByPercent) {
        this.applyChargeByPercent = applyChargeByPercent;
    }

    public double getMaxCharge() {
        return maxCharge;
    }

    public void setMaxCharge(double maxCharge) {
        this.maxCharge = maxCharge;
    }

    public BigDecimal getCardCharge() {
        return cardCharge;
    }

    public void setCardCharge(BigDecimal cardCharge) {
        this.cardCharge = cardCharge;
    }

    public String getCallBack() {
        return callBack;
    }

    public void setCallBack(String callBack) {
        this.callBack = callBack;
    }

    public boolean isShouldChargeCard() {
        return shouldChargeCard;
    }

    public void setShouldChargeCard(boolean shouldChargeCard) {
        this.shouldChargeCard = shouldChargeCard;
    }

    public String getMerchantCatId() {
        return merchantCatId;
    }

    public void setMerchantCatId(String merchantCatId) {
        this.merchantCatId = merchantCatId;
    }

    public String getFeeBearer() {
        return feeBearer;
    }

    public void setFeeBearer(String feeBearer) {
        this.feeBearer = feeBearer;
    }

    public String getCardFeeBearer() {
        return cardFeeBearer;
    }

    public void setCardFeeBearer(String cardFeeBearer) {
        this.cardFeeBearer = cardFeeBearer;
    }

    public boolean isApplyDefaultCharge() {
        return applyDefaultCharge;
    }

    public void setApplyDefaultCharge(boolean applyDefaultCharge) {
        this.applyDefaultCharge = applyDefaultCharge;
    }

    public boolean isLive() {
        return isLive;
    }

    public void setLive(boolean live) {
        isLive = live;
    }

    public String getTestWebhook() {
        return testWebhook;
    }

    public void setTestWebhook(String testWebhook) {
        this.testWebhook = testWebhook;
    }

    public String getWebHook() {
        return webHook;
    }

    public void setWebHook(String webHook) {
        this.webHook = webHook;
    }

    public String getTestCallback() {
        return testCallback;
    }

    public void setTestCallback(String testCallback) {
        this.testCallback = testCallback;
    }

    public String getCallback() {
        return callback;
    }

    public void setCallback(String callback) {
        this.callback = callback;
    }


    @Override
    public String toString() {
        return "MerchantVerResponse{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", merchantCatId='" + merchantCatId + '\'' +
                ", transactionCode='" + transactionCode + '\'' +
                ", callBack='" + callBack + '\'' +
                ", charge=" + charge +
                ", applyChargeByPercent=" + applyChargeByPercent +
                ", maxCharge=" + maxCharge +
                ", shouldChargeCard=" + shouldChargeCard +
                ", cardCharge=" + cardCharge +
                ", feeBearer='" + feeBearer + '\'' +
                ", cardFeeBearer='" + cardFeeBearer + '\'' +
                ", applyDefaultCharge=" + applyDefaultCharge +
                ", isLive=" + isLive +
                ", testWebhook='" + testWebhook + '\'' +
                ", webHook='" + webHook + '\'' +
                ", testCallback='" + testCallback + '\'' +
                ", callback='" + callback + '\'' +
                '}';
    }
}
