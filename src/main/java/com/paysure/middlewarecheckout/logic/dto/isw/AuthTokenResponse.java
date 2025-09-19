package com.paysure.middlewarecheckout.logic.dto.isw;



public class AuthTokenResponse {
    private String access_token;
    private String token_type;
    private int expires_in;
    private String scope;
    private String merchant_code;
    private String production_payment_code;
    private String requestor_id;
    private String payable_id;
    private String jti;
    private long generatedAt;


    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }

    public String getToken_type() {
        return token_type;
    }

    public void setToken_type(String token_type) {
        this.token_type = token_type;
    }

    public int getExpires_in() {
        return expires_in;
    }

    public void setExpires_in(int expires_in) {
        this.expires_in = expires_in;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getMerchant_code() {
        return merchant_code;
    }

    public void setMerchant_code(String merchant_code) {
        this.merchant_code = merchant_code;
    }

    public String getProduction_payment_code() {
        return production_payment_code;
    }

    public void setProduction_payment_code(String production_payment_code) {
        this.production_payment_code = production_payment_code;
    }

    public String getRequestor_id() {
        return requestor_id;
    }

    public void setRequestor_id(String requestor_id) {
        this.requestor_id = requestor_id;
    }

    public String getPayable_id() {
        return payable_id;
    }

    public void setPayable_id(String payable_id) {
        this.payable_id = payable_id;
    }

    public String getJti() {
        return jti;
    }

    public void setJti(String jti) {
        this.jti = jti;
    }

    public long getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(long generatedAt) {
        this.generatedAt = generatedAt;
    }
}
