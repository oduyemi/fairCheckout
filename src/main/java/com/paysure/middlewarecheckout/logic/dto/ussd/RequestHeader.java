package com.paysure.middlewarecheckout.logic.dto.ussd;

public class RequestHeader {
    public String Username;
    public String Password;

    public RequestHeader(String username, String password) {
        Username = username;
        Password = password;
    }
}
