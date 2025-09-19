package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class ListMeta {
    private String page;
    private String perpage;
    private String totlacount;
    private String message;

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
    }

    public String getPerpage() {
        return perpage;
    }

    public void setPerpage(String perpage) {
        this.perpage = perpage;
    }

    public String getTotlacount() {
        return totlacount;
    }

    public void setTotlacount(String totlacount) {
        this.totlacount = totlacount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

