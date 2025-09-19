package com.paysure.middlewarecheckout.model.main;

public enum BusinessType {
//    Corporate Entity
//Business (Sole Proprietorship/SME)
//NGOs
//Public Institution
    Corporate("Corporate Entity"),
    Business("Business (Sole Proprietorship/SME)"),
    Public("Public Institution");

    private String businessType;

    BusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }
}
