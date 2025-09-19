package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.sql.Timestamp;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

@Entity
@Table(name = "inward_trans_app_log")
public class AppLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "merchant_id")
    @Column(name = "merchant_id")
//    private Merchant merchant_id;
    private Long merchant_id;
    @Column(name = "request_id", length = 64)
    private String requestId;
    @Column(name = "transaction_id", length = 64)
    private String transactionId;
    @Column(name = "session_id", length = 64)
    private String SessionId;
    @Column(name = "action", length = 64)
    private String action;
    @Column(name = "action_description", length = 128)
    private String actionDesc;
    @Lob
    @Column(name = "request_payload")
    private String requestPayload;
    @Column(name = "response_code", length = 16)
    private String ResponseCode;
    @Lob
    @Column(name = "response_payload")
    private String responsePayload;

    public AppLog(long merchant_id, String requestId, String transactionId, String sessionId, String action, String actionDesc, String requestPayload, String responseCode, String responsePayload) {
//        this.id = id;
        this.createdDate = DateTime();
        this.merchant_id = merchant_id;
        this.requestId = requestId;
        this.transactionId = transactionId;
        SessionId = sessionId;
        this.action = action;
        this.actionDesc = actionDesc;
        this.requestPayload = requestPayload;
        ResponseCode = responseCode;
        this.responsePayload = responsePayload;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Long getMerchant_id() {
        return merchant_id;
    }

    public void setMerchant_id(Long merchant_id) {
        this.merchant_id = merchant_id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getSessionId() {
        return SessionId;
    }

    public void setSessionId(String sessionId) {
        SessionId = sessionId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getActionDesc() {
        return actionDesc;
    }

    public void setActionDesc(String actionDesc) {
        this.actionDesc = actionDesc;
    }

    public String getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(String requestPayload) {
        this.requestPayload = requestPayload;
    }

    public String getResponseCode() {
        return ResponseCode;
    }

    public void setResponseCode(String responseCode) {
        ResponseCode = responseCode;
    }

    public String getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(String responsePayload) {
        this.responsePayload = responsePayload;
    }
}
