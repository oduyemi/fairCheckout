package com.paysure.middlewarecheckout.swagger.response;

import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.TransactionItemResponseDto;

public class TransactionReportResponse extends CustomResponse {
    private TransactionItemResponseDto data;

    @Override
    public TransactionItemResponseDto getData() {
        return data;
    }

    public void setData(TransactionItemResponseDto data) {
        this.data = data;
    }
}
