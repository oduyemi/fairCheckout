package com.paysure.middlewarecheckout.logic.dto.ussd;

public class CoralResponse {
    public ResponseHeader ResponseHeader;
    public ResponseDetails ResponseDetails;//RefundDetails

    public CoralResponse() {
    }

    public CoralResponse(ResponseHeader responseHeader, ResponseDetails responseDetails) {
        ResponseHeader = responseHeader;
        ResponseDetails = responseDetails;
    }

}
