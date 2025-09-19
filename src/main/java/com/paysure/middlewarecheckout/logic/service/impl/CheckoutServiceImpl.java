package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.paysure.middlewarecheckout.logic.dto.AltCardPaymentNotification;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.isw.*;
import com.paysure.middlewarecheckout.logic.dto.notification.NewTransaction;
import com.paysure.middlewarecheckout.logic.dto.notification.TransactionItems;
import com.paysure.middlewarecheckout.logic.service.CheckoutService;
import com.paysure.middlewarecheckout.model.main.IswTransferPayment;
import com.paysure.middlewarecheckout.model.main.TransactionCallback;
import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;
import com.paysure.middlewarecheckout.repository.ids.TokenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import net.bytebuddy.utility.RandomString;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.json.JSONObject;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import javax.crypto.Cipher;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.SocketException;
import java.security.*;
import java.security.spec.RSAPublicKeySpec;
import java.util.*;

import static com.paysure.middlewarecheckout.logic.common.Helper.*;

public class CheckoutServiceImpl implements CheckoutService {
    private final String authDataVersion = "1";
    private final String modulus = "9c7b3ba621a26c4b02f48cfc07ef6ee0aed8e12b4bd11c5cc0abf80d5206be69e1891e60fc88e2d565e2fabe4d0cf630e318a6c721c3ded718d0c530cdf050387ad0a30a336899bbda877d0ec7c7c3ffe693988bfae0ffbab71b25468c7814924f022cb5fda36e0d2c30a7161fa1c6fb5fbd7d05adbef7e68d48f8b6c5f511827c4b1c5ed15b6f20555affc4d0857ef7ab2b5c18ba22bea5d3a79bd1834badb5878d8c7a4b19da20c1f62340b1f7fbf01d2f2e97c9714a9df376ac0ea58072b2b77aeb7872b54a89667519de44d0fc73540beeaec4cb778a45eebfbefe2d817a8a8319b2bc6d9fa714f5289ec7c0dbc43496d71cf2a642cb679b0fc4072fd2cf";
    private final String publicExponent = "010001";

    private final String merchantCode;
    private final String payableCode;

//    private final String baseUrl = "https://qa.interswitchng.com/api/v3";//tes
//    private final String merchantCode = "MX112885";//tes
//    private final String authBaseUrl = "https://apps.qa.interswitchng.com";//tes
//    private final String confirmUrl = "https://qa.interswitchng.com/collections/api/v1/gettransaction.json";//tes


//    Live
//    private final String baseUrl = "https://api.interswitchng.com";
//    private final String merchantCode = "MX78658";
//    private final String authBaseUrl = "https://passport.interswitchng.com";
//    private final String confirmUrl = "https://webpay.interswitchng.com/collections/api/v1/gettransaction.json";


    private final String baseUrl;
    private  final String baseUrlPre;
    private final String authBaseUrl;
    private final String confirmUrl;
    private String access_token;
    private final String requestEnv;
    private String threeDPreAuth;
    private String threeDCallBack;
    private String iswCustomerId = "project@fairsurepayment.com.ng";

    private final TransactionRepository transactionRepository;
    private final  TransactionRequestRepository transactionRequestRepository;


    public CheckoutServiceImpl(TransactionRepository transactionRepository, String environment, TokenRepository tokenRepository, TransactionRequestRepository transactionRequestRepository) throws Exception {
        this.transactionRepository = transactionRepository;
        this.requestEnv = environment;
        this.transactionRequestRepository = transactionRequestRepository;

        System.out.println("init evn"+requestEnv);

        if (Objects.equals(environment, "live")){
            baseUrlPre = "https://api.interswitchng.com";
            baseUrl = baseUrlPre + "/api/v3";
            authBaseUrl = "https://passport.interswitchng.com";

            confirmUrl = "https://webpay.interswitchng.com/collections/api/v1/gettransaction.json";
            threeDPreAuth = "https://webpay.interswitchng.com/collections/api/v1/pay/cardinalCallBack";
            merchantCode = "MX102960";
            payableCode = "Default_Payable_MX102960";

            threeDCallBack = "https://checkout.fairsurepayment.com.ng:8091/api/fairsure/card-status";


////            var toksLive = tokenRepository.findById(1);
//            var toksLive = tokenRepository.findByEnv(this.requestEnv);
//            if (toksLive.isPresent() ) {
//                var tokenItem  = toksLive.get();
//                if(tokenItem.getExpires_in() < DateTime().getTime() - tokenItem.getGeneratedAt()){
//                    System.out.println("now: "+ DateTime().getTime());
//                    System.out.println("exp: "+ tokenItem.getExpires_in());
//                    System.out.println("gen: "+ tokenItem.getGeneratedAt());
//                    System.out.println("diff_now_gen: "+ String.valueOf(DateTime().getTime() - tokenItem.getGeneratedAt()));
//
//                    this.access_token = tokenItem.getAccess_token();
//
//                } else {
//                    var goken = GetToken();
//                    tokenItem.setEnv(this.requestEnv);
//                    tokenItem.setAccess_token(goken.getAccess_token());
//                    tokenItem.setExpires_in(goken.getExpires_in());
//                    tokenRepository.save(tokenItem);
//                }
//            } else {
//                var goken = GetToken();
////                tokenRepository.save(new Token(GetToken().getExpires_in(), goken.getAccess_token(), "ISW", this.requestEnv));
//
//                ObjectMapper mapper = new ObjectMapper();
//                writeToken(mapper.writeValueAsString(goken), this.requestEnv+".txt");
//            }

            retriveEnvToken("/var/checkout.service/"+this.requestEnv);
        } else {
            baseUrlPre = "https://qa.interswitchng.com";//tes
            baseUrl = baseUrlPre +"/api/v3";//tes
            authBaseUrl = "https://apps.qa.interswitchng.com";//tes
            confirmUrl = "https://qa.interswitchng.com/collections/api/v1/gettransaction.json";//tes
            threeDPreAuth = "https://qa.interswitchng.com/collections/api/v1/pay/cardinalCallBack";
            merchantCode = "MX159241";//tes
            payableCode = "Default_Payable_MX159241";

            threeDCallBack = "https://checkout.fairsurepayment.com.ng:8091/api/fairsure/test-card-status";


////            var toksTest = tokenRepository.findById(2);
//            var toksTest = tokenRepository.findByEnv(this.requestEnv);
//            if (toksTest.isPresent() ) {
//                var tokenItem  = toksTest.get();
//                System.out.println("Found: "+ tokenItem.toString());
//                if(tokenItem.getExpires_in() < DateTime().getTime() - tokenItem.getGeneratedAt()){
//                    System.out.println("now: "+ DateTime().getTime());
//                    System.out.println("exp: "+ tokenItem.getExpires_in());
//                    System.out.println("gen: "+ tokenItem.getGeneratedAt());
//                    System.out.println("diff_now_gen: "+ String.valueOf(DateTime().getTime() - tokenItem.getGeneratedAt()));
//
//                    this.access_token = tokenItem.getAccess_token();
//                } else {
//                    var goken = GetToken();
//                    tokenItem.setEnv(this.requestEnv);
//                    tokenItem.setAccess_token(goken.getAccess_token());
//                    tokenItem.setExpires_in(goken.getExpires_in());
//                    tokenRepository.save(tokenItem);
//                }
//            } else {
//                var goken = GetToken();
//                tokenRepository.save(new Token(GetToken().getExpires_in(), goken.getAccess_token(), "ISW", this.requestEnv));
//            }
            retriveEnvToken("/var/checkout.service/"+this.requestEnv);
        }


//        retriveEnvToken(this.requestEnv);

    }


    @Override
    public Object NewCardPayment(AltCardPaymentNotification cardPay, MerchantVerResponse mer, FIRepository fiRepository,
                                 MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception {
        try {

            var transactionStatus = GetTransactionStatus(cardPay.getFairsureRef(), cardPay.getTotalAmount());
            if(!Objects.equals(transactionStatus.getResponseCode(), "00") || transactionStatus.getAmount()/100 != cardPay.getTotalAmount().doubleValue()){
                throw new Exception("Error verifying transaction");
            }

            System.out.println(String.valueOf(cardPay.getMeta()));
            TransactionItem ti = new TransactionItem();
            ti.setAmount(cardPay.getAmountPaid());
//            ti.setTotalAmount(cardPay.getTotalAmount());
            ti.setTotalAmount(cardPay.getAmountPaid());
            ti.setStatus("SUCCESS");
            ti.setCustomerEmail(cardPay.getCustomerEmail());
            ti.setCustomerPhone(cardPay.getCustomerPhone());
            ti.setCustomerName(cardPay.getCustomerName());
            ti.setNarration(cardPay.getNarration());
//            ti.setMerchantId(cardPay.getKey());
            ti.setMerchantId(mer.getId());
            ti.setMerchantTransactionRef(cardPay.getMerchantTransactionRef());
            ti.setTransactionId(cardPay.getTransactionId());
            ti.setTransactionRef(cardPay.getTransactionRef());
            ti.setPaysureRef(cardPay.getFairsureRef());
            ti.setEnabler(cardPay.getEnabler());
            ti.setProcessorId(cardPay.getProcessorId());
            ti.setStatusSettle(false);
            ti.setCreatedDate(DateTime());
            ti.setChannel("Card");
            ti.setTransactionDate(transactionStatus.getTransactionDate());
            ti.setSourceBank(getFinInstName(transactionStatus.getBankCode(), fiRepository));

//            transactionRepository.save(ti);

            var pendingItem = transactionRequestRepository.findByTransactionRef(cardPay.getFairsureRef()).orElse(null);
            if (pendingItem != null) {
                pendingItem.setCompleted(true);
                pendingItem.setUpdatedDate(DateTime());
                pendingItem.setSuccessful(Objects.equals(transactionStatus.getResponseCode(), "00"));
                transactionRequestRepository.save(pendingItem);
            }



            BigDecimal confirmedAmount = cardPay.getTotalAmount();

//
//                    if (mer.isApplyDefaultCharge())
//                    {
//                        var defaultPercentFee = (5 / 100) * confirmedAmount;
//                        iswTransactionItem.Fee = _notificationSettings.IsDefaultFeePercent ? defaultPercentFee <= mer.MaxFeeAmount ? defaultPercentFee : mer.MaxFeeAmount : decimal.Parse(_notificationSettings.DefaultFee);
//                        iswTransactionItem.FeeBearer = mer.FeeBearer;
//                        iswTransactionItem.CardProcessingFee = decimal.Parse(_notificationSettings.DefaultCardFee);
//                        iswTransactionItem.CardProcessingFeeBearer = mer.CardFeeBearer;
//                    }
//                    else
//                    {
            var percentFee = ((mer.getCharge().divide(new BigDecimal(100), 2)).multiply( confirmedAmount));//
//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <= mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
            ti.setFeeAmount(mer.isApplyChargeByPercent() ? BigDecimal.valueOf(Math.min(percentFee.doubleValue(), mer.getMaxCharge())) : mer.getCharge());
            ti.setFeeBearer(mer.getFeeBearer());
            ti.setCardFeeAmount(mer.getCardCharge());
            ti.setCardFeeBearer(mer.getCardFeeBearer());
//                    }
            ti.setAmount(confirmedAmount.subtract((ti.getFeeAmount().add(ti.getCardFeeAmount()))));


            transactionRepository.save(ti);
            var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, mer, null);
            cerditMer.CreditMerchant(ti);

            //Emailer
            List<TransactionItems> itemList = new LinkedList<>();
            itemList.add(new TransactionItems("Amount Paid", "NGN"+ti.getAmount()));
            itemList.add(new TransactionItems("Fee", "NGN"+ti.getFeeAmount()));
            itemList.add(new TransactionItems("Card Charge", "NGN"+ti.getCardFeeAmount()));
            itemList.add(new TransactionItems("Channel", "Card"));
            itemList.add(new TransactionItems("Reference", ti.getPaysureRef()));

            if (!cardPay.getCustomerEmail().equals("AirtimeTopup@fairsurepayment.com.ng")){
                SendEmail(new NewTransaction(cardPay.getCustomerEmail(), "", "Your payment was successfully processed and received by "+mer.getName(),
                        mer.getName(), ti.getTransactionDate(), String.valueOf(ti.getTotalAmount()), "report@fairsurepayment.com.ng",
                        "https://fairsurepayment.com.ng/wp-content/uploads/2023/09/new-fairsure3-2.jpg", itemList ), "Mail/InTransaction");
            }

            return ti;
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object NewCardPaymentReq(NewCardPayBlock cardPayReq, MerchantVerResponse mer, TransactionCallbackRepository callbackRepository) throws Exception {
        try{

            var checkMerRefree = transactionRequestRepository.findByMerchantTransactionRef(cardPayReq.getTransactionRef());
            if(checkMerRefree.isPresent()){
                throw new Exception("Duplicate transaction reference");
            }
            String authToken = null;
            var newIswReq = new NewIswCardPay();
            newIswReq.setAmount(cardPayReq.getAmount());
            newIswReq.setTransactionRef(cardPayReq.getTransactionRef());
            newIswReq.setCurrency(cardPayReq.getCurrency());
            newIswReq.setCustomerId(cardPayReq.getCustomerId());
            newIswReq.setAuthData(reverseCardDataBlockGetAuth(cardPayReq.getData()));
//            newIswReq.setCallbackUrl(cardPayReq.getCallBackUrl());
            newIswReq.setCallbackUrl(threeDCallBack);
            newIswReq.setCustomerId(iswCustomerId);

            if (cardPayReq.getDeviceInformation() != null){
                cardPayReq.getDeviceInformation().setDeviceChannel("Browser");
                newIswReq.setDeviceInformation(cardPayReq.getDeviceInformation());
            }


            var refGen = new RandomString(15).nextString().toUpperCase();
//            var checkRefree = transactionRequestRepository.findByTransactionRefOrMerchantTransactionRef(cardPayReq.getTransactionRef(), cardPayReq.getTransactionRef());
            var checkRefree = transactionRequestRepository.findByTransactionRef(cardPayReq.getTransactionRef());
            if(checkRefree.isEmpty()) {
                transactionRequestRepository.save(new TransactionRequest(refGen, cardPayReq.getTransactionRef(), BigDecimal.valueOf(Double.parseDouble(cardPayReq.getAmount())), mer.getId()));
            }
                RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setContentType(MediaType.valueOf(MediaType.APPLICATION_JSON_VALUE));
            try {
//                authToken = GetToken();
                headers.setBearerAuth(this.access_token);
            } catch (Exception e){
                throw new Exception("Error generating token");
            }



            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(newIswReq);

            System.out.println(headers);

            HttpEntity<String> request =
                    new HttpEntity<String>(reqJson, headers);


            System.out.println(request);
            System.out.println("purchase evn"+requestEnv);

            var response = restTemplate.postForEntity(baseUrl + "/purchases", request, String.class);

            System.out.println(response.getBody().toString());

            var responseJson = new JSONObject(response.getBody().toString());

            System.out.println("----ISW Res----");
            System.out.println(responseJson);

//            System.out.println(responseJson.getString("responseCode"));
//            System.out.println(responseJson.getString("MD"));
//            System.out.println(responseJson.getString("eciFlag"));
//            System.out.println(cardPayReq.getCallBackUrl());

            if (responseJson.has("responseCode") && Objects.equals(responseJson.getString("responseCode"), "S0")){
                callbackRepository.save(new TransactionCallback(responseJson.getLong("MD"), cardPayReq.getTransactionRef(),
                        cardPayReq.getCallBackUrl(), responseJson.getString("eciFlag")));
            }

            System.out.println(response.getHeaders());

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response.getBody(), Object.class);

        } catch (SocketException es){
            System.out.println("Errr" + es.getMessage());
            es.printStackTrace();
            System.out.println("Errr" + es.getCause().getMessage());
            System.out.println("Errr" + es.getCause().getLocalizedMessage());
//            System.out.println("Errr" + es.getCause().getCause().getMessage());
            System.out.println("Errr" + es.getCause().toString());
            throw new Exception(es);
        } catch (HttpServerErrorException | HttpClientErrorException ex){
            System.out.println("Errr" + ex.getMessage());
            ex.printStackTrace();
            System.out.println("Errr" + ex.getResponseBodyAsString());
//            System.out.println("Errr" + ex.getMostSpecificCause().getMessage());
            System.out.println("Errr" + ex.getStatusText());
            System.out.println("Errr" + ex.getRawStatusCode());
            throw new Exception(ex.getResponseBodyAsString());
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e);
        }
    }

    @Override
    public Object NewCardPaymentOtp(CompleteTransaction cardPayOtp, MerchantVerResponse mer, FIRepository fiRepository,
                                    MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository, TransactionCallbackRepository callbackRepository) throws Exception {
        try{

            var pendingItem = transactionRequestRepository.findByTransactionRef(cardPayOtp.getTransactionId()).orElse(null);
            var callBackEntry = callbackRepository.findByMd(Long.valueOf(cardPayOtp.getPaymentId())).orElse(null);
            if(callBackEntry != null && pendingItem == null){
                pendingItem = transactionRequestRepository.findByTransactionRef(callBackEntry.getRequestId()).orElse(null);
            }
            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = "";

            if (cardPayOtp.getOtp() == null || cardPayOtp.getOtp().isBlank() || cardPayOtp.getOtp().trim().isEmpty()) {
                var newIswReq = new IswAuthTrans();

                newIswReq.setPaymentId(cardPayOtp.getPaymentId());
                newIswReq.setTransactionId(cardPayOtp.getTransactionId());
                newIswReq.setEciFlag(cardPayOtp.getEciFlag());

                reqJson = ow.writeValueAsString(newIswReq);
            } else{


                var newIswReq = new IswOtpAuth();

                newIswReq.setPaymentId(cardPayOtp.getPaymentId());
                newIswReq.setTransactionId(cardPayOtp.getTransactionId());
                newIswReq.setEciFlag(cardPayOtp.getEciFlag());
                newIswReq.setOtp(cardPayOtp.getOtp());

                reqJson = ow.writeValueAsString(newIswReq);
            }



            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(this.access_token);
            } catch (Exception e){
                throw new Exception("Error generating token");
            }


            System.out.println(reqJson);

            HttpEntity<String> request =
                    new HttpEntity<String>(reqJson, headers);
            System.out.println(request);
            System.out.println("otp evn"+requestEnv);

            var itemRef = pendingItem == null ? "" : pendingItem.getMerchantTransactionRef();
            var callBackUrl = callBackEntry == null ? "" : callBackEntry.getCallBack();

//            ResponseEntity<IswAuthTransResponse> authOtpRes =  restTemplate.postForEntity(this.baseUrl + "/purchases/otps/auths", request, IswAuthTransResponse.class);
            try{
                ResponseEntity<IswAuthTransResponse> authOtpRes =  restTemplate.postForEntity(this.baseUrl + "/purchases/otps/auths", request, IswAuthTransResponse.class);


                var authOtpResBody = authOtpRes.getBody();
                var retPayRef = "";

                if (authOtpResBody != null && (Objects.equals(authOtpRes.getBody().getResponseCode(), "00") || Objects.equals(authOtpRes.getBody().getResponseCode(), "09") ||
                        Objects.equals(authOtpRes.getBody().getResponseCode(), "10") || Objects.equals(authOtpRes.getBody().getResponseCode(), "11")))
                {
//                var mer = await userRepository.GetById(int.Parse(User.FindFirst(ClaimTypes.Name)?.Value));
                    try
                    {
//                    var notificationData = new TransactioNotificationDto();
//                    notificationData.TransactionRef = authOtpRes.transactionRef;
//                    notificationData.AmountPaid = authOtpRes.amount;
//                    notificationData.Narration = "API";
//                    notificationData.CustomerName = request.CustomerName;
//                    notificationData.CustomerPhone = request.CustomerPhone;
//                    notificationData.CustomerEmail = request.CustomerEmail;
//                    notificationData.Enabler = "ISW";
//                    notificationData.Key = (_apiConfig.Env == "PROD" || _apiConfig.Env == "LIVE" || _apiConfig.Env == "PRODUCTION") ? mer.ProductionPublicKey : mer.TestPublicKey;
//                    notificationData.CustomerIpAddress = "127.0.0.1";
//                    notificationData.MerchantTransactionRef = request.transactionId;
//                    notificationData.TransactionId = request.paymentId;
//                    notificationData.Itor = notificationData.MerchantTransactionRef;
//
//                    await ServiceUtility.ExternalRequestObjectPost(_apiConfig.LocalNotification, JsonConvert.SerializeObject(notificationData), false, "", null, false);

                        var transactionStatus = GetTransactionStatus(authOtpResBody.getTransactionRef(), authOtpResBody.getAmount());
                        if(!Objects.equals(transactionStatus.getResponseCode(), "00") || transactionStatus.getAmount()/100 != authOtpResBody.getAmount().doubleValue()){
                            throw new Exception("Error verifying transaction");
                        }
                        var refSplit = authOtpResBody.getTransactionIdentifier().split("\\|");
                        var payRef = "FSP|"+refSplit[refSplit.length - 2]+"|"+refSplit[refSplit.length -1];
                        retPayRef = payRef;

                        BigDecimal confirmedAmount = authOtpResBody.getAmount();
                        TransactionItem ti = new TransactionItem();
                        ti.setTotalAmount(authOtpResBody.getAmount());
                        ti.setStatus("SUCCESS");
                        ti.setCustomerEmail(cardPayOtp.getCustomerEmail());
                        ti.setCustomerPhone(cardPayOtp.getCustomerPhone());
                        ti.setCustomerName(cardPayOtp.getCustomerName());
//                    ti.setNarration(cardPayOtp.getPaymentDesc());
                        ti.setNarration("API");
                        ti.setMerchantId(mer.getId());/// capture merchant id here
                        ti.setMerchantTransactionRef(pendingItem.getMerchantTransactionRef());
                        ti.setTransactionId(transactionStatus.getRetrievalReferenceNumber());//
                        ti.setTransactionRef(authOtpResBody.getTransactionRef());
                        ti.setPaysureRef(payRef);
//                    ti.setProcessorId(authOtpResBody.getTransactionIdentifier());
                        ti.setProcessorId(authOtpResBody.getTransactionIdentifier());//RetrievalReferenceNumber
                        ti.setStatusSettle(false);
                        ti.setCreatedDate(DateTime());
                        ti.setEnabler("ISW");
                        ti.setChannel("Card");
                        ti.setTransactionDate(transactionStatus.getTransactionDate());
                        ti.setSourceBank(getFinInstName(transactionStatus.getBankCode(), fiRepository));



//
//                    if (mer.isApplyDefaultCharge())
//                    {
//                        var defaultPercentFee = (5 / 100) * confirmedAmount;
//                        iswTransactionItem.Fee = _notificationSettings.IsDefaultFeePercent ? defaultPercentFee <= mer.MaxFeeAmount ? defaultPercentFee : mer.MaxFeeAmount : decimal.Parse(_notificationSettings.DefaultFee);
//                        iswTransactionItem.FeeBearer = mer.FeeBearer;
//                        iswTransactionItem.CardProcessingFee = decimal.Parse(_notificationSettings.DefaultCardFee);
//                        iswTransactionItem.CardProcessingFeeBearer = mer.CardFeeBearer;
//                    }
//                    else
//                    {
                        BigDecimal percentFee = BigDecimal.valueOf(0);
                        try {
                            System.out.println("Confimred amount: "+ confirmedAmount);
//                            var maxCharge = mer.getMaxCharge() == null ? percentFee : mer.getMaxCharge();
                            var merCharge = mer.getCharge() == null ? percentFee : mer.getCharge();
                            var merCardCharge = mer.getCardCharge() == null ? percentFee : mer.getCardCharge();
                            System.out.println("Mer charge: "+ merCharge);
                            percentFee = ((merCharge.divide(new BigDecimal(100), 2)).multiply( confirmedAmount));//


//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <= mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
                            ti.setFeeAmount(mer.isApplyChargeByPercent() ? BigDecimal.valueOf(Math.min(percentFee.doubleValue(), mer.getMaxCharge())) : merCharge);
                            ti.setFeeBearer(mer.getFeeBearer());
                            ti.setCardFeeAmount(merCardCharge);
                            ti.setCardFeeBearer(mer.getCardFeeBearer());
                            ti.setAmount(confirmedAmount.subtract((ti.getFeeAmount().add(ti.getCardFeeAmount()))));
                        } catch (Exception e){
                            e.printStackTrace();
                            System.out.println(e.getMessage());
                        }
//                    }





                        if (pendingItem != null) {
                            pendingItem.setCompleted(true);
                            pendingItem.setUpdatedDate(DateTime());
                            pendingItem.setSuccessful(Objects.equals(transactionStatus.getResponseCode(), "00"));
                            transactionRequestRepository.save(pendingItem);

                            ti.setMerchantTransactionRef(pendingItem.getMerchantTransactionRef());
                        }

                        transactionRepository.save(ti);
                        var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, mer, null);
                        cerditMer.CreditMerchant(ti);



                        //Emailer
                        List<TransactionItems> itemList = new LinkedList<>();
                        itemList.add(new TransactionItems("Amount Paid", "NGN"+ti.getAmount()));
                        itemList.add(new TransactionItems("Fee", "NGN"+ti.getFeeAmount()));
                        itemList.add(new TransactionItems("Card Charge", "NGN"+ti.getCardFeeAmount()));
                        itemList.add(new TransactionItems("Channel", "Card"));
                        itemList.add(new TransactionItems("Reference", ti.getPaysureRef()));

                        if (!cardPayOtp.getCustomerEmail().equals("AirtimeTopup@fairsurepayment.com.ng")){
                            SendEmail(new NewTransaction(cardPayOtp.getCustomerEmail(), "", "Your payment was successfuly processed and received by "+mer.getName(),
                                    mer.getName(), ti.getTransactionDate(), String.valueOf(ti.getTotalAmount()), "report@fairsurepayment.com.ng",
                                    "https://fairsurepayment.com.ng/wp-content/uploads/2023/09/new-fairsure3-2.jpg", itemList ), "Mail/InTransaction");
                        }

                    }
                    catch (Exception e)
                    {
                        e.printStackTrace();
                        System.out.println(e.getMessage());

                        //throw;
                    }

                }

//            return authOtpResBody;
                return new CompleteTransRes(retPayRef, itemRef, authOtpResBody.getMessage(), authOtpResBody.getAmount(), callBackUrl);
            } catch (HttpServerErrorException | HttpClientErrorException ex){
                System.out.println("ErrrAlt" + ex.getMessage());

                JSONObject failedBody = new JSONObject(ex.getResponseBodyAsString());
                System.out.println(failedBody);
                System.out.println(failedBody.getJSONArray("errors").getJSONObject(0).get("code"));

                if(failedBody.has("errors") && failedBody.getJSONArray("errors").getJSONObject(0).get("code").equals("09")) {
                    var retAmnt = pendingItem == null ? new BigDecimal(0) : pendingItem.getAmount();
                    return new CompleteTransRes(failedBody.getJSONArray("errors").getJSONObject(0).get("code").toString(), itemRef, failedBody.getJSONArray("errors").getJSONObject(0).get("message").toString(), retAmnt, callBackUrl);
                }
                throw new Exception(ex.getResponseBodyAsString());
            }
        } catch (SocketException es){
            System.out.println("Errr" + es.getMessage());
            es.printStackTrace();
            System.out.println("Errr" + es.getCause().getMessage());
            System.out.println("Errr" + es.getCause().getLocalizedMessage());
//            System.out.println("Errr" + es.getCause().getCause().getMessage());
            System.out.println("Errr" + es.getCause().toString());
            throw new Exception(es.getMessage());
        } catch (HttpServerErrorException | HttpClientErrorException ex){
            System.out.println("Errr" + ex.getMessage());
            ex.printStackTrace();
            System.out.println("Errr" + ex.getResponseBodyAsString());
//            System.out.println("Errr" + ex.getMostSpecificCause().getMessage());
            System.out.println("Errr" + ex.getStatusText());
            System.out.println("Errr" + ex.getRawStatusCode());
            throw new Exception(ex.getResponseBodyAsString());
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

//    @Override
//    public String NewCardPaymentEnc(CardParams cardParams, MerchantVerResponse merchant) throws InvalidAlgorithmParameterException, NoSuchPaddingException, IllegalBlockSizeException, UnsupportedEncodingException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException {
//        return encrypt(cardParams.getPan()+"@!###!@"+cardParams.getPin()+"@!###!@"+cardParams.getExpiryDate()+"@!###!@"+cardParams.getCvv());
//    }

    @Override
    public Object NewCardPaymentResendOtp(IswResendOtp cardPayOtp, MerchantVerResponse merchant) {
        return null;
    }

    @Override
    public Object VerifyTransaction(String transRef, BigDecimal amount) throws Exception {

        var transactionStatus = GetTransactionStatus(transRef, amount);
//        var refSplit = transactionStatus.getPaymentReference().replace(merchantCode, "PAYSURE");
        var refSplit = transactionStatus.getPaymentReference().split("\\|");
        var payRef = "FSP"+refSplit[refSplit.length - 2]+"|"+refSplit[refSplit.length -1];
        transactionStatus.setCardNumber(null);
//        transactionStatus.setMerchantReference(null);
        transactionStatus.setSplitAccounts(null);
        transactionStatus.setPaymentReference(payRef);
        transactionStatus.setAmount(transactionStatus.getAmount()/100);

//        transactionStatus.CardNumber = null;
////        transactionStatus.setMerchantReference(null);
//        transactionStatus.SplitAccounts = null;
////        transactionStatus.setPaymentReference(transactionStatus.getPaymentReference().replace(merchantCode, "PAYSURE"));
        ///

        return transactionStatus;
    }

    @Override
    public void SetTransactionCallBack(TransactionCallbackRepository callbackRepository, Long md, String eciFlag, String callBackUrl, String transactionRef) {
        callbackRepository.save(new TransactionCallback(md, transactionRef, callBackUrl, eciFlag));
    }

    @Override
    public TransactionCallback GetTransactionCallBack(TransactionCallbackRepository callbackRepository, Long md, String transactionId) throws Exception {
        try{
            System.out.println(md);

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
            formData.add("TransactionId", transactionId);
            formData.add("MD", md.toString());

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);

            System.out.println(request);
            System.out.println(threeDPreAuth);

            ResponseEntity<String> res = restTemplate.postForEntity(threeDPreAuth, request, String.class);
            System.out.println(res);
            return callbackRepository.findByMd(md).orElseThrow();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("Error");
        }
    }

    @Override
    public TransferResponse PayWithTransfer(TransferRequest req, IswTransferRepository iswTransferRepository, long merchantId) throws Exception {

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setContentType(MediaType.valueOf(MediaType.APPLICATION_JSON_VALUE));
        try {
//                authToken = GetToken();
            headers.setBearerAuth(this.access_token);
        } catch (Exception e){
            throw new Exception("Error generating token");
        }
        var refGen = new RandomString(15).nextString().toUpperCase();

        IswTransferPayment tPay = new IswTransferPayment(req.getRequestId(), req.getAmount(), req.getAccountName(), refGen, DateTime(), merchantId);
        iswTransferRepository.save(tPay);


        ExtTransferRequest transferRequest = new ExtTransferRequest();
        transferRequest.setAccountName(req.getAccountName());
        transferRequest.setAmount(req.getAmount());
        transferRequest.setTransactionReference(refGen);
        transferRequest.setCurrencyCode("NGN");
        transferRequest.setMerchantCode(merchantCode);
        transferRequest.setPayableCode(payableCode);

        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String reqJson = ow.writeValueAsString(transferRequest);

        System.out.println(headers);

        HttpEntity<String> request =
                new HttpEntity<String>(reqJson, headers);


        System.out.println(request);
        System.out.println("purchase evn"+requestEnv);

        System.out.println(baseUrlPre + "/paymentgateway/api/v1/virtualaccounts/transaction");

        var response = restTemplate.postForEntity(baseUrlPre + "/paymentgateway/api/v1/virtualaccounts/transaction", request, String.class);

        System.out.println(response.getBody().toString());

        var responseJson = new JSONObject(response.getBody().toString());

        System.out.println("----ISW Res----");
        System.out.println(responseJson);


        System.out.println(response.getHeaders());

        ObjectMapper mapper = new ObjectMapper();

        TransferResponse transferResponse =  mapper.readValue(response.getBody(), TransferResponse.class);
        tPay.setAccountNumber(transferResponse.getAccountNumber());
        tPay.setBank(transferResponse.getBankName());
        tPay.setUpdatedDate(DateTime());

        transferResponse.setResponseCode(null);
        return transferResponse;
    }

    @Override
    public TransferVerResponse VerifyTransfer(String req, IswTransferRepository iswTransferRepository, MerchantVerResponse mer, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception {

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setContentType(MediaType.valueOf(MediaType.APPLICATION_JSON_VALUE));
        try {
//                authToken = GetToken();
            headers.setBearerAuth(this.access_token);
        } catch (Exception e){
            throw new Exception("Error generating token");
        }

        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();

        System.out.println(headers);

        HttpEntity<String> request =
                new HttpEntity<String>(null, headers);


        System.out.println(request);
        System.out.println("purchase evn"+requestEnv);

        System.out.println(baseUrlPre + "/paymentgateway/api/v1/virtualaccounts/transaction?merchantCode=MX6072&transactionReference="+req);


        ResponseEntity <java.lang.String> response = null;

        try {
            response = restTemplate.exchange(baseUrlPre + "/paymentgateway/api/v1/virtualaccounts/transaction?merchantCode=MX6072&transactionReference=" + req, HttpMethod.GET, request, String.class);
        } catch (HttpClientErrorException ex){
            if(ex.getStatusCode().equals(HttpStatus.NOT_FOUND)) throw new Exception("Transaction not found for merchant");
            if(ex.getStatusCode().equals(HttpStatus.BAD_REQUEST)) throw new Exception("Error processing request");
        }

        System.out.println(response.getBody().toString());

        var responseJson = new JSONObject(response.getBody().toString());

        System.out.println("----ISW Res----");
        System.out.println(responseJson);


        System.out.println(response.getHeaders());

        ObjectMapper mapper = new ObjectMapper();
        TransferVerResponse transferResponse =  mapper.readValue(response.getBody(), TransferVerResponse.class);

        if (transferResponse.getResponseCode().equals("00"))
        {
            var payRef = new RandomString(15).nextString().toUpperCase();

            IswTransferPayment tPay = iswTransferRepository.findByTransactionReference(transferResponse.getTransactionReference());
            tPay.setPaymentReference(transferResponse.getChannelTransactionReference());
            tPay.setCustomerName(transferResponse.getCustomerName());
            tPay.setAccountStatus("PAID");
            tPay.setUpdatedDate(DateTime());

            iswTransferRepository.save(tPay);


            BigDecimal confirmedAmount = transferResponse.getAmount();
            TransactionItem ti = new TransactionItem();
            ti.setTotalAmount(transferResponse.getRemittanceAmount());
            ti.setStatus("SUCCESS");
            ti.setCustomerEmail(null);
            ti.setCustomerPhone(null);
            ti.setCustomerName(transferResponse.getCustomerName());
//                    ti.setNarration(cardPayOtp.getPaymentDesc());
            ti.setNarration("API");
            ti.setMerchantId(tPay.getMerchantId());/// capture merchant id here
            ti.setMerchantTransactionRef(tPay.getRequestId());
            ti.setTransactionId(transferResponse.getChannelTransactionReference());//
            ti.setTransactionRef(tPay.getTransactionReference());
            ti.setPaysureRef(payRef);
//                    ti.setProcessorId(authOtpResBody.getTransactionIdentifier());
            ti.setProcessorId(transferResponse.getChannelTransactionReference());//RetrievalReferenceNumber
            ti.setStatusSettle(false);
            ti.setCreatedDate(DateTime());
            ti.setEnabler("ISW");
            ti.setChannel("Card");
            ti.setTransactionDate(String.valueOf(DateTime()));
            ti.setSourceBank(transferResponse.getBank());


            BigDecimal percentFee = BigDecimal.valueOf(0);
            try {
                System.out.println("Confimred amount: "+ confirmedAmount);
//                            var maxCharge = mer.getMaxCharge() == null ? percentFee : mer.getMaxCharge();
                var merCharge = mer.getCharge() == null ? percentFee : mer.getCharge();
                var merCardCharge = mer.getCardCharge() == null ? percentFee : mer.getCardCharge();
                System.out.println("Mer charge: "+ merCharge);
                percentFee = ((merCharge.divide(new BigDecimal(100), 2)).multiply( confirmedAmount));//


//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <= mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
                ti.setFeeAmount(mer.isApplyChargeByPercent() ? BigDecimal.valueOf(Math.min(percentFee.doubleValue(), mer.getMaxCharge())) : merCharge);
                ti.setFeeBearer(mer.getFeeBearer());
                ti.setCardFeeAmount(merCardCharge);
                ti.setCardFeeBearer(mer.getCardFeeBearer());
                ti.setAmount(confirmedAmount.subtract((ti.getFeeAmount().add(ti.getCardFeeAmount()))));
            } catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());
            }


            ti.setMerchantTransactionRef(tPay.getRequestId());

            transactionRepository.save(ti);
            var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, mer, null);
            cerditMer.CreditMerchant(ti);
        }

        return transferResponse;
    }

    private TransactionStatusDto GetTransactionStatus(String ref, BigDecimal amount) throws Exception {
        try{
            Map<String, String> params = new HashMap<>();
            params.put("merchantCode", merchantCode);
            params.put("transactionReference", ref);
            params.put("amount", String.valueOf((long) (amount.doubleValue() * 100)));
            RestTemplate restTemplate = new RestTemplate();
//            ResponseEntity<String> res = restTemplate.(confirmUrl, String.class, params);
            ResponseEntity<String> res = restTemplate.getForEntity(confirmUrl +"?merchantCode="+merchantCode+"&amount="+String.valueOf((long) (amount.doubleValue() * 100))+ "&transactionReference=" + ref, String.class);
//            ResponseEntity<AltTransactionStatusDto> res = restTemplate.getForEntity(confirmUrl +"?merchantCode="+merchantCode+"&amount="+String.valueOf((long) (amount * 100))+ "&transactionReference=" + ref, AltTransactionStatusDto.class);
            System.out.println(res.getBody());

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(res.getBody(), TransactionStatusDto.class);
//            return res.getBody();
        } catch (HttpServerErrorException | HttpClientErrorException ex){
            System.out.println("Errr" + ex.getMessage());
            ex.printStackTrace();
            System.out.println("Errr" + ex.getResponseBodyAsString());
//            System.out.println("Errr" + ex.getMostSpecificCause().getMessage());
            System.out.println("Errr" + ex.getStatusText());
            System.out.println("Errr" + ex.getRawStatusCode());
            throw new Exception(ex.getResponseBodyAsString());
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("Error verifying");
        }
    }

    private String reverseCardDataBlockGetAuth(String dataBlock) throws Exception {
        var entryItem = RsaDecrypt(dataBlock);
        System.out.println(entryItem);


        ObjectMapper mapper = new ObjectMapper();

        var card = mapper.readValue(entryItem, CardParams.class);

        return getAuthData(card.getPan(), card.getPin(), card.getExpiryDate(), card.getCvv());
    }


    private AuthTokenResponse GetToken() throws Exception {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            System.out.println("token evn"+this.requestEnv);
            if (Objects.equals(this.requestEnv, "live")) {
                headers.setBasicAuth("IKIA4DEE41E6DD4EA33F61126A9327DF1688863C36C0", "glGvItnTo+KMfYrCm8HfFmKFOOM9BbLSlDVDR7S1phQ="); // JSYIpBPYlptjWFnEPB3m9Z+smU9DSPwHHvU96dtp2/k/Cu22pgCIti9rkhR9P09/
            } else {
                headers.setBasicAuth("IKIA0355B8023B1AA3142C96342A29495FA85F6E2703", "Bg9Vlf6vAdLjc1R");//tes   m3bYKrJGtdNqKTTQxAfa7du7Yg2xb5/rxCBbg8RcuMZNRTuGfSobQUFSspzZ4O7B
            }


            MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
            formData.add("grant_type", "client_credentials");

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);

            System.out.println(request);

            ResponseEntity<AuthTokenResponse> res = restTemplate.postForEntity(authBaseUrl + "/passport/oauth/token", request, AuthTokenResponse.class);
//            ResponseEntity<AuthToken> res = restTemplate.postForEntity(env.getProperty("nibss.token_url"), request, AuthToken.class);

            System.out.println(authBaseUrl + "/passport/oauth/token");
            System.out.println(res.toString());
//            System.out.println(res.toString());
//            System.out.println(res.getBody().toString());



////            Unirest.setTimeouts(0, 0);
//            var response = Unirest.post("https://qa.interswitchng.com/passport/oauth/token")
//                    .header("Authorization", "Basic SUtJQUMwN0YzQjBDRTlDNzY2MEU3OTQ5Q0Y5MjZCQURCODlFMUZEOTcyM0U6QVgxang5azJlbTNpaVk5")
//                    .header("Content-Type", "application/x-www-form-urlencoded")
////                    .header("Cookie", "BIGipServerpayment-service_default_k8_sandbox=3598817802.36895.0000")
//                    .field("grant_type", "client_credentials")
//                    .asObject(AuthTokenResponse.class);


//            return res.getBody().getAccess_token();
//            return Objects.requireNonNull(res.getBody()).getAccess_token();

            this.access_token = Objects.requireNonNull(res.getBody()).getAccess_token();

            System.out.println("token evn"+this.requestEnv);
            return res.getBody();
//            return response.getBody().getAccess_token();
        } catch (Exception e){
            e.printStackTrace();
            throw new Exception("Error generating token");
        }
    }


    private String getAuthData(String pan, String pin, String expiryDate, String cvv2) throws Exception {
        String authData = "";
        String authDataCipher = this.authDataVersion + "Z" + pan + "Z" + pin + "Z" + expiryDate + "Z" + cvv2;
        // The Modulus and Public Exponent will be supplied by Interswitch. please ask for one
//        String modulus = "xxxxx";
//        String publicExponent = "XXXXXXX";
        Security.addProvider(new BouncyCastleProvider());
        RSAPublicKeySpec publicKeyspec = new RSAPublicKeySpec(new BigInteger(this.modulus, 16), new BigInteger(this.publicExponent, 16));
        KeyFactory factory = KeyFactory.getInstance("RSA"); //, "JHBCI");
        PublicKey publicKey = factory.generatePublic(publicKeyspec);
        Cipher encryptCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "BC");
        encryptCipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] authDataBytes = encryptCipher.doFinal(authDataCipher.getBytes("UTF8"));
        authData = Base64.getEncoder().encodeToString(authDataBytes).replaceAll("\\r|\\n", "");
        return authData;
    }



//    public static String encrypt(String input) throws NoSuchPaddingException, NoSuchAlgorithmException,
//            InvalidAlgorithmParameterException, InvalidKeyException,
//            BadPaddingException, IllegalBlockSizeException, UnsupportedEncodingException {
//
//        IvParameterSpec initVector = new IvParameterSpec("AVRxEoTWMBEqY6cQ".getBytes("UTF-8"));
//        SecretKeySpec skeySpec = new SecretKeySpec("3cLhXAYy4R3va7fp".getBytes("UTF-8"), "AES");
//
//        System.out.println(input);
//        System.out.println("doing enc");
//
//        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
//
//        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, initVector);
//        byte[] cipherText = cipher.doFinal(input.getBytes());
//        StringBuilder stringBuffer = new StringBuilder();
//        for (byte bytes : cipherText) {
//            stringBuffer.append(String.format("%02x", bytes & 0xff));
//        }
//        System.out.println("enc done");
//        System.out.println(stringBuffer.toString());
//        return stringBuffer.toString();
//    }

//
//    public static String decrypt(String cipherText) throws NoSuchPaddingException, NoSuchAlgorithmException,
//            InvalidAlgorithmParameterException, InvalidKeyException,
//            BadPaddingException, IllegalBlockSizeException, UnsupportedEncodingException {
//
////        IvParameterSpec initVector = new IvParameterSpec(iv.getBytes("UTF-8"));
////        SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");
//
//        IvParameterSpec initVector = new IvParameterSpec("AVRxEoTWMBEqY6cQ".getBytes("UTF-8"));
//        SecretKeySpec skeySpec = new SecretKeySpec("3cLhXAYy4R3va7fp".getBytes("UTF-8"), "AES");
//
////        Cipher cipher = Cipher.getInstance(algorithm);
//        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
//        cipher.init(Cipher.DECRYPT_MODE, skeySpec, initVector);
//        System.out.println("doing dec");
//        byte[] plainText = cipher.doFinal(doHexStringToByteArray(cipherText));
//
//        System.out.println("dec done");
//        return new String(plainText);
//    }
//
//    public static byte[] doHexStringToByteArray(String cipherText) {
//        int len = cipherText.length();
//        byte[] data = new byte[len / 2];
//        for (int i = 0; i < len; i += 2) {
//            data[i / 2] = (byte) ((Character.digit(cipherText.charAt(i), 16) << 4)
//                    + Character.digit(cipherText.charAt(i+1), 16));
//        }
//        return data;
//    }



    private void retriveEnvToken(String requestEnv) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        try{
            var tokenParam = mapper.readValue(readToken(requestEnv+".txt"), AuthTokenResponse.class);
            System.out.println("expires_in: "+tokenParam.getExpires_in());
            System.out.println("now: "+DateTime().getTime());
            System.out.println("gen_time: "+tokenParam.getGeneratedAt());
            System.out.println("now - gen_time: "+String.valueOf(DateTime().getTime() - tokenParam.getGeneratedAt()));
            if(tokenParam.getExpires_in() + tokenParam.getGeneratedAt() >= DateTime().getTime()) {
                this.access_token = tokenParam.getAccess_token();
            } else {
                var goken = GetToken();
                goken.setGeneratedAt(DateTime().getTime());
                writeToken(mapper.writeValueAsString(goken), requestEnv+".txt");
            }
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());

            var goken = GetToken();
            goken.setGeneratedAt(DateTime().getTime());
            writeToken(mapper.writeValueAsString(goken), requestEnv+".txt");
        }
    }


    public static void writeToken(String message, String pathName) {
        try {
            File msgFile = new File(pathName);
            if (msgFile.createNewFile()) {
                System.out.println("File created: " + msgFile.getName());
            } else {
                System.out.println("File already exists.");
            }

            FileWriter writeMsg = new FileWriter(pathName);
            writeMsg.append(message);
//            writeMsg.append("-- \\r\\n");
//            writeMsg.append(String.valueOf(DateTime())).append("\\r\\n");
            writeMsg.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


    private static String readToken(String pathName) {
        String returnKey = "";
        try {
            File keysFile = new File(pathName);
            Scanner keyReader = new Scanner(keysFile);
            while (keyReader.hasNextLine()) {
                String data = keyReader.nextLine();
                System.out.println(data);
                returnKey = data;
            }
            keyReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return returnKey;
    }

}
