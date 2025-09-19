package com.paysure.middlewarecheckout.logic.dto.ussd;

public class CoralPayResponseDto {
    //{"ResponseCode":"00","ResponseMessage":"Successful "}

    private String ResponseCode;
    private String ResponseMessage;

    public String getResponseCode() {
        return ResponseCode;
    }

    public void setResponseCode(String responseCode) {
        ResponseCode = responseCode;
    }

    public CoralPayResponseDto(String responseCode, String responseMessage) {
        ResponseCode = responseCode;
        ResponseMessage = responseMessage;
    }
}
