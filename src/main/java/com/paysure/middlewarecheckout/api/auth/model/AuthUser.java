package com.paysure.middlewarecheckout.api.auth.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.sql.Timestamp;

public class AuthUser {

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
    private double fee;

    @Column(name = "max_fee")
    private double maxFeeAmount;

    @Column(name = "fee_bearer")
    private String feeBearer;

    @Column(name = "charge_card")
    private boolean chargeCard;
    @Column(name = "card_fee")
    private double cardFee;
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
}
