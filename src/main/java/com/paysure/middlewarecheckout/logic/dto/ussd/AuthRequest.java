package com.paysure.middlewarecheckout.logic.dto.ussd;

public class AuthRequest {
    public String Username;
    public String Password;

    public AuthRequest(String username, String password) {
        Username = username;
        Password = password;
    }
}
