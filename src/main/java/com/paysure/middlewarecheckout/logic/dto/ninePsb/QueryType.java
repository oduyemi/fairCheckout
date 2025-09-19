package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public enum QueryType {
    ACCOUNT_NO("account_no"),
    SESSION_ID("session_id"),
    LINKING_REF("linking_ref"),
    SYS_REF("ref");

    private String channel;


    QueryType(String channel) {
        this.channel = channel;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
