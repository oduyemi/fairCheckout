package com.paysure.middlewarecheckout.api;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.api.auth.config.JwtTokenUtil;
import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.isw.CardParams;
import com.paysure.middlewarecheckout.logic.dto.isw.CompleteTransaction;
import com.paysure.middlewarecheckout.logic.dto.isw.IswResendOtp;
import com.paysure.middlewarecheckout.logic.dto.isw.NewCardPayBlock;
import com.paysure.middlewarecheckout.logic.service.CheckoutService;
import com.paysure.middlewarecheckout.logic.service.MerchantService;
import com.paysure.middlewarecheckout.logic.service.impl.CheckoutServiceImpl;
import com.paysure.middlewarecheckout.logic.service.impl.MerchantServiceImpl;
import com.paysure.middlewarecheckout.repository.ids.TokenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;
import springfox.documentation.annotations.ApiIgnore;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.QueryParam;
import java.math.BigDecimal;
import java.util.Objects;

import static com.paysure.middlewarecheckout.logic.common.Helper.DoIswHtmlAuth;
import static com.paysure.middlewarecheckout.logic.common.Helper.RsaEncrypt;

//@ApiIgnore
@RestController
@RequestMapping("/api/card/")
public class CustomCheckoutController {
    @Autowired
    private HttpServletRequest context;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    TokenRepository tokenRepository;

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    MerchantRepository merchantRepository;

    @Autowired
    FIRepository fiRepository;

    @Autowired
    MerchantBalanceRepository balanceRepository;

    @Autowired
    BalanceHistoryRepository historyRepository;
    @Autowired
    TransactionCallbackRepository callbackRepository;
    @Autowired
    TransactionRequestRepository transactionRequestRepository;

    CheckoutService checkoutService = null;
    MerchantService merchantService = null;


//    @ApiIgnore
//    @PostMapping(value = "/payment-notification")//
//    public ResponseEntity<CustomResponse>  CardPaymentNotification(@RequestBody CardPaymentNotification cardPay) throws JsonProcessingException {
//        CustomResponse crs = new CustomResponse();
//        try{
//            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository);
////            return nipService.FundsTransferSingleDC(creditFundsTransfer);
//
//            Object response = checkoutService.NewCardPayment(cardPay);
//
//            crs.setStatus(200);
////            crs.setData(response);
//            crs.setData("success");
//            return new ResponseEntity<>(crs, HttpStatus.OK);
//
////        } catch (ServerErrorException e){
//        } catch (HttpServerErrorException e){
//            ObjectMapper mapper = new ObjectMapper();
//
//            System.out.println("Errr" + e.getMessage());
//            e.printStackTrace();
//            crs.setStatus(400);
//            crs.setMessage("Bad Request");
//            crs.setData(e.getMessage());
////            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
//            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
//        } catch (Exception e) {
//            System.out.println("Errr" + e.getMessage());
//            e.printStackTrace();
//            crs.setStatus(400);
//            crs.setMessage("Bad Request");
//            crs.setData(e.getMessage());
//            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
//        }
//    }


    @ApiIgnore
    @PostMapping(value = "/verify")//
    public ResponseEntity<CustomResponse>  VerifyMerchant(@RequestParam("key") String key) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            merchantService = new MerchantServiceImpl(merchantRepository);
            Object response = merchantService.VerifyMerchant(key);
            crs.setStatus(200);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (HttpServerErrorException e){
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
//            crs.setData(HandleServerErrror(e));
            crs.setData("Server Error");
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/3Ds-auth")//
    public String Launch3DAuth(@RequestParam("ACSUrl") String ACSUrl, @QueryParam("JWT") String JWT,
                               @RequestParam("MD") String MD) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            merchantService = new MerchantServiceImpl(merchantRepository);
            boolean isLive = Objects.equals(merchantKey(context).toLowerCase(), "live");
            var merchant = merchantService.VerifyMerchantById(merchantId(context), isLive);
            System.out.println(merchant.isLive());

            System.out.println(merchant.isLive());

//            if (Objects.equals(envir, "live") && !merchant.isLive()) throw new Exception("Merchant not live");

            return DoIswHtmlAuth(ACSUrl, JWT, MD);
        } catch (Exception e) {
//            System.out.println("Errr" + e.getMessage());
//            try {
//                ObjectMapper mapper = new ObjectMapper();
//
//                var err = mapper.readValue(e.getMessage(), Object.class);
//                crs.setData(err);
//            } catch (Exception ex){
//                crs.setErrorEessage(e.getMessage());
//            }
//            e.printStackTrace();
//            crs.setStatus(400);
//            crs.setMessage("Bad Request");
            return "";
        }
    }


    @PostMapping(value = "/card-payment")//
    public ResponseEntity<CustomResponse>  CardPayment(@RequestBody NewCardPayBlock cardPayReq) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{

//            var envir = environment(key);
            merchantService = new MerchantServiceImpl(merchantRepository);
            boolean isLive = Objects.equals(merchantKey(context).toLowerCase(), "live");
            var merchant = merchantService.VerifyMerchantById(merchantId(context), isLive);
            System.out.println(merchant.isLive());
//
//            if (Objects.equals(envir, "live") && !merchant.isLive()) throw new Exception("Merchant not live");
            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository, transactionRequestRepository);

            Object response = checkoutService.NewCardPaymentReq(cardPayReq, merchant, callbackRepository);


//            var responseJson = new JSONObject(response);
//            if (responseJson.has("responseCode") && Objects.equals(responseJson.getString("responseCode"), "S0")){
////                Object authResponse = DoIswHtmlAuth(response, JWT, MD);
//
//                //Save matching callbackurl
//                checkoutService.SetTransactionCallBack(callbackRepository, responseJson.getString("MD"),
//                        responseJson.getString("eciFlag"), cardPayReq.getCallBackUrl(), cardPayReq.getTransactionRef());
//            }

            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex){
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/submit-otp")//
    public ResponseEntity<CustomResponse>  CardPaymentOtp(@RequestBody CompleteTransaction cardPayOtp) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            merchantService = new MerchantServiceImpl(merchantRepository);
            boolean isLive = Objects.equals(merchantKey(context).toLowerCase(), "live");
            var merchant = merchantService.VerifyMerchantById(merchantId(context), isLive);
            System.out.println(merchant.isLive());

            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository, transactionRequestRepository);
//            return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPaymentOtp(cardPayOtp, merchant, fiRepository, balanceRepository, historyRepository, callbackRepository);

            crs.setStatus(200);
//            crs.setData(response);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        }  catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex){
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/resend-otp")//
    public ResponseEntity<CustomResponse>  ResendCardPaymentOtp(@RequestBody IswResendOtp cardPayOtp) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            merchantService = new MerchantServiceImpl(merchantRepository);
            boolean isLive = Objects.equals(merchantKey(context).toLowerCase(), "live");
            var merchant = merchantService.VerifyMerchantById(merchantId(context), isLive);
            System.out.println(merchant.isLive());

            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository, null);
//            return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPaymentResendOtp(cardPayOtp, merchant);

            crs.setStatus(200);
//            crs.setData(response);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        }  catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex){
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping(value = "/verify-transaction")//
    public ResponseEntity<CustomResponse>  VerifyTransaction(@QueryParam("transaction_ref") String  transRef, @QueryParam("amount") BigDecimal amount) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository, transactionRequestRepository);
            var verifyResponse = checkoutService.VerifyTransaction(transRef, amount);
            crs.setStatus(200);
            crs.setData(verifyResponse);
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex){
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }


    @ApiIgnore
    @PostMapping(value = "/encrypt-test")//
    public ResponseEntity<CustomResponse>  CardPaymentEnc(@RequestBody CardParams cardParams) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant("key");

            checkoutService = new CheckoutServiceImpl(transactionRepository, merchantKey(context).toLowerCase(), tokenRepository, null);
//            return nipService.FundsTransferSingleDC(creditFundsTransfer);

//            String  response = checkoutService.NewCardPaymentEnc(cardParams, merchant);
            ObjectMapper mapper = new ObjectMapper();
            crs.setStatus(200);
            crs.setData(RsaEncrypt(mapper.writeValueAsString(cardParams)));

            crs.setStatus(200);
//            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }



//    private Object HandleServerErrror(HttpServerErrorException e) throws JsonProcessingException {
//        e.printStackTrace();
//        System.out.println(e.getMessage());
//        System.out.println(e.getResponseBodyAsString());
//        ObjectMapper mapper = new ObjectMapper();
////            return ResponseEntity.status(e.getRawStatusCode()).headers(e.getResponseHeaders())
////                    .body(e.getResponseBodyAsString());
//        NibssServerErrorResponse nibssError = mapper.readValue(e.getResponseBodyAsString(), NibssServerErrorResponse.class);
//        return nibssError;
//    }




    private long merchantId(HttpServletRequest context)
    {
        return Long.parseLong(jwtTokenUtil.getAudienceFromToken(context.getHeader("Authorization").substring(7)));
    }


    private String merchantKey(HttpServletRequest context)
    {
        System.out.println(jwtTokenUtil.getSubjectFromToken(context.getHeader("Authorization").substring(7)));
        return jwtTokenUtil.getSubjectFromToken(context.getHeader("Authorization").substring(7));
    }


    private String environment(String key){
        String[] keySplit = key.split("_");
        return keySplit[0];
    }

}
