package com.paysure.middlewarecheckout.model.ids;


import jakarta.persistence.*;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

@Entity
@Table(name="auth_token")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String tokenProvider;
    private long expires_in;
    @Lob
    private String  access_token;
    private long generatedAt;
    private String env;

    private Token(){

    }
    public Token(long expires_in, String access_token, String tokenProvider, String env) {
//        this.id = id;
        this.expires_in = expires_in;
        this.access_token = access_token;
        this.tokenProvider = tokenProvider;
        this.generatedAt = DateTime().getTime();
        this.env = env;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getExpires_in() {
        return expires_in;
    }

    public void setExpires_in(long expires_in) {
        this.expires_in = expires_in;
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }

    public String getTokenProvider() {
        return tokenProvider;
    }

    public void setTokenProvider(String tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    public long getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(long generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getEnv() {
        return env;
    }

    public void setEnv(String env) {
        this.env = env;
    }


    @Override
    public String toString() {
        return "Token{" +
                "id=" + id +
                ", tokenProvider='" + tokenProvider + '\'' +
                ", expires_in=" + expires_in +
                ", access_token='" + access_token + '\'' +
                ", generatedAt=" + generatedAt +
                ", env='" + env + '\'' +
                '}';
    }
}
