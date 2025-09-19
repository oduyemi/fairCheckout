package com.paysure.middlewarecheckout.logic.dto;

public class MerchantConfirmDto {
    private long Id;
    private boolean IsBusinessCertConfirmed;
    private boolean IsCacCertConfirmed;

    public long getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public boolean isBusinessCertConfirmed() {
        return IsBusinessCertConfirmed;
    }

    public void setBusinessCertConfirmed(boolean businessCertConfirmed) {
        IsBusinessCertConfirmed = businessCertConfirmed;
    }

    public boolean isCacCertConfirmed() {
        return IsCacCertConfirmed;
    }

    public void setCacCertConfirmed(boolean cacCertConfirmed) {
        IsCacCertConfirmed = cacCertConfirmed;
    }
}
