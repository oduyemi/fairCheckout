package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wema_perm_mer")

public class WemaPermMerchantBlock {
    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "start")
    private long start;

    @Column(name = "end")
    private long end;

    @Column(name = "last_id")
    private long lastIns;

    public WemaPermMerchantBlock() {

    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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
