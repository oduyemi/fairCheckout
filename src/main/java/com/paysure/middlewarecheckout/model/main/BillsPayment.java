package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Table(name = "bills_payment")
public class BillsPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;


    public String BillPaymentProductId;
    public BigDecimal Amount;
    public String TransactionRef;
    public String Name;
    public String Email;
    public String PhoneNumber;
    public String CustomerId;
    public String Metadata;
    public boolean IsCompleted;
    public String Rrr;
    public BigDecimal PayingAmount;
    public String Provider;
    public String VtBillersCode;
    public String VtVariationCode;
    public String ExtraData;
    public String RequestId;
    public Date ValueDate;

    public int CreatedBy;

    public int ModifiedBy;

    public Date ModifiedDate;

    public Date CreatedDate;
}
