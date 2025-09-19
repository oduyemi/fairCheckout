package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TransactionRefAlt {
    private String externalreference;


    public String getExternalreference() {
        return externalreference;
    }

    public void setExternalreference(String externalreference) {
        this.externalreference = externalreference;
    }


    @Override
    public String toString() {
        return "TransactionRefAlt{" +
                "externalreference='" + externalreference + '\'' +
                '}';
    }
}
