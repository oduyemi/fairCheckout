package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class GenerateAccount {
    private TransactionRef transaction;
    private OrderDetials order;
    private CustomerDetails customer;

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
}
