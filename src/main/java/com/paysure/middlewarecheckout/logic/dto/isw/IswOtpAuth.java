package com.paysure.middlewarecheckout.logic.dto.isw;

import org.springframework.lang.Nullable;

public class IswOtpAuth extends IswAuthTrans{

    @Nullable
    private String otp;

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }


    @Override
    public String toString() {
        return "IswOtpAuth{" +
                "otp='" + otp + '\'' +
                '}';
    }
}
