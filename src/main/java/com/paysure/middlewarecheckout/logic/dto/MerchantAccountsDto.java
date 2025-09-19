package com.paysure.middlewarecheckout.logic.dto;

public class MerchantAccountsDto {
    private long start;
    private long end;
    private int id;


    public long getStart() {
        return start;
    }

    public void setStart(long start) {
        this.start = start;
    }

    public long getEnd() {
        return end;
    }

    public void setEnd(long end) {
        this.end = end;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
