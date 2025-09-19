package com.paysure.middlewarecheckout.logic.dto.isw;

public class CompleteTransaction extends IswOtpAuth {
    private String customerName;
    private String customerPhone;
    private String customerEmail;
//    private String transRef;

//    private String paymentDesc;


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

//    public String getPaymentDesc() {
//        return paymentDesc;
//    }
//
//    public void setPaymentDesc(String paymentDesc) {
//        this.paymentDesc = paymentDesc;
//    }


//    public String getTransRef() {
//        return transRef;
//    }
//
//    public void setTransRef(String transRef) {
//        this.transRef = transRef;
//    }


    @Override
    public String toString() {
        return "CompleteTransaction{" +
                "customerName='" + customerName + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
//                ", transRef='" + transRef + '\'' +
                '}';
    }
}
