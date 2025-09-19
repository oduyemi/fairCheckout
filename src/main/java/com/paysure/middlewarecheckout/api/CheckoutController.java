package com.paysure.middlewarecheckout.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.logic.dto.AltCardPaymentNotification;
import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.isw.*;
import com.paysure.middlewarecheckout.logic.dto.ussd.UssdBankItem;
import com.paysure.middlewarecheckout.logic.dto.ussd.UssdDto;
import com.paysure.middlewarecheckout.logic.dto.ussd.UssdReversalDto;
import com.paysure.middlewarecheckout.logic.dto.ussd.UssdStatusDto;
import com.paysure.middlewarecheckout.logic.dto.wema.GenerateWemaAccountRequest;
import com.paysure.middlewarecheckout.logic.service.*;

import com.paysure.middlewarecheckout.logic.service.impl.*;
import com.paysure.middlewarecheckout.repository.ids.TokenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;
import springfox.documentation.annotations.ApiIgnore;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.QueryParam;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import static com.paysure.middlewarecheckout.logic.common.Helper.DoIswHtmlAuth;
import static com.paysure.middlewarecheckout.logic.common.Helper.RsaEncrypt;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
// @Description("Middleware default checkout page")
@RequestMapping("/api/pub/")
public class CheckoutController {
    @Autowired
    private HttpServletRequest context;

    @Autowired
    TokenRepository tokenRepository;

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    MerchantRepository merchantRepository;

    @Autowired
    FIRepository fiRepository;

    @Autowired
    UssdFIRepository ussdFiRepository;

    @Autowired
    MerchantBalanceRepository balanceRepository;

    @Autowired
    BalanceHistoryRepository historyRepository;

    CheckoutService checkoutService = null;
    MerchantService merchantService = null;

    @Autowired
    WemaTempAccountRepository wemaTempAccountRepository;

    @Autowired
    IdWemaPermGenRepository wemaPermGenRepository;

    @Autowired
    TransferPaymentRepository transferPaymentRepository;

    @Autowired
    DynamicAccountRepository dynamicAccountRepository;

    @Autowired
    TransactionCallbackRepository callbackRepository;
    @Autowired
    AppLogRepository logRepository;
    @Autowired
    TransactionRequestRepository transactionRequestRepository;
    @Autowired
    IswTransferRepository iswTransferRepository;

    NinePayByTransferService ninePsbPst = null;
    WemaTransferService wemaPst = null;
    CoralPayTransferService coralPst = null;

    UssdService ussdService = null;
    private String merchantTrace;

    private boolean verifyAuthorization(HttpServletRequest context) {
        String authed = context.getHeader("X-Authentication");
        return Objects.equals(authed, "1234567890");
    }

    @PostMapping(value = "/generate-account") //
    public ResponseEntity<CustomResponse> AccountReq(@RequestHeader("publickey") String key,
            @RequestBody TransferRequest payReq) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            System.out.println(merchant.isLive());
            // envir = "test";

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            //
            // coralPst = new CoralPayTransferServiceImpl(merchantRepository,
            // merchant.getId(), null);
            // var response = coralPst.GenerateNewTempAccount(payReq,
            // wemaTempAccountRepository, wemaPermGenRepository);

            checkoutService = new CheckoutServiceImpl(transactionRepository, envir, tokenRepository,
                    transactionRequestRepository);
            var response = checkoutService.PayWithTransfer(payReq, iswTransferRepository, merchant.getId());

            crs.setStatus(200);
            crs.setData(response);
            // crs.setData("success");
            System.out.println(crs.toString());
            System.out.println(crs.getData());
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (HttpServerErrorException e) {
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            // crs.setData(HandleServerErrror(e));
            // crs.setData("Server Error");
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/transfer-status") //
    public ResponseEntity<CustomResponse> TransferTransactionByLinkRef(@RequestHeader("publickey") String key,
            @Param("transactionReference") String ref) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            System.out.println(merchant.isLive());

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            // wemaPst = new WemaTransferServiceImpl(merchantRepository, merchant.getId(),
            // logRepository);
            // var response = wemaPst.TempAccountStatus(account, wemaTempAccountRepository);

            checkoutService = new CheckoutServiceImpl(transactionRepository, envir, tokenRepository,
                    transactionRequestRepository);
            var response = checkoutService.VerifyTransfer(ref, iswTransferRepository, merchant, balanceRepository,
                    historyRepository);

            crs.setStatus(200);
            crs.setData(response);
            // crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (HttpServerErrorException e) {
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            // crs.setData(HandleServerErrror(e));
            // crs.setData("Server Error");
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    // @ApiIgnore
    @PostMapping(value = "/payment-notification") //
    public ResponseEntity<CustomResponse> CardPaymentNotification(@RequestBody AltCardPaymentNotification cardPay)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(cardPay.getKey());

            checkoutService = new CheckoutServiceImpl(transactionRepository, "live", tokenRepository,
                    transactionRequestRepository);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPayment(cardPay, merchant, fiRepository, balanceRepository,
                    historyRepository);

            crs.setStatus(200);
            // crs.setData(response);
            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (HttpServerErrorException e) {
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            // crs.setData(HandleServerErrror(e));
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

    // @ApiIgnore
    @PostMapping(value = "/test-payment-notification") //
    public ResponseEntity<CustomResponse> CardPaymentNotificationTest(@RequestBody AltCardPaymentNotification cardPay)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(cardPay.getKey());

            checkoutService = new CheckoutServiceImpl(transactionRepository, "test", tokenRepository,
                    transactionRequestRepository);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPayment(cardPay, merchant, fiRepository, balanceRepository,
                    historyRepository);

            crs.setStatus(200);
            // crs.setData(response);
            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (HttpServerErrorException e) {
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            // crs.setData(HandleServerErrror(e));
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

    // @ApiIgnore
    @GetMapping(value = "/verify/mer") //
    public ResponseEntity<Object> VerifyMerchant(@RequestParam("key") String key,
            @RequestParam("amount") BigDecimal amount, @RequestParam("reqId") String reqId)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {
            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            merchantService = new MerchantServiceImpl(merchantRepository);
            Object response = merchantService.VerifyMerchantExt(key, amount.abs(), reqId, transactionRequestRepository);
            crs.setStatus(200);
            crs.setData(response);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (HttpServerErrorException e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            // crs.setData(HandleServerErrror(e));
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

    @GetMapping(value = "/3Ds-auth") //
    public String Launch3DAuth(@RequestHeader("publickey") String key,
            @RequestParam("ACSUrl") String ACSUrl, @QueryParam("JWT") String JWT,
            @RequestParam("MD") String MD) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            System.out.println("req_pub_key " + key);
            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            System.out.println(merchant.isLive());

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            return DoIswHtmlAuth(ACSUrl, JWT, MD);
        } catch (Exception e) {
            // System.out.println("Errr" + e.getMessage());
            // try {
            // ObjectMapper mapper = new ObjectMapper();
            //
            // var err = mapper.readValue(e.getMessage(), Object.class);
            // crs.setData(err);
            // } catch (Exception ex){
            // crs.setErrorEessage(e.getMessage());
            // }
            // e.printStackTrace();
            // crs.setStatus(400);
            // crs.setMessage("Bad Request");
            return "";
        }
    }

    @PostMapping(value = "/card-payment") //
    public ResponseEntity<CustomResponse> CardPayment(@RequestHeader("publickey") String key,
            @RequestBody NewCardPayBlock cardPayReq) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            System.out.println("req_pub_key: " + cardPayReq.getData());
            System.out.println("req_pub_key_alt: " + key);
            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            System.out.println(merchant.isLive());

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            checkoutService = new CheckoutServiceImpl(transactionRepository, envir, tokenRepository,
                    transactionRequestRepository);

            Object response = checkoutService.NewCardPaymentReq(cardPayReq, merchant, callbackRepository);
            //
            //// var responseJson = new JSONObject(response);
            // System.out.println("----ISW Res----");
            // System.out.println(responseJson);
            // System.out.println(responseJson.getString("responseCode"));
            // System.out.println(responseJson.getString("MD"));
            // System.out.println(responseJson.getString("eciFlag"));
            // System.out.println(cardPayReq.getCallBackUrl());
            // if (responseJson.has("responseCode") &&
            // Objects.equals(responseJson.getString("responseCode"), "S0")){
            // checkoutService.SetTransactionCallBack(callbackRepository,
            // responseJson.getString("MD"),
            // responseJson.getString("eciFlag"), cardPayReq.getCallBackUrl(),
            // cardPayReq.getTransactionRef());
            // }

            crs.setStatus(200);
            crs.setData(response);
            // crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/submit-otp") //
    public ResponseEntity<CustomResponse> CardPaymentOtp(@RequestHeader("publickey") String key,
            @RequestBody CompleteTransaction cardPayOtp) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            checkoutService = new CheckoutServiceImpl(transactionRepository, envir, tokenRepository,
                    transactionRequestRepository);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPaymentOtp(cardPayOtp, merchant, fiRepository, balanceRepository,
                    historyRepository, callbackRepository);

            crs.setStatus(200);
            // crs.setData(response);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/resend-otp") //
    public ResponseEntity<CustomResponse> ResendCardPaymentOtp(@RequestHeader("publickey") String key,
            @RequestBody IswResendOtp cardPayOtp) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            checkoutService = new CheckoutServiceImpl(transactionRepository, envir, tokenRepository, null);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = checkoutService.NewCardPaymentResendOtp(cardPayOtp, merchant);

            crs.setStatus(200);
            // crs.setData(response);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/verify-transaction") //
    public ResponseEntity<CustomResponse> VerifyTransaction(@RequestHeader("publickey") String key,
            @QueryParam("transaction_ref") String transRef, @QueryParam("amount") BigDecimal amount)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            checkoutService = new CheckoutServiceImpl(transactionRepository, environment(key).toLowerCase(),
                    tokenRepository, transactionRequestRepository);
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
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    // USSD payment option

    @PostMapping(value = "/refund-request") //
    public ResponseEntity<CustomResponse> UssdRefundReq(@RequestHeader("publickey") String key,
            @RequestBody UssdReversalDto ussd) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            ussdService = new UssdServiceImpl(null);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = ussdService.RequestUssdRefund(ussd);

            crs.setStatus(200);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/generate-ussd") //
    public ResponseEntity<CustomResponse> GenerateUssd(@RequestHeader("publickey") String key,
            @RequestBody UssdDto ussd) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            ussdService = new UssdServiceImpl(transactionRequestRepository);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            Object response = ussdService.GenerateUssdCode(ussd, merchant, merchantTrace, logRepository);

            crs.setStatus(200);
            crs.setData(response);
            return new ResponseEntity<>(crs, HttpStatus.OK);

            // } catch (ServerErrorException e){
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setData(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/ussd-status") //
    public ResponseEntity<CustomResponse> VerifyUssdTransaction(@RequestHeader("publickey") String key,
            @RequestBody UssdStatusDto transDetails) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            ussdService = new UssdServiceImpl(merchantRepository, transactionRepository, logRepository,
                    transactionRequestRepository);
            var verifyResponse = ussdService.VerifyUssdTransaction(transDetails, balanceRepository,
                    historyRepository);
            crs.setStatus(200);
            crs.setData(verifyResponse);
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/update-ussd-bank") //
    public ResponseEntity<CustomResponse> UpdateUssdBanks(@RequestHeader("publickey") String key)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            ussdService = new UssdServiceImpl(null);
            ussdService.UpdateUssdBanks(ussdFiRepository);
            crs.setStatus(200);
            crs.setData("SUCCESS");
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
                crs.setErrorEessage(e.getMessage());
            }
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(crs, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/list-ussd-banks") //
    public ResponseEntity<CustomResponse> UssdBanks(@RequestHeader("publickey") String key)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            // if(!verifyAuthorization(context)) {
            // return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            // }

            var envir = environment(key).toLowerCase();
            merchantService = new MerchantServiceImpl(merchantRepository);
            var merchant = merchantService.VerifyMerchant(key);

            if (Objects.equals(envir, "LIVE") && !merchant.isLive())
                throw new Exception("Merchant not live");

            ussdService = new UssdServiceImpl(null);
            List<UssdBankItem> verifyResponse = ussdService.ListUssdBanks(ussdFiRepository);
            crs.setStatus(200);
            crs.setData(verifyResponse);
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            try {
                ObjectMapper mapper = new ObjectMapper();

                var err = mapper.readValue(e.getMessage(), Object.class);
                crs.setData(err);
            } catch (Exception ex) {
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
    @PostMapping(value = "/encrypt-test") //
    public ResponseEntity<CustomResponse> CardPaymentEnc(@RequestBody CardParams cardParams)
            throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {

            if (!verifyAuthorization(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            // merchantService = new MerchantServiceImpl(merchantRepository);
            // var merchant = merchantService.VerifyMerchant("key");

            checkoutService = new CheckoutServiceImpl(transactionRepository, "test", tokenRepository, null);
            // return nipService.FundsTransferSingleDC(creditFundsTransfer);

            // String response = checkoutService.NewCardPaymentEnc(cardParams, merchant);
            ObjectMapper mapper = new ObjectMapper();
            crs.setStatus(200);
            crs.setData(RsaEncrypt(mapper.writeValueAsString(cardParams)));

            crs.setStatus(200);
            // crs.setData(response);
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

    // private Object HandleServerErrror(HttpServerErrorException e) throws
    // JsonProcessingException {
    // e.printStackTrace();
    // System.out.println(e.getMessage());
    // System.out.println(e.getResponseBodyAsString());
    // ObjectMapper mapper = new ObjectMapper();
    //// return
    // ResponseEntity.status(e.getRawStatusCode()).headers(e.getResponseHeaders())
    //// .body(e.getResponseBodyAsString());
    // NibssServerErrorResponse nibssError =
    // mapper.readValue(e.getResponseBodyAsString(),
    // NibssServerErrorResponse.class);
    // return nibssError;
    // }

    private long merchantId(String key) throws Exception {
        merchantService = new MerchantServiceImpl(merchantRepository);
        return merchantService.GetMerchantByKey(key).getId();

    }

    private String environment(String key) {
        String[] keySplit = key.split("_");
        this.merchantTrace = keySplit[1];
        return keySplit[0];
    }

}
