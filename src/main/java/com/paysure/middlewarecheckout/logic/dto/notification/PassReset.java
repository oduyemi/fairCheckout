package com.paysure.middlewarecheckout.logic.dto.notification;

public class PassReset {
    private String to;
    private String subject;
    private String message;
    private String resetLink;
    private String name;

    public PassReset(String to, String subject, String message, String resetLink, String name) {
        this.to = to;
        this.subject = subject;
        this.message = message;
        this.resetLink = resetLink;
        this.name = name;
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

    public String getResetLink() {
        return resetLink;
    }

    public String getName() {
        return name;
    }
}

//{
//  "to": "string",
//  "subject": "string",
//  "name": "string",
//  "message": "string",
//  "resetLink": "string"
//}

