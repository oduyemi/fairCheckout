package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TransactionRef {
    private String reference;
    private String linkingreference;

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


    @Override
    public String toString() {
        return "TransactionRef{" +
                "reference='" + reference + '\'' +
                ", linkingreference='" + linkingreference + '\'' +
                '}';
    }
}
