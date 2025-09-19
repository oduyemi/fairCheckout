package com.paysure.middlewarecheckout.logic.dto;

public class NewUserResponseDto {
    public long id;
    public String code;
    public String link;


    @Override
    public String toString() {
        return "NewUserResponseDto{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", link='" + link + '\'' +
                '}';
    }
}
