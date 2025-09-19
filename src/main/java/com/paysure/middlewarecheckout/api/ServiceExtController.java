package com.paysure.middlewarecheckout.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.paysure.middlewarecheckout.api.auth.config.JwtTokenUtil;
import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.InvoiceDto;
import com.paysure.middlewarecheckout.logic.dto.InvoicePaymentDto;
import com.paysure.middlewarecheckout.logic.dto.MerchantAccountsDto;
import com.paysure.middlewarecheckout.logic.dto.isw.IswHookDto;
import com.paysure.middlewarecheckout.logic.dto.ussd.CoralpayNotificationDto;
import com.paysure.middlewarecheckout.logic.dto.wema.VerifyAccountDto;
import com.paysure.middlewarecheckout.logic.dto.wema.VerifyAccountResponseDto;
import com.paysure.middlewarecheckout.logic.dto.wema.WemaNotification;
import com.paysure.middlewarecheckout.logic.dto.wema.WemaNotificationResponse;
import com.paysure.middlewarecheckout.logic.service.BillsService;
import com.paysure.middlewarecheckout.logic.service.CheckoutService;
import com.paysure.middlewarecheckout.logic.service.UssdService;
import com.paysure.middlewarecheckout.logic.service.WemaTransferService;
import com.paysure.middlewarecheckout.logic.service.impl.BillsServiceImpl;
import com.paysure.middlewarecheckout.logic.service.impl.CheckoutServiceImpl;
import com.paysure.middlewarecheckout.logic.service.impl.UssdServiceImpl;
import com.paysure.middlewarecheckout.logic.service.impl.WemaTransferServiceImpl;
import com.paysure.middlewarecheckout.repository.main.IdWemaPermGenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.QueryParam;
import java.util.Base64;
import java.util.Objects;

import static com.paysure.middlewarecheckout.logic.common.Helper.DoIswHtmlAuth;
import static org.springframework.http.MediaType.*;


@CrossOrigin(origins = "*", allowedHeaders = "*")
//@ApiIgnore
@RestController
@RequestMapping("/api/fairsure/")
public class ServiceExtController {
    @Autowired
    private HttpServletRequest context;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    @Autowired
    private Environment env;
    @Autowired
    FIRepository fiRepository;
    @Autowired
    TransactionRepository transactionRepository;
    @Autowired
    MerchantRepository merchantRepository;
    @Autowired
    StaticAccountRepository staticAccountRepository;
    @Autowired
    DynamicAccountRepository dynamicAccountRepository;
    @Autowired
    WemaPermAccountRepository wemaPermAccountRepository;
    @Autowired
    WemaTempAccountRepository wemaTempAccountRepository;
    @Autowired
    IdWemaPermGenRepository genRepository;

    @Autowired
    MerchantBalanceRepository balanceRepository;

    @Autowired
    BalanceHistoryRepository historyRepository;

    @Autowired
    IdWemaPermGenRepository wemaPermGenRepository;

    @Autowired
    TransactionCallbackRepository callbackRepository;
    @Autowired
    AppLogRepository logRepository;
    @Autowired
    TransactionRequestRepository transactionRequestRepository;

    @Autowired
    InvoiceRepository invoiceRepository;

    @Autowired
    InvoicePaymentRepository invoicePaymentRepository;

    WemaTransferService wemaPst = null;
    CheckoutService checkoutService = null;

    UssdService ussdService = null;
    BillsService billsService = null;



    @PostMapping(value = "/card-status", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)//
    public String xThreeDsAuth(
            @RequestParam(name = "TransactionId", required = false) String TransId,
            @RequestParam(name = "MD", required = false) Long MD,
            @RequestParam(name = "Response", required = false) String Response,
            @RequestParam(name = "Error", required = false) String Error
    ) throws JsonProcessingException {
        System.out.println(Error);
        System.out.println(Response);
        System.out.println(TransId +"===="+ MD);
//
//        CompleteTransaction cardPayOtp = new CompleteTransaction();
//        cardPayOtp.setTransactionRef(MD);
//        cardPayOtp.setTransactionId(TransId);
//        cardPayOtp.setEciFlag("");
//
//        checkoutService = new CheckoutServiceImpl(transactionRepository, tokenRepository);
        try {
//            JSONObject submitOtpResponse = (JSONObject) checkoutService.CompleteThreeDs(cardPayOtp, authTransRepository);
//
//            System.out.println(submitOtpResponse);
//
//            var feUrl = env.getProperty("fe_url", "http://localhost:3000/result/");
////            if(Objects.equals(submitOtpResponse.getString("status"), "FAILED")) {
////
////            }

            var feUrl = "https://checkout.fairsurepayment.com.ng/real-check";
            checkoutService = new CheckoutServiceImpl(null, "live", null, null);
            var ret = checkoutService.GetTransactionCallBack(callbackRepository, MD, TransId);

            return
                    "<!DOCTYPE html>\n" +
                            "<html lang=\"en\">\n" +
                            "<head>\n" +
                            "    <meta charset=\"UTF-8\">\n" +
                            "    <title>Paysure Transaction Authorization</title>\n" +
                            "</head>\n" +
//                            "<body onload ='window.close()'>\n" +
//                            "<body onload ='window.close()'>\n" +
                            "<body onload ='fe_res.submit()'>\n" +
                            "<form id=\"fe_res\" action="+feUrl+" method=\"get\">\n" +
//                            "<form id=\"fe_res\" action="+ret.getCallBack()+" method=\"get\">\n" +
                            "    <input type=\"hidden\" name=\"PaymentID\" value="+MD+">\n" +
                            "    <input type=\"hidden\" name=\"Ref\" value="+TransId+">\n" +
                            "    <input type=\"hidden\" name=\"EciFlag\" value="+ret.getEciFlag()+">\n" +
//                            "    <input type=\"hidden\" name=\"Response\" value="+Response+">\n" +
//                            "    <input type=\"hidden\" name=\"Error\" value="+Error+">\n" +
//                            "    <input type=\"hidden\" name=\"transRef\" value="+submitOtpResponse.getString("transactionRef")+">\n" +
//                            "    <input type=\"submit\" value=\"Authorize Transaction\" />"+
                            "</form>\n" +
                            "</body>\n"+
                            "</body>\n"+
                            "</html>";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @PostMapping(value = "/test-card-status", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)//
    public String xThreeDsAuthTest(
            @RequestParam(name = "TransactionId", required = false) String TransId,
            @RequestParam(name = "MD", required = false) Long MD,
            @RequestParam(name = "Response", required = false) String Response,
            @RequestParam(name = "Error", required = false) String Error
    ) throws JsonProcessingException {
        System.out.println(Error);
        System.out.println(Response);
        System.out.println(TransId +"===="+ MD);
//
//        CompleteTransaction cardPayOtp = new CompleteTransaction();
//        cardPayOtp.setTransactionRef(MD);
//        cardPayOtp.setTransactionId(TransId);
//        cardPayOtp.setEciFlag("");
//
//        checkoutService = new CheckoutServiceImpl(transactionRepository, tokenRepository);
        try {
//            JSONObject submitOtpResponse = (JSONObject) checkoutService.CompleteThreeDs(cardPayOtp, authTransRepository);
//
//            System.out.println(submitOtpResponse);
//
//            var feUrl = env.getProperty("fe_url", "http://localhost:3000/result/");
////            if(Objects.equals(submitOtpResponse.getString("status"), "FAILED")) {
////
////            }

            checkoutService = new CheckoutServiceImpl(null, null, null, null);
            var ret = checkoutService.GetTransactionCallBack(callbackRepository, MD, TransId);

            return
                    "<!DOCTYPE html>\n" +
                            "<html lang=\"en\">\n" +
                            "<head>\n" +
                            "    <meta charset=\"UTF-8\">\n" +
                            "    <title>Paysure Transaction Authorization</title>\n" +
                            "</head>\n" +
//                            "<body onload ='window.close()'>\n" +
//                            "<body onload ='window.close()'>\n" +
                            "<body onload ='fe_res.submit()'>\n" +
//                            "<form id=\"fe_res\" action="+feUrl+" method=\"get\">\n" +
                            "<form id=\"fe_res\" action="+ret.getCallBack()+" method=\"get\">\n" +
                            "    <input type=\"hidden\" name=\"PaymentID\" value="+MD+">\n" +
                            "    <input type=\"hidden\" name=\"Ref\" value="+TransId+">\n" +
                            "    <input type=\"hidden\" name=\"EciFlag\" value="+ret.getEciFlag()+">\n" +
//                            "    <input type=\"hidden\" name=\"Response\" value="+Response+">\n" +
//                            "    <input type=\"hidden\" name=\"Error\" value="+Error+">\n" +
//                            "    <input type=\"hidden\" name=\"transRef\" value="+submitOtpResponse.getString("transactionRef")+">\n" +
//                            "    <input type=\"submit\" value=\"Authorize Transaction\" />"+
                            "</form>\n" +
                            "</body>\n"+
                            "</body>\n"+
                            "</html>";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @GetMapping(value = "/3Ds-auth")//
    public String Launch3DAuth(
                               @RequestParam("ACSUrl") String ACSUrl, @QueryParam("JWT") String JWT,
                               @RequestParam("MD") String MD) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try {
            return DoIswHtmlAuth(ACSUrl, JWT, MD);
        } catch (Exception e) {
            return "";
        }
    }

    @PostMapping(value = "/ussd/notification", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<String> CoralPayUssd(@RequestBody CoralpayNotificationDto payload) throws JsonProcessingException {
        try{
            if(!verifyCGateToken(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            System.out.println(payload);

            ussdService = new UssdServiceImpl(merchantRepository, transactionRepository, logRepository, transactionRequestRepository);
            ussdService.NewCoralPayPaymentNotification(payload, fiRepository, balanceRepository, historyRepository, transactionRepository);

            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/isw/notification", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<String> IswHook(@RequestBody IswHookDto payload) throws JsonProcessingException {
        try{
//            if(!verifyCGateToken(context)) {
//                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
//            }
            System.out.println(payload.getEvent());
            System.out.println(payload.getData().toString());
            System.out.println(payload);

//            ussdService = new UssdServiceImpl(merchantRepository, transactionRepository, logRepository);
//            ussdService.NewCoralPayPaymentNotification(payload, fiRepository, balanceRepository, historyRepository, transactionRepository);

            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }



    @PostMapping(value = "/account-lookup")//
    public ResponseEntity<VerifyAccountResponseDto> AccountLookup(@RequestBody VerifyAccountDto accountDto) throws JsonProcessingException {
        VerifyAccountResponseDto response = new VerifyAccountResponseDto();
        try{
            if(!verifyToken(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            System.out.println(verifyToken(context));
            wemaPst = new WemaTransferServiceImpl(merchantRepository, 0, null);
             response = (VerifyAccountResponseDto) wemaPst.AccountEnquiry(accountDto, wemaPermAccountRepository, wemaTempAccountRepository, wemaPermGenRepository);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (HttpServerErrorException e){
            response.setStatus("07");
            response.setStatus_desc("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            response.setStatus("07");
            response.setStatus_desc("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping(value = "/transfer/notification")//
    public ResponseEntity<WemaNotificationResponse> TransactionNotification(@RequestBody WemaNotification notification){
        try{
            if(!verifyToken(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            System.out.println(notification.toString());
            wemaPst = new WemaTransferServiceImpl(merchantRepository, 0, logRepository);

            var response = (WemaNotificationResponse) wemaPst.NewTransactionNotification(notification, transactionRepository,
                    wemaPermAccountRepository, balanceRepository, historyRepository, wemaTempAccountRepository, wemaPermGenRepository);

            return new ResponseEntity<>(response, HttpStatus.OK);

        }
        catch (HttpServerErrorException e){
//            response.setStatus("07");
//            response.setStatus_desc("Error saving notification");
            var res = new WemaNotificationResponse("", "07", "Error saving notification");
            return new ResponseEntity<>(res, HttpStatus.OK);
        }
        catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            var res = new WemaNotificationResponse("", "07", "Error saving notification");

//            response.setStatus("07");
//            response.setStatus_desc("Error saving notification");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
    }


    @PostMapping(value = "/merchant-accounts/assign")//
    public ResponseEntity<VerifyAccountResponseDto> SetAccountBlock(@RequestBody MerchantAccountsDto accountDto) throws JsonProcessingException {
        VerifyAccountResponseDto response = new VerifyAccountResponseDto();
        try{
            if(!verifyToken(context)) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            System.out.println(verifyToken(context));
            wemaPst = new WemaTransferServiceImpl(merchantRepository, 0, null);
            wemaPst.SetMerchantAccounts(accountDto, genRepository);

            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (HttpServerErrorException e){
            response.setStatus("07");
            response.setStatus_desc("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            response.setStatus("07");
            response.setStatus_desc("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping(value = "/merchant-accounts")//
    public ResponseEntity<CustomResponse> ListAccountBlock(@RequestBody MerchantAccountsDto accountDto) throws JsonProcessingException {
        CustomResponse response = new CustomResponse();
        try{
//            if(!verifyToken(context)) {
//                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
//            }
            System.out.println(verifyToken(context));
            wemaPst = new WemaTransferServiceImpl(merchantRepository, 0, null);
            var res = wemaPst.ListMerchantAccountRange(genRepository);

            response.setData(res);
            response.setMessage("00");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            response.setMessage("07");
            response.setErrorEessage("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }




    @PostMapping(value = "/invoice/payment")//
    public ResponseEntity<Object> UpdateInvoice(@RequestBody InvoicePaymentDto invoiceDto) throws JsonProcessingException {
        CustomResponse response = new CustomResponse();
        try{
//            if(!verifyToken(context)) {
//                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
//            }
            System.out.println(verifyToken(context));
            billsService = new BillsServiceImpl(invoiceRepository, transactionRepository, balanceRepository, historyRepository, invoicePaymentRepository);
            billsService.updateInvoice(invoiceDto);

            response.setStatus(200);
            response.setMessage("Success");
            response.setErrorEessage("Payment Confirmed");
            return new ResponseEntity<>(HttpStatus.OK);
        }
//        catch (HttpServerErrorException e){
//            response.setStatus(400);
//            response.setMessage("Failed");
//            response.setErrorEessage("Error updating invoice payment");
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        }
        catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
//            e.printStackTrace();
            response.setStatus(201);
            response.setMessage(e.getMessage());
            response.setErrorEessage(e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }


    @GetMapping(value = "/invoice/payment")//@RequestHeader("publickey") String key,
    public ResponseEntity<CustomResponse> GetInvoice(@RequestParam("invoice_no") String invoiceNo) throws JsonProcessingException {
        CustomResponse response = new CustomResponse();
        try{
//            if(!verifyToken(context)) {
//                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
//            }
            System.out.println(verifyToken(context));
            billsService = new BillsServiceImpl(invoiceRepository, transactionRepository, balanceRepository, historyRepository, null);
            var res = billsService.getInvoice(invoiceNo);

            response.setData(res);
            response.setMessage("00");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            response.setMessage("07");
            response.setErrorEessage("Error retrieving account");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    private boolean verifyToken(HttpServletRequest context)
    {
        String authed = context.getHeader("Authorization");//73f5c826-f475-4166-b770-df2f79e3b9b9

//        return  Objects.equals(authed, getBasicAuthenticationHeader( "AVRxEoTWMBEqY6cQ3cLhXAYy4R3va7fp", "7f4a6ee4-901d-4ba0-85d8-cd01100a3128"));//test
        return  Objects.equals(authed, getBasicAuthenticationHeader( "OGJj4ZjJiNTBkZmI4NDBQ3cLhXAYy4R3va7fplNzFkZGRxEoTEqY6c", "73f5c826-f475-4166-b770-df2f79e3b9b9"));
    }


    private boolean verifyCGateToken(HttpServletRequest context)
    {

        String UserName = "fairsure";
        String Password = "0855080523@010#5";
        String authed = context.getHeader("Authorization");

//        return  Objects.equals(authed, getBasicAuthenticationHeader( "AVRxEoTWMBEqY6cQ3cLhXAYy4R3va7fp", "7f4a6ee4-901d-4ba0-85d8-cd01100a3128"));//test
        return  Objects.equals(authed, getBasicAuthenticationHeader( UserName, Password));
    }

    private  String getBasicAuthenticationHeader(String username, String password) {
        String valueToEncode = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(valueToEncode.getBytes());
    }



}
