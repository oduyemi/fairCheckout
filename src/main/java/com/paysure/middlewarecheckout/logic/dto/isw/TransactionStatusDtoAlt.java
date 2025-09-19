package com.paysure.middlewarecheckout.logic.dto.isw;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionStatusDtoAlt {
    private double amount;
    private String cardNumber;
    private String merchantReference;
    private String paymentReference;
    private String retrievalReferenceNumber;
    private List<String> splitAccounts;
    private String transactionDate;
    private String responseCode;
    private String responseDescription;
    private String bankCode;
    private String remittanceAmount;


    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getMerchantReference() {
        return merchantReference;
    }

    public void setMerchantReference(String merchantReference) {
        this.merchantReference = merchantReference;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public String getRetrievalReferenceNumber() {
        return retrievalReferenceNumber;
    }

    public void setRetrievalReferenceNumber(String retrievalReferenceNumber) {
        this.retrievalReferenceNumber = retrievalReferenceNumber;
    }

    public List<String> getSplitAccounts() {
        return splitAccounts;
    }

    public void setSplitAccounts(List<String> splitAccounts) {
        this.splitAccounts = splitAccounts;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDescription() {
        return responseDescription;
    }

    public void setResponseDescription(String responseDescription) {
        this.responseDescription = responseDescription;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getRemittanceAmount() {
        return remittanceAmount;
    }

    public void setRemittanceAmount(String remittanceAmount) {
        this.remittanceAmount = remittanceAmount;
    }


    @Override
    public String toString() {
        return "TransactionStatusDto{" +
                "amount=" + amount +
                ", cardNumber='" + cardNumber + '\'' +
                ", merchantReference='" + merchantReference + '\'' +
                ", paymentReference='" + paymentReference + '\'' +
                ", retrievalReferenceNumber='" + retrievalReferenceNumber + '\'' +
                ", splitAccounts=" + splitAccounts +
                ", transactionDate='" + transactionDate + '\'' +
                ", responseCode='" + responseCode + '\'' +
                ", responseDescription='" + responseDescription + '\'' +
                ", bankCode='" + bankCode + '\'' +
                ", remittanceAmount='" + remittanceAmount + '\'' +
                '}';
    }
}
