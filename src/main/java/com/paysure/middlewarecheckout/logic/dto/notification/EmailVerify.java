package com.paysure.middlewarecheckout.logic.dto.notification;

public class EmailVerify {
    private String to;
    private String subject;
    private String message;
    private String link;

    public EmailVerify(String to, String subject, String message, String link) {
        this.to = to;
        this.subject = subject;
        this.message = message;
        this.link = link;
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

    public String getLink() {
        return link;
    }
}

