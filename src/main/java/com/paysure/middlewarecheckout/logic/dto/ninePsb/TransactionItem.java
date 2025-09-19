package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class TransactionItem {
    private TransactionRefReport transaction;
    private OrderDetialsReport  order;
    private CustomerDetailsAlt customer;
    private String code;
    private String message;

    public TransactionRefReport getTransaction() {
        return transaction;
    }

    public void setTransaction(TransactionRefReport transaction) {
        this.transaction = transaction;
    }

    public OrderDetialsReport getOrder() {
        return order;
    }

    public void setOrder(OrderDetialsReport order) {
        this.order = order;
    }

    public CustomerDetailsAlt getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDetailsAlt customer) {
        this.customer = customer;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    @Override
    public String toString() {
        return "TransactionItem{" +
                "transaction=" + transaction +
                ", order=" + order +
                ", customer=" + customer +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
