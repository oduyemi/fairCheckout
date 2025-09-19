package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TransactionRefReport {
    private String reference;
    private String linkingreference;
    private String externalreference;
    private String date;


    public String getExternalreference() {
        return externalreference;
    }

    public void setExternalreference(String externalreference) {
        this.externalreference = externalreference;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLinkingreference() {
        return linkingreference;
    }

    public void setLinkingreference(String linkingreference) {
        this.linkingreference = linkingreference;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "TransactionRefReport{" +
                "reference='" + reference + '\'' +
                ", linkingreference='" + linkingreference + '\'' +
                ", externalreference='" + externalreference + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
