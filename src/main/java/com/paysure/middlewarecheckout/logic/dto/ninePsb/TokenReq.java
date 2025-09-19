package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TokenReq {
    private String publickey;
    private String privatekey;

    public String getPublickey() {
        return publickey;
    }

    public void setPublickey(String publickey) {
        this.publickey = publickey;
    }

    public String getPrivatekey() {
        return privatekey;
    }

    public void setPrivatekey(String privatekey) {
        this.privatekey = privatekey;
    }
}
