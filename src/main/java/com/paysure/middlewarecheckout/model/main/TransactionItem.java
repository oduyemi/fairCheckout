package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;


@Entity
@Table(name = "transaction_item")
public class TransactionItem {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "paysure_id", length = 64, unique = true)
    private String paysureRef;
    @Column(name = "transaction_id", length = 64, unique = true)
    private String transactionId;
    @Column(name = "transaction_ref", length = 64, unique = true)
    private String transactionRef;
    @Column(name = "merchant_transaction_ref", length = 64, unique = true)
    private String merchantTransactionRef;
    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;
    @Column(name = "customer_name", length = 64)
    private String customerName;
    @Column(name = "customer_phone", length = 16)
    private String customerPhone;
    @Column(name = "customer_email", length = 64)
    private String customerEmail;
    @Column(name = "status", length = 16)
    private String status;
    @Column(name = "processor_id", length = 64)
    private String processorId;
    @Column(name = "enabler", length = 32)
    private String enabler;
    @Column(name = "narration", length = 32)
    private String narration;
    @Column(name = "merchant_id")
    private long merchantId;
    @Column(name = "settlement_status")
    private boolean statusSettle;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "source_bank")
    private String sourceBank;

    @Column(name = "fee_amount")
    private BigDecimal feeAmount;

    @Column(name = "card_fee_amount")
    private BigDecimal cardFeeAmount;

    @Column(name = "fee_bearer", length = 16)
    private String feeBearer;

    @Column(name = "card_fee_bearer", length = 16)
    private String cardFeeBearer;

    @Column(name = "transaction_date", length = 32)
    private String transactionDate;

    @Column(name = "is_notification_sent")
    private boolean isNotificationSent = false;

    @Column(name = "notification_date")
    private Timestamp notificationSentDate;

    @Column(name = "channel", length = 16)
    private String channel;

    @PrePersist
    @PreUpdate
    private void ensureNotificationSentIsFalse() {
        this.isNotificationSent = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaysureRef() {
        return paysureRef;
    }

    public void setPaysureRef(String paysureRef) {
        this.paysureRef = paysureRef;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public String getMerchantTransactionRef() {
        return merchantTransactionRef;
    }

    public void setMerchantTransactionRef(String merchantTransactionRef) {
        this.merchantTransactionRef = merchantTransactionRef;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProcessorId() {
        return processorId;
    }

    public void setProcessorId(String processorId) {
        this.processorId = processorId;
    }

    public String getEnabler() {
        return enabler;
    }

    public void setEnabler(String enabler) {
        this.enabler = enabler;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(long merchantId) {
        this.merchantId = merchantId;
    }

    public boolean isStatusSettle() {
        return statusSettle;
    }

    public void setStatusSettle(boolean statusSettle) {
        this.statusSettle = statusSettle;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getFeeAmount() {
        return feeAmount;
    }

    public void setFeeAmount(BigDecimal feeAmount) {
        this.feeAmount = feeAmount;
    }

    public BigDecimal getCardFeeAmount() {
        return cardFeeAmount;
    }

    public void setCardFeeAmount(BigDecimal cardFeeAmount) {
        this.cardFeeAmount = cardFeeAmount;
    }

    public String getFeeBearer() {
        return feeBearer;
    }

    public void setFeeBearer(String feeBearer) {
        this.feeBearer = feeBearer;
    }

    public String getCardFeeBearer() {
        return cardFeeBearer;
    }

    public void setCardFeeBearer(String cardFeeBearer) {
        this.cardFeeBearer = cardFeeBearer;
    }

    public String getSourceBank() {
        return sourceBank;
    }

    public void setSourceBank(String sourceBank) {
        this.sourceBank = sourceBank;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public boolean isNotificationSent() {
        return isNotificationSent;
    }

    public void setNotificationSent(boolean notificationSent) {
        isNotificationSent = notificationSent;
    }

    public Timestamp getNotificationSentDate() {
        return notificationSentDate;
    }

    public void setNotificationSentDate(Timestamp notificationSentDate) {
        this.notificationSentDate = notificationSentDate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    @Override
    public String toString() {
        return "TransactionItem{" +
                "id=" + id +
                ", paysureRef='" + paysureRef + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", transactionRef='" + transactionRef + '\'' +
                ", merchantTransactionRef='" + merchantTransactionRef + '\'' +
                ", createdDate=" + createdDate +
                ", customerName='" + customerName + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", status='" + status + '\'' +
                ", processorId='" + processorId + '\'' +
                ", enabler='" + enabler + '\'' +
                ", narration='" + narration + '\'' +
                ", mandateId='" + merchantId + '\'' +
                ", statusSettle=" + statusSettle +
                ", amount=" + amount +
                ", totalAmount=" + totalAmount +
                ", feeAmount=" + feeAmount +
                '}';
    }
}
