package com.paysure.middlewarecheckout.logic.dto.isw;

public class NewCardPayBlockPaySure extends NewCardPayBlock{
    private String merchantKey;

    public String getMerchantKey() {
        return merchantKey;
    }

    public void setMerchantKey(String merchantKey) {
        this.merchantKey = merchantKey;
    }
}
