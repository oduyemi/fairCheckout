package com.paysure.middlewarecheckout.logic.dto.ussd;

public class CoralRefundResponse {
    public ResponseHeader ResponseHeader;
    public ResponseDetails RefundDetails;

    public CoralRefundResponse() {
    }

    public CoralRefundResponse(ResponseHeader responseHeader, ResponseDetails responseDetails) {
        ResponseHeader = responseHeader;
        RefundDetails = responseDetails;
    }

    public ResponseHeader getResponseHeader() {
        return ResponseHeader;
    }

    public void setResponseHeader(ResponseHeader responseHeader) {
        ResponseHeader = responseHeader;
    }

    public ResponseDetails getRefundDetails() {
        return RefundDetails;
    }

    public void setRefundDetails(ResponseDetails refundDetails) {
        RefundDetails = refundDetails;
    }

}
