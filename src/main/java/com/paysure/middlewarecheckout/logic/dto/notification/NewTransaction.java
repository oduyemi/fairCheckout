package com.paysure.middlewarecheckout.logic.dto.notification;

import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public class NewTransaction {
    private String to;
    private String subject;
    private String message;
    private String name;
    private String createdDate;
    private String amount;
    private String replyTo;
    private String billerLogo;
    private List<TransactionItems> items;

    public NewTransaction(String to, String subject, String message, String name, String createdDate, String amount, String replyTo, String billerLogo, List<TransactionItems> items) {
        this.to = to;
        this.subject = subject;
        this.message = message;
        this.name = name;
        this.createdDate = createdDate;
        this.amount = amount;
        this.replyTo = replyTo;
        this.billerLogo = billerLogo;
        this.items = items;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }

    public String getName() {
        return name;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getAmount() {
        return amount;
    }

    public String getReplyTo() {
        return replyTo;
    }

    public String getBillerLogo() {
        return billerLogo;
    }

    public List<TransactionItems> getItems() {
        return items;
    }
}


//{
//  "to": "string",
//  "subject": "string",
//  "name": "string",
//  "message": "string",
//  "createdDate": "2023-09-26T02:27:21.234Z",
//  "amount": "string",
//  "replyTo": "string",
//  "billerLogo": "string",
//  "items": [
//    {
//      "name": "string",
//      "value": "string"
//    }
//  ]
//}