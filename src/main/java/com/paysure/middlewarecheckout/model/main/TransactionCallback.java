package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;

@Entity
@Table(name = "trans_callback")
public class TransactionCallback {

    @Id
    @Column(name="reference", nullable=false)
    private Long md;
    @Column(name="request_id", nullable=false)
    private String requestId;
    @Column(name="call_back")
    private String callBack;
    @Column(name="eci_flag")
    private String eciFlag;

    public TransactionCallback() {
    }

    public TransactionCallback(Long md, String requestId, String callBack, String eciFlag) {
        this.md = md;
        this.requestId = requestId;
        this.callBack = callBack;
        this.eciFlag = eciFlag;
    }

    public Long getMd() {
        return md;
    }

    public void setMd(Long md) {
        this.md = md;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getCallBack() {
        return callBack;
    }

    public void setCallBack(String callBack) {
        this.callBack = callBack;
    }

    public String getEciFlag() {
        return eciFlag;
    }

    public void setEciFlag(String eciFlag) {
        this.eciFlag = eciFlag;
    }


    @Override
    public String toString() {
        return "TransactionCallback{" +
                "MD='" + md + '\'' +
                ", requestId='" + requestId + '\'' +
                ", callBack='" + callBack + '\'' +
                ", eciFlag='" + eciFlag + '\'' +
                '}';
    }
}
