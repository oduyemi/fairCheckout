package com.paysure.middlewarecheckout.logic.dto.wema;

public class VerifyAccountResponseDto {
    private String accountname;
    private String status;
    private String status_desc;

    public VerifyAccountResponseDto() {
    }

    public VerifyAccountResponseDto(String accountname, String status, String status_desc) {
        this.accountname = accountname;
        this.status = status;
        this.status_desc = status_desc;
    }

    public String getAccountname() {
        return accountname;
    }

    public void setAccountname(String accountname) {
        this.accountname = accountname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus_desc() {
        return status_desc;
    }

    public void setStatus_desc(String status_desc) {
        this.status_desc = status_desc;
    }
}
