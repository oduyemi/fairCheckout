package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class NotificationDto {
    private TransactionRefAlt transaction;
    private OrderDetialsAlt order;
    private CustomerDetailsAlt customer;
    private String code;
    private String message;

    public TransactionRefAlt getTransaction() {
        return transaction;
    }

    public void setTransaction(TransactionRefAlt transaction) {
        this.transaction = transaction;
    }

    public OrderDetialsAlt getOrder() {
        return order;
    }

    public void setOrder(OrderDetialsAlt order) {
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
        return "NotificationDto{" +
                "transaction=" + transaction +
                ", order=" + order +
                ", customer=" + customer +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}


//
//{
//        "transaction": {
//        "externalreference": "999999211117093618143643754650"
//        },
//        "order": {
//        "amount": "3.00",
//        "currency": "NGN",
//        "status": "PAID",
//        "amountpaid": "3.00"
//        },
//        "customer": {
//        "account": {
//        "number": "5059775116",
//        "bank": "9PSB",
//        "senderbankcode": "044",
//        "senderbankname": "ACCESS BANK",
//        "type": "STATIC",
//        "senderaccountnumber": "0000000000",
//        "sendername": "TEST USER"
//        }
//        },
//        "code": "00",
//        "message": "Successful"
//        }
