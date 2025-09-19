package com.paysure.middlewarecheckout.swagger.response;

import com.paysure.middlewarecheckout.logic.dto.CustomResponse;

public class AccountAction extends CustomResponse {
    private String data;

    @Override
    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
