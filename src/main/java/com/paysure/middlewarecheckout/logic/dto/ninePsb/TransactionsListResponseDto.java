package com.paysure.middlewarecheckout.logic.dto.ninePsb;

import java.util.List;

public class TransactionsListResponseDto {
    private List<TransactionItemResponseDto> transactions;
    private ListMeta _metadata;
    private String code;
    private String message;

    public TransactionsListResponseDto(List<TransactionItemResponseDto> retTransList, ListMeta metadata, String message) {
        this.transactions = retTransList;
        this._metadata = metadata;
        this.message = message;
    }


    public List<TransactionItemResponseDto> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionItemResponseDto> transactions) {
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
