package com.paysure.middlewarecheckout.logic.dto.isw;

public class IswOtpAuthResponse extends IswAuthTransResponse {
    private String cardType;


    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }
}
