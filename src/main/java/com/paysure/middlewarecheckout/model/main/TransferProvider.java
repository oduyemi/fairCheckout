package com.paysure.middlewarecheckout.model.main;

public enum TransferProvider {
    WEMA("wema"),
    NINE_PSB("9PSB");
//    INTERSWITCH("ISW");

    private String channel;

    TransferProvider(String channel) {
        this.channel = channel;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
