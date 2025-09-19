package com.paysure.middlewarecheckout.logic.dto.wema;

import java.util.List;

public class TransactionQueryResponse {
    private String status;
    private String status_desc;
    private List<TransQueryItems> transactions;


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus_desc() {
        return status_desc;
    }

    public void setStatus_desc(String status_desc) {
        this.status_desc = status_desc;
    }

    public List<TransQueryItems> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransQueryItems> transactions) {
        this.transactions = transactions;
    }
}
