package com.paysure.middlewarecheckout.logic.dto.notification;

public class NewAccount {
    private String to;
    private String subject;
    private String message;
    private String resetLink;
    private String name;
    private String password;

    public NewAccount(String to, String subject, String message, String resetLink, String name, String password) {
        this.to = to;
        this.subject = subject;
        this.message = message;
        this.resetLink = resetLink;
        this.name = name;
        this.password = password;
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

    public String getPassword() {
        return password;
    }
}


//{
//  "to": "string",
//  "subject": "string",
//  "name": "string",
//  "message": "string",
//  "resetLink": "string",
//  "password": "string"
//}