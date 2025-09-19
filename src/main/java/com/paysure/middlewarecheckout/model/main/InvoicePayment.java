package com.paysure.middlewarecheckout.model.main;



import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "bills_payments")
public class InvoicePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @Column(name = "customer_name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "phone")
    private String phoneNumber;
    @Column(name = "amount", nullable = false)
    private BigDecimal amount;
//    @Column(name = "description")
//    private String description;
//    @Column(name = "status")
//    private String status;
//    @Column(name = "unique_ref", nullable = false)
//    private String uniqueRef;
    @Column(name = "payment_ref", nullable = false, unique = true)
    private String paymentRef;
    @Column(name = "transaction_ref", nullable = false, unique = true)
    private String transactionRef;
//    @Column(name = "link")
//    private String requestLink;
    @Column(name = "updated_date")
    private Timestamp updatedDate;
    @Column(name = "created_date", nullable = false)
    private Timestamp transactionDate;
    @Column(name = "invoice_id", nullable = false)
    private long invoiceId;

//    @Column(name = "payment_date")
//    private Timestamp paymentDate;
//    @Column(name = "expired_date")
//    private Timestamp dateExpired;
//    @Column(name = "close_date")
//    private Timestamp dateClosed;


    public InvoicePayment() {
    }

    public InvoicePayment(BigDecimal amount, String paymentRef, String transactionRef, Timestamp transactionDate,
                          long invoiceId, String name, String phoneNumber, String email) {
//        this.id = id;
        this.amount = amount;
        this.paymentRef = paymentRef;
        this.transactionRef = transactionRef;
//        this.updatedDate = updatedDate;
        this.transactionDate = transactionDate;
        this.invoiceId = invoiceId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentRef() {
        return paymentRef;
    }

    public void setPaymentRef(String paymentRef) {
        this.paymentRef = paymentRef;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }

    public long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
