package com.paysure.middlewarecheckout.logic.dto.ninePsb;

import java.util.List;

public class TransactionsList {
    private List<TransactionItem> transactions;
    private ListMeta _metadata;
    private String code;
    private String message;


    public List<TransactionItem> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionItem> transactions) {
        this.transactions = transactions;
    }

    public ListMeta get_metadata() {
        return _metadata;
    }

    public void set_metadata(ListMeta _metadata) {
        this._metadata = _metadata;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    @Override
    public String toString() {
        return "TransactionsList{" +
                "transactions=" + transactions +
                ", _metadata=" + _metadata +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
