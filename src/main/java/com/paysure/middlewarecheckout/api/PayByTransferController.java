package com.paysure.middlewarecheckout.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.api.auth.config.JwtTokenUtil;
import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.*;
import com.paysure.middlewarecheckout.logic.service.NinePayByTransferService;
import com.paysure.middlewarecheckout.logic.service.WemaTransferService;
import com.paysure.middlewarecheckout.logic.service.impl.NinePayByTransferServiceImpl;
import com.paysure.middlewarecheckout.logic.service.impl.WemaTransferServiceImpl;
import com.paysure.middlewarecheckout.model.main.PayByTransferLog;
import com.paysure.middlewarecheckout.repository.main.IdWemaPermGenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import com.paysure.middlewarecheckout.swagger.response.*;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.QueryParam;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/transfer")
public class PayByTransferController {

    @Autowired
    private HttpServletRequest context;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    @Autowired
    private IdWemaPermGenRepository wemaPermGenRepository;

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
    TransferPaymentRepository transferPaymentRepository;
    @Autowired
    MerchantBalanceRepository balanceRepository;
    @Autowired
    BalanceHistoryRepository historyRepository;

    @Autowired
    AppLogRepository logRepository;

    NinePayByTransferService ninePsbPst = null;
    WemaTransferService wemaPst = null;


    @PostMapping(value = "/generate-account")//
    public ResponseEntity<CustomResponse> AccountReq(@RequestBody GenerateAccountRequest payReq) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
//            JSONObject response = new JSONObject();
            Object response = new Object();
            switch (payReq.getProvider()){
                case NINE_PSB:
                    ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);
                    if (Objects.equals(payReq.getAccountType(), "DYNAMIC"))
                        response = ninePsbPst.GenerateDynamic(payReq, dynamicAccountRepository);
                    if (Objects.equals(payReq.getAccountType(), "STATIC"))
                        response = ninePsbPst.GenerateStatic(payReq, staticAccountRepository);
                    break;
                case WEMA:
                    wemaPst = new WemaTransferServiceImpl(merchantRepository, merchantId(context), null);
//                    if (Objects.equals(payReq.getAccountType(), "DYNAMIC"))
//                        response = (AccountResponseDto) wemaPst.GenerateNewTempAccount(payReq, wemaTempAccountRepository);
//                    if (Objects.equals(payReq.getAccountType(), "STATIC"))
                        response = wemaPst.GenerateNewPermAccount(payReq, wemaPermAccountRepository, wemaPermGenRepository);
                    break;
                default:
                    throw new Exception("Unknown provider");
            }
                crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            System.out.println(crs.toString());
            System.out.println(crs.getData());
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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


    @PostMapping(value = "/update-account")//
    public ResponseEntity<UpdateAccount> AccountUpdate(@RequestBody UpdateAccountRequest payReq) throws JsonProcessingException {
        UpdateAccount crs = new UpdateAccount();
        try{
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);


            UpdateAccount response = (UpdateAccount) ninePsbPst.UpdateAccount(payReq);

            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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


    @PostMapping(value = "/static/block-account")//
    public ResponseEntity<AccountAction> AccountBlock(@RequestBody BlockAccountRequest payReq) throws JsonProcessingException {
        AccountAction crs = new AccountAction();
        try{
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);


            String response = ninePsbPst.BlockAccount(payReq);

            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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


    @PostMapping(value = "/static/unblock-account")//
    public ResponseEntity<AccountAction> AccountUnblock(@RequestBody BlockAccountRequest payReq) throws JsonProcessingException {
        AccountAction crs = new AccountAction();
        try{
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);


            String response = ninePsbPst.UnBlockAccount(payReq);

            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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


    @GetMapping(value = "/static/transaction-status")//
    public ResponseEntity<TransactionReportResponse> StaticTransactionByLinkRef(@Param("queryItem") String  queryItem,
                                                                                @Param("linkingreference") QueryType  queryType) throws JsonProcessingException {
        TransactionReportResponse crs = new TransactionReportResponse();
        try{

            TransactionItemResponseDto  response = new TransactionItemResponseDto();
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);
//            TransactionItemResponseDto  response = isLinkingreference ? pst.GetStaticTransactionByLinkRef(linkingreference, dynamicAccountRepository, transactionRepository, fiRepository)
//                    : pst.GetStaticTransactionBySession(linkingreference, fiRepository);
            switch (queryType) {
                case ACCOUNT_NO:
                case SYS_REF:
                case LINKING_REF:
                    response = ninePsbPst.GetStaticTransactionByLinkRef(queryItem, dynamicAccountRepository, transactionRepository,
                            fiRepository, queryType, balanceRepository, historyRepository);
                    break;
                case SESSION_ID:
                    response = ninePsbPst.GetStaticTransactionBySession(queryItem, fiRepository);
                    break;
            }
            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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

    @GetMapping(value = "/dynamic/transaction-status")//
    public ResponseEntity<TransactionReportResponse> DynamicTransactionByLinkRef(@Param("queryItem") String  queryItem,
                                                                     @Param("queryType")QueryType queryType) throws JsonProcessingException {
        TransactionReportResponse crs = new TransactionReportResponse();
        try{
            TransactionItemResponseDto  response = new TransactionItemResponseDto();
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);
//            TransactionItemResponseDto  response = isLinkingreference ? pst.GetStaticTransactionByLinkRef(linkingreference, dynamicAccountRepository, transactionRepository, fiRepository)
//                    : pst.GetStaticTransactionBySession(linkingreference, fiRepository);
            switch (queryType){
                case ACCOUNT_NO:
                case SYS_REF:
                case LINKING_REF:
                    response = ninePsbPst.GetStaticTransactionByLinkRef(queryItem, dynamicAccountRepository, transactionRepository,
                            fiRepository, queryType, balanceRepository, historyRepository);
                    break;
                case SESSION_ID:
                    response = ninePsbPst.GetStaticTransactionBySession(queryItem, fiRepository);
                    break;
            }
            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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

    @GetMapping(value = "/account/transactions")//
    public ResponseEntity<TransactionReportListResponse> AccountTransactionRecords(@Param("account_number") String  accountNumber,
                                                                      @Param("page_number") int  pageNumber,
                                                                    @Param("page_size") int  pageSize) throws JsonProcessingException {
        TransactionReportListResponse crs = new TransactionReportListResponse();
        try{
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);
            TransactionsListResponseDto  response = ninePsbPst.GetStaticTransactionByAccountNumber(accountNumber, pageNumber, pageSize, fiRepository);
            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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

    @PostMapping(value = "/payment-notification")//
    public ResponseEntity<CustomResponse> PaymentNotice(@RequestBody NotificationDto notificationDto) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
//            doDecrypt();
//            aesDeck();
//            decryptX();
            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), logRepository);
            ninePsbPst.NewPaymentNotification(notificationDto, transactionRepository, balanceRepository, historyRepository);

            crs.setStatus(200);
//            crs.setData("success");
            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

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


    @GetMapping(value = "/list-transactions")//
    public ResponseEntity<CustomResponse> GetTransactionList(@QueryParam("apply_filter") boolean applyStatus, @QueryParam("start_date")String startDate,
                                                                        @QueryParam("end_date")String endDate, @QueryParam("payment_status") boolean isPaid) throws JsonProcessingException {
        CustomResponse crs = new CustomResponse();
        try{
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);

            DateTime today = new DateTime();
            Date dateEnd = startDate == null ? today.toDate() : formatter.parse(endDate);
            Date dateStart = endDate == null ? today.minusMonths(3).toDate() : formatter.parse(startDate);

            System.out.println(startDate);
            System.out.println(dateEnd);

            ninePsbPst = new NinePayByTransferServiceImpl(merchantRepository, merchantId(context), null);
            List<PayByTransferLog> response = ninePsbPst.GetAllAccountTransations(transferPaymentRepository, new Timestamp(dateStart.getTime()), new Timestamp(dateEnd.getTime()), applyStatus, isPaid);
            crs.setStatus(200);
            crs.setData(response);
//            crs.setData("success");
            return new ResponseEntity<>(crs, HttpStatus.OK);

//        } catch (ServerErrorException e){
        } catch (HttpServerErrorException e){
            ObjectMapper mapper = new ObjectMapper();

            System.out.println("Errr" + e.getMessage());
            e.printStackTrace();
            crs.setStatus(400);
            crs.setMessage("Bad Request");
            crs.setErrorEessage(e.getMessage());
//            crs.setData(HandleServerErrror(e));
//            crs.setData("Server Error");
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

    private String doDecrypt() throws Exception {
//        String encryptedData = "x3XS45kKM2cgaSoLCNQn0Mxz1J2JcZrabgraHrKPOIUBRuWkkt4Br5fkHTPV6W37HSxty9nirj8wZeQc4HCtRxfJwDx8TGK/zKzewJJqg+o=";
//        String key = "MY MERCHANT KEY";
//        String iv = "MY MERCHANT IV";

        String encryptedData = "qzDXfhZEOQKjmRGAmRY5dDBjzljzrvkyhGjA+k0ZAKBMCQSeG13lXoGEki3yHb2mn5klkTs0IjH/93SE9gfOLxHSGhBEdJrvIkRq06pQ/CU=";
        String key = "9R8UN-BD?aTiQaG<";
        String iv = "3946711518535900";


        byte[] decoded = Base64.getDecoder().decode(encryptedData);
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] ivBytes = iv.getBytes(StandardCharsets.UTF_8);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
//        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(ivBytes);

        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, ivParameterSpec);
        byte[] decrypted = cipher.doFinal(decoded);

        String decryptedData = new String(decrypted, StandardCharsets.UTF_8);
        System.out.println(decryptedData);
        return decryptedData;
    }


    private long merchantId(HttpServletRequest context){
        return Long.parseLong(jwtTokenUtil.getAudienceFromToken(context.getHeader("Authorization").substring(7)));
    }

}
