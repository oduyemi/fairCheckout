package com.paysure.middlewarecheckout.logic.dto;

public class SetMerchantFee {
    private long Id;
    private boolean ApplyDefaultCharge;

    private boolean FeeByPercentage;
    private double Fee;
    private double MaxFeeAmount;
    private String FeeBearer;
    private boolean ChargeCard;
    private double CardFee;
    private String CardFeeBearer;


    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public boolean isApplyDefaultCharge() {
        return ApplyDefaultCharge;
    }

    public void setApplyDefaultCharge(boolean applyDefaultCharge) {
        ApplyDefaultCharge = applyDefaultCharge;
    }

    public boolean isFeeByPercentage() {
        return FeeByPercentage;
    }

    public void setFeeByPercentage(boolean feeByPercentage) {
        FeeByPercentage = feeByPercentage;
    }

    public double getFee() {
        return Fee;
    }

    public void setFee(double fee) {
        Fee = fee;
    }

    public double getMaxFeeAmount() {
        return MaxFeeAmount;
    }

    public void setMaxFeeAmount(double maxFeeAmount) {
        MaxFeeAmount = maxFeeAmount;
    }

    public String getFeeBearer() {
        return FeeBearer;
    }

    public void setFeeBearer(String feeBearer) {
        FeeBearer = feeBearer;
    }

    public boolean isChargeCard() {
        return ChargeCard;
    }

    public void setChargeCard(boolean chargeCard) {
        ChargeCard = chargeCard;
    }

    public double getCardFee() {
        return CardFee;
    }

    public void setCardFee(double cardFee) {
        CardFee = cardFee;
    }

    public String getCardFeeBearer() {
        return CardFeeBearer;
    }

    public void setCardFeeBearer(String cardFeeBearer) {
        CardFeeBearer = cardFeeBearer;
    }
}


