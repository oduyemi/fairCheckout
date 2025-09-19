package com.paysure.middlewarecheckout.logic.dto.ussd;

public class CoralUssdStatusReq {
    public RequestHeader RequestHeader;
    public RequestDetails RequestDetails;

    public CoralUssdStatusReq(RequestHeader requestHeader, RequestDetails requestDetails) {
        RequestHeader = requestHeader;
        RequestDetails = requestDetails;
    }
}
