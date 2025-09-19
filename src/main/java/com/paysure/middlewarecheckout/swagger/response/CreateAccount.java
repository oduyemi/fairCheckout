package com.paysure.middlewarecheckout.swagger.response;

import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.AccountResponseDto;

public class CreateAccount extends CustomResponse {
    private AccountResponseDto data;

    @Override
    public AccountResponseDto getData() {
        return data;
    }

    public void setData(AccountResponseDto data) {
        this.data = data;
    }
}
