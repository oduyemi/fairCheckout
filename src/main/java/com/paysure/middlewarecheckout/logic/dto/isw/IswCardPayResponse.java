package com.paysure.middlewarecheckout.logic.dto.isw;

public class IswCardPayResponse {
    private String transactionRef;
    private String transactionId;
    private String paymentId;
    private String message;
    private String MD;
    private String ACSUrl;
    private String TermUrl;
    private String PaReq;
    private String eciFlag;
    private String amount;
    private String responseCode;
    private String plainTextSupportMessage;


    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMD() {
        return MD;
    }

    public void setMD(String MD) {
        this.MD = MD;
    }

    public String getACSUrl() {
        return ACSUrl;
    }

    public void setACSUrl(String ACSUrl) {
        this.ACSUrl = ACSUrl;
    }

    public String getTermUrl() {
        return TermUrl;
    }

    public void setTermUrl(String termUrl) {
        TermUrl = termUrl;
    }

    public String getPaReq() {
        return PaReq;
    }

    public void setPaReq(String paReq) {
        PaReq = paReq;
    }

    public String getEciFlag() {
        return eciFlag;
    }

    public void setEciFlag(String eciFlag) {
        this.eciFlag = eciFlag;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getPlainTextSupportMessage() {
        return plainTextSupportMessage;
    }

    public void setPlainTextSupportMessage(String plainTextSupportMessage) {
        this.plainTextSupportMessage = plainTextSupportMessage;
    }
}
