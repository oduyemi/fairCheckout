package com.paysure.middlewarecheckout.swagger.response;

import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.TransactionsList;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.TransactionsListResponseDto;

public class TransactionReportListResponse extends CustomResponse {
    private TransactionsListResponseDto data;

    @Override
    public TransactionsListResponseDto getData() {
        return data;
    }

    public void setData(TransactionsListResponseDto data) {
        this.data = data;
    }
}
