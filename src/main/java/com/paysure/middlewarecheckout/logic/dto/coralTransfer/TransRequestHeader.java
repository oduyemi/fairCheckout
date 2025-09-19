package com.paysure.middlewarecheckout.logic.dto.coralTransfer;

public class TransRequestHeader {
    private String clientId;
    private String requestType;

    public TransRequestHeader(String clientId, String requestType) {
        this.clientId = clientId;
        this.requestType = requestType;
    }

    public String getClientId() {
        return clientId;
    }

    public String getRequestType() {
        return requestType;
    }
}
