package com.paysure.middlewarecheckout.logic.dto.wema;

public class WemaNotificationResponse {
//    "transactionreference": "string", //Unique reference from the Vendor
//            "status":"string",//00-Okay
//            "status_desc":"string"

    private String transactionreference;
    private String status;
    private String status_desc;


    public WemaNotificationResponse(String transactionreference, String status, String status_desc) {
        this.transactionreference = transactionreference;
        this.status = status;
        this.status_desc = status_desc;
    }

    public String getTransactionreference() {
        return transactionreference;
    }

    public void setTransactionreference(String transactionreference) {
        this.transactionreference = transactionreference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus_desc() {
        return status_desc;
    }

    public void setStatus_desc(String status_desc) {
        this.status_desc = status_desc;
    }
}
