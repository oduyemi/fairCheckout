package com.paysure.middlewarecheckout.logic.dto;

import java.math.BigDecimal;

public class VerifyMerchantResponseDto {

    private String merchantCatId;
    private String merchantName;
    private String icadTransId;
    private BigDecimal surCharge;
    private boolean applySurChargeByPercent;
    private BigDecimal maxPercentFee;
    private BigDecimal cardProcessingFee;
    private boolean isLive;

    public VerifyMerchantResponseDto(String merchantCatId, String merchantName, String icadTransId, BigDecimal surCharge, boolean applySurChargeByPercent, BigDecimal maxPercentFee, BigDecimal cardProcessingFee, boolean isLive) {
        this.merchantCatId = merchantCatId;
        this.merchantName = merchantName;
        this.icadTransId = icadTransId;
        this.surCharge = surCharge;
        this.applySurChargeByPercent = applySurChargeByPercent;
        this.maxPercentFee = maxPercentFee;
        this.cardProcessingFee = cardProcessingFee;
        this.isLive = isLive;
    }

    public String getMerchantCatId() {
        return merchantCatId;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public String getIcadTransId() {
        return icadTransId;
    }

    public BigDecimal getSurCharge() {
        return surCharge;
    }

    public boolean isApplySurChargeByPercent() {
        return applySurChargeByPercent;
    }

    public BigDecimal getMaxPercentFee() {
        return maxPercentFee;
    }

    public BigDecimal getCardProcessingFee() {
        return cardProcessingFee;
    }

    public boolean isLive() {
        return isLive;
    }
}

// validatePublicKeyResponse({
// 	merchantCatId: "0000",
// 	merchantName: "Bill Merchant",
// 	icadTransId: `PS${Math.floor((Math.random() * 1000000000000) + 1)}`,
// 	surCharge: 0,
// 	applySurChargeByPercent: false,
// 	maxPercentFee: 0,
// 	cardProcessingFee: 0
// }, keyStat[0])

//