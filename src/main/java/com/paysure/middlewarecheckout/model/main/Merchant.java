package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "merchants")
public class Merchant implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "merchant_name", length = 64, nullable = false)
    private String name;

    @Column(name = "merchant_address", length = 128)
    private String address;
    @Column(name = "merchant_info", length = 128)
    private String about;

    @Column(name = "merchant_user_id")
    private long userId;

//    private int merchantTypeId;

    @Column(name = "test_public_key", length = 128)
    private String testPublicKey;
    @Column(name = "test_private_key", length = 128)
    private String testPrivateKey;
    @Column(name = "prod_public_key", length = 128)
    private String productionPublicKey;
    @Column(name = "prod_private_key", length = 128)
    private String productionPrivateKey;
    @Column(name = "key_reset_count")
    private int keyResetCount;
    @Column(name = "last_key_reset")
    private Timestamp lastKeyReset;

    @Column(name = "key_reset_by")
    private int ketResetBy;

    @Column(name = "charge_system_default")
    private boolean applyDefaultCharge;

    @Column(name = "fee_by_percentage")
    private boolean feeByPercentage;

    @Column(name = "fee")
    private BigDecimal fee;

    @Column(name = "max_fee")
    private double maxFeeAmount;

    @Column(name = "fee_bearer")
    private String feeBearer;

    @Column(name = "charge_card")
    private boolean chargeCard;
    @Column(name = "card_fee")
    private BigDecimal cardFee;
    @Column(name = "card_fee_bearer")
    private String cardFeeBearer;



    @Column(name = "prod_callback_url", length = 256)
    private String callBackUrl;
    @Column(name = "test_callback_url", length = 256)
    private String testCallBackUrl;

    @Column(name = "prod_webhook", length = 256)
    private String webHook;
    @Column(name = "test_webhook", length = 256)
    private String testWebHook;

    @Column(name = "is_merchant_confirmed")
    private boolean isMerchantConfirmed;

    @Column(name = "merchant_confirmed_by")
    private long merchantConfirmedBy;

    @Column(name = "is_merchant_live")
    private boolean isLive;

    @Column(name = "cac_reg_number")
    private String regBusinessNo;

////    private String FileRefNo;
//
//    @Column(name = "business_certificate", length = 16)
//    private String businessCertificate;
//
//    @Column(name = "cac_certificate", length = 16)
//    private String cacCertificate;
//
//    @Column(name = "is_cac_confirmed")
//    private boolean cacStatus;
//
//    @Column(name = "is_business_confirmed")
//    private boolean businessStatus;

    @Column(name = "merchant_kyc")
    private int kycLevel;
    @Column(name = "resolution_email", length = 64)
    private String resolutionMail;
    @Column(name = "merchant_logo", length = 16)
    private String logoUrl;

    @Column(name = "is_merchant_approved")
    private boolean isApproved;
    @Column(name = "merchant_approved_by")
    private int isApprovedBy;

    @Column(name = "is_deleted")
    private boolean isDeleted;
    @Column(name = "transaction_pin")
    private String pin;
    @Column(name = "receive_payment")
    private boolean receivePayment;
    @Column(name = "make_payment")
    private boolean canPayOut;


    @Column(name = "single_transfer_limit")
    private double singleTransfer;
    @Column(name = "daily_transfer_limit")
    private double dailyTransfer;
    @Column(name = "maximum_single_collection")
    private double maximumCollection;
    @Column(name = "created_date", nullable = false)
    private Timestamp createdDate;
    @Column(name = "updated_date")
    private Timestamp updatedDate;
    @Column(name = "created_by")
    private long createdBy;
    @Column(name = "updated_by")
    private long updatedBy;
//
    @Column(name = "api_app")
    private String  apiApp;


//    private String encKey;
//    private String encIv;
//    private String testEncKey;
//    private String testEncIv;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getTestPublicKey() {
        return testPublicKey;
    }

    public void setTestPublicKey(String testPublicKey) {
        this.testPublicKey = testPublicKey;
    }

    public String getTestPrivateKey() {
        return testPrivateKey;
    }

    public void setTestPrivateKey(String testPrivateKey) {
        this.testPrivateKey = testPrivateKey;
    }

    public String getProductionPublicKey() {
        return productionPublicKey;
    }

    public void setProductionPublicKey(String productionPublicKey) {
        this.productionPublicKey = productionPublicKey;
    }

    public String getProductionPrivateKey() {
        return productionPrivateKey;
    }

    public void setProductionPrivateKey(String productionPrivateKey) {
        this.productionPrivateKey = productionPrivateKey;
    }

    public int getKeyResetCount() {
        return keyResetCount;
    }

    public void setKeyResetCount(int keyResetCount) {
        this.keyResetCount = keyResetCount;
    }

    public Timestamp getLastKeyReset() {
        return lastKeyReset;
    }

    public void setLastKeyReset(Timestamp lastKeyReset) {
        this.lastKeyReset = lastKeyReset;
    }

    public int getKetResetBy() {
        return ketResetBy;
    }

    public void setKetResetBy(int ketResetBy) {
        this.ketResetBy = ketResetBy;
    }

    public boolean isApplyDefaultCharge() {
        return applyDefaultCharge;
    }

    public void setApplyDefaultCharge(boolean applyDefaultCharge) {
        this.applyDefaultCharge = applyDefaultCharge;
    }

    public boolean isFeeByPercentage() {
        return feeByPercentage;
    }

    public void setFeeByPercentage(boolean feeByPercentage) {
        this.feeByPercentage = feeByPercentage;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public double getMaxFeeAmount() {
        return maxFeeAmount;
    }

    public void setMaxFeeAmount(double maxFeeAmount) {
        this.maxFeeAmount = maxFeeAmount;
    }

    public String getFeeBearer() {
        return feeBearer;
    }

    public void setFeeBearer(String feeBearer) {
        this.feeBearer = feeBearer;
    }

    public boolean isChargeCard() {
        return chargeCard;
    }

    public void setChargeCard(boolean chargeCard) {
        this.chargeCard = chargeCard;
    }

    public BigDecimal getCardFee() {
        return cardFee;
    }

    public void setCardFee(BigDecimal cardFee) {
        this.cardFee = cardFee;
    }

    public String getCardFeeBearer() {
        return cardFeeBearer;
    }

    public void setCardFeeBearer(String cardFeeBearer) {
        this.cardFeeBearer = cardFeeBearer;
    }

    public String getCallBackUrl() {
        return callBackUrl;
    }

    public void setCallBackUrl(String callBackUrl) {
        this.callBackUrl = callBackUrl;
    }

    public String getTestCallBackUrl() {
        return testCallBackUrl;
    }

    public void setTestCallBackUrl(String testCallBackUrl) {
        this.testCallBackUrl = testCallBackUrl;
    }

    public String getWebHook() {
        return webHook;
    }

    public void setWebHook(String webHook) {
        this.webHook = webHook;
    }

    public String getTestWebHook() {
        return testWebHook;
    }

    public void setTestWebHook(String testWebHook) {
        this.testWebHook = testWebHook;
    }

    public boolean isMerchantConfirmed() {
        return isMerchantConfirmed;
    }

    public void setMerchantConfirmed(boolean merchantConfirmed) {
        isMerchantConfirmed = merchantConfirmed;
    }

    public long getMerchantConfirmedBy() {
        return merchantConfirmedBy;
    }

    public void setMerchantConfirmedBy(long merchantConfirmedBy) {
        this.merchantConfirmedBy = merchantConfirmedBy;
    }

    public boolean isLive() {
        return isLive;
    }

    public void setLive(boolean live) {
        isLive = live;
    }

    public String getRegBusinessNo() {
        return regBusinessNo;
    }

    public void setRegBusinessNo(String regBusinessNo) {
        this.regBusinessNo = regBusinessNo;
    }

//    public String getBusinessCertificate() {
//        return businessCertificate;
//    }
//
//    public void setBusinessCertificate(String businessCertificate) {
//        this.businessCertificate = businessCertificate;
//    }
//
//    public String getCacCertificate() {
//        return cacCertificate;
//    }
//
//    public void setCacCertificate(String cacCertificate) {
//        this.cacCertificate = cacCertificate;
//    }
//
//    public boolean isCacStatus() {
//        return cacStatus;
//    }
//
//    public void setCacStatus(boolean cacStatus) {
//        this.cacStatus = cacStatus;
//    }
//
//    public boolean isBusinessStatus() {
//        return businessStatus;
//    }
//
//    public void setBusinessStatus(boolean businessStatus) {
//        this.businessStatus = businessStatus;
//    }

    public int getKycLevel() {
        return kycLevel;
    }

    public void setKycLevel(int kycLevel) {
        this.kycLevel = kycLevel;
    }

    public String getResolutionMail() {
        return resolutionMail;
    }

    public void setResolutionMail(String resolutionMail) {
        this.resolutionMail = resolutionMail;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setApproved(boolean approved) {
        isApproved = approved;
    }

    public int getIsApprovedBy() {
        return isApprovedBy;
    }

    public void setIsApprovedBy(int isApprovedBy) {
        this.isApprovedBy = isApprovedBy;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

    public long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(long createdBy) {
        this.createdBy = createdBy;
    }

    public long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public boolean isReceivePayment() {
        return receivePayment;
    }

    public void setReceivePayment(boolean receivePayment) {
        this.receivePayment = receivePayment;
    }

    public boolean isCanPayOut() {
        return canPayOut;
    }

    public void setCanPayOut(boolean canPayOut) {
        this.canPayOut = canPayOut;
    }

    public double getSingleTransfer() {
        return singleTransfer;
    }

    public void setSingleTransfer(double singleTransfer) {
        this.singleTransfer = singleTransfer;
    }

    public double getDailyTransfer() {
        return dailyTransfer;
    }

    public void setDailyTransfer(double dailyTransfer) {
        this.dailyTransfer = dailyTransfer;
    }

    public double getMaximumCollection() {
        return maximumCollection;
    }

    public void setMaximumCollection(double maximumCollection) {
        this.maximumCollection = maximumCollection;
    }

    public String getApiApp() {
        return apiApp;
    }

    public void setApiApp(String apiApp) {
        this.apiApp = apiApp;
    }

    @Override
    public String toString() {
        return "Merchant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", about='" + about + '\'' +
                ", userId=" + userId +
                ", testPublicKey='" + testPublicKey + '\'' +
                ", testPrivateKey='" + testPrivateKey + '\'' +
                ", productionPublicKey='" + productionPublicKey + '\'' +
                ", productionPrivateKey='" + productionPrivateKey + '\'' +
                ", keyResetCount=" + keyResetCount +
                ", lastKeyReset=" + lastKeyReset +
                ", ketResetBy=" + ketResetBy +
                ", applyDefaultCharge=" + applyDefaultCharge +
                ", feeByPercentage=" + feeByPercentage +
                ", fee=" + fee +
                ", maxFeeAmount=" + maxFeeAmount +
                ", feeBearer='" + feeBearer + '\'' +
                ", chargeCard=" + chargeCard +
                ", cardFee=" + cardFee +
                ", cardFeeBearer='" + cardFeeBearer + '\'' +
                ", callBackUrl='" + callBackUrl + '\'' +
                ", testCallBackUrl='" + testCallBackUrl + '\'' +
                ", webHook='" + webHook + '\'' +
                ", testWebHook='" + testWebHook + '\'' +
                ", isMerchantConfirmed=" + isMerchantConfirmed +
                ", merchantConfirmedBy=" + merchantConfirmedBy +
                ", isLive=" + isLive +
                ", regBusinessNo='" + regBusinessNo + '\'' +
//                ", businessCertificate='" + businessCertificate + '\'' +
//                ", cacCertificate='" + cacCertificate + '\'' +
//                ", cacStatus=" + cacStatus +
//                ", businessStatus=" + businessStatus +
                ", kycLevel=" + kycLevel +
                ", resolutionMail='" + resolutionMail + '\'' +
                ", logoUrl='" + logoUrl + '\'' +
                ", isApproved=" + isApproved +
                ", isApprovedBy=" + isApprovedBy +
                ", isDeleted=" + isDeleted +
                ", pin='" + pin + '\'' +
                ", receivePayment=" + receivePayment +
                ", canPayOut=" + canPayOut +
                ", singleTransfer=" + singleTransfer +
                ", dailyTransfer=" + dailyTransfer +
                ", maximumCollection=" + maximumCollection +
                ", createdDate=" + createdDate +
                ", updatedDate=" + updatedDate +
                ", createdBy=" + createdBy +
                ", updatedBy=" + updatedBy +
                '}';
    }
}
