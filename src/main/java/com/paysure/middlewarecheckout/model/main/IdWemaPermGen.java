package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wema_perm_id")

public class IdWemaPermGen {
    @Id
    private int id;
    @Column(name = "merchant_id")
    private long merchantId;

//    @Column(name = "last_id")
//    private long lastId;


    @Column(name = "start")
    private long start;

    @Column(name = "end")
    private long end;

    @Column(name = "last_id")
    private long lastIns;


    public IdWemaPermGen() {

    }

    public IdWemaPermGen(long merchantId, long start, long end, long lastIns) {
        this.merchantId = merchantId;
//        this.lastId = lastId;
        this.start = start;
        this.end = end;
        this.lastIns = lastIns;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(long merchantId) {
        this.merchantId = merchantId;
    }

//    public long getLastId() {
//        return lastId;
//    }
//
//    public void setLastId(long lastId) {
//        this.lastId = lastId;
//    }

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

    public long getLastIns() {
        return lastIns;
    }

    public void setLastIns(long lastIns) {
        this.lastIns = lastIns;
    }
}
