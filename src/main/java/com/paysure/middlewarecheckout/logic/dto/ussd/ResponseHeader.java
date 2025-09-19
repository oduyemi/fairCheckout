package com.paysure.middlewarecheckout.logic.dto.ussd;

public class ResponseHeader {
    public String ResponseCode;
    public String ResponseMessage;

    public ResponseHeader() {
    }

    public ResponseHeader(String responseCode, String responseMessage) {
        ResponseCode = responseCode;
        ResponseMessage = responseMessage;
    }
}
