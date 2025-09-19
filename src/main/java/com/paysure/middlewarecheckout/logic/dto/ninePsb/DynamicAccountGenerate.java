package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class DynamicAccountGenerate {
    private TransactionRef transaction;
    private OrderDetials order;
    private CustomerDetails customer;
    private String code;
    private String message;

    public TransactionRef getTransaction() {
        return transaction;
    }

    public void setTransaction(TransactionRef transaction) {
        this.transaction = transaction;
    }

    public OrderDetials getOrder() {
        return order;
    }

    public void setOrder(OrderDetials order) {
        this.order = order;
    }

    public CustomerDetails getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDetails customer) {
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
        return "DynamicAccountGenerate{" +
                "transaction=" + transaction +
                ", order=" + order +
                ", customer=" + customer +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
