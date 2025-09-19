package com.paysure.middlewarecheckout.logic.dto;

public class MerchantLimit {
    private long id;
    private double singleTransfer;
    private double dailyTransfer;
    private double maximumCollection;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getSingleTransfer() {
        return singleTransfer;
    }

    public void setSingleTransfer(double singleTransfer) {
        this.singleTransfer = singleTransfer;
    }

    public double getDailyTransfer() {
        return dailyTransfer;
    }

    public void setDailyTransfer(double dailyTransfer) {
        this.dailyTransfer = dailyTransfer;
    }

    public double getMaximumCollection() {
        return maximumCollection;
    }

    public void setMaximumCollection(double maximumCollection) {
        this.maximumCollection = maximumCollection;
    }
}
