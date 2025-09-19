package com.paysure.middlewarecheckout.swagger.response;

import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.TransactionsList;

public class TransactionReport extends CustomResponse {
    private TransactionsList data;

    @Override
    public TransactionsList getData() {
        return data;
    }

    public void setData(TransactionsList data) {
        this.data = data;
    }
}
