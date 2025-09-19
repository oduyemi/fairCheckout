package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.VirtualAccountStatus;
import com.paysure.middlewarecheckout.logic.dto.ussd.*;
import com.paysure.middlewarecheckout.logic.service.UssdService;
import com.paysure.middlewarecheckout.model.main.AppLog;
import com.paysure.middlewarecheckout.model.main.BankShortCodes;
import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;
import com.paysure.middlewarecheckout.repository.ids.TokenRepository;
import com.paysure.middlewarecheckout.repository.main.*;
import net.bytebuddy.utility.RandomString;
import org.apache.commons.codec.binary.Hex;
import org.joda.time.DateTime;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

import static com.paysure.middlewarecheckout.logic.common.Helper.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;

public class UssdServiceImpl implements UssdService {
    private TransactionRepository transactionRepository;
    private MerchantRepository merchantRepository;
    private AppLogRepository logRepository;
    private String coralPublicKey;
    private String coral_base_url = "https://cgateweb.coralpay.com:567/api/v2/";
    // private String coral_base_url =
    // "https://testdev.coralpay.com/cgateproxy/api/v2";
    private String coralTokenPath = "cgatexx.txt";
    // private String coralTokenPath = "/var/checkout.service/cgatexx.txt";
    // private String coralTokenPath = "cgatexx.txt";
    // private String UserName = "fairsure";
    // private String Password = "0855080523@010#5";
    // private String TID = "1057FSU1";
    // private String MID = "1057FSU10000001";
    // UserName:
    // Password: 0855080523@010#5
    // TID: 1057FSU1
    // MID: 1057FSU10000001

    private String UserName = "fairsurepay";
    private String Password = "0600112423@002#4";
    private String TID = "4070FSU1";
    private String MID = "4070FSU10000001";
    private final TransactionRequestRepository transactionRequestRepository;

    // UserName: fairsurepay
    // Password: 0600112423@002#4
    // TID: 4070FSU1
    // MID: 4070FSU10000001
    // ENDPOINTS
    // InvokeReference
    // https://cgateweb.coralpay.com:567/api/v2/invokereference
    // StatusQuery
    // https://cgateweb.coralpay.com:567/api/v2/statusquery
    // Authentication
    // https://cgateweb.coralpay.com:567/api/v2/authentication
    // GetBank
    // https://cgateweb.coralpay.com:567/api/v2/getbanks

    // private String coral_base_url = "https://cgateweb.coralpay.com:567/api/v2/";
    // private String coralTokenPath = "cgatexx.txt";
    // private String UserName = "fairsure";
    // private String Password = "3105075723@009#6";
    // private String TID = "4033PYS1";
    // private String MID = "4033PYS10000001";
    private AuthResponse authResponse;
    private BaseRequestDetails baseRequestDetails;
    private long TIME = new Date().getTime() / 1000L;

    // private String paysurePrivateKey_coral;
    // private String paysurePrivateKey_coral_pass;

    public UssdServiceImpl(MerchantRepository merchantRepository, TransactionRepository transactionRepository,
            AppLogRepository logRepository, TransactionRequestRepository transactionRequestRepository)
            throws Exception {
        this.transactionRepository = transactionRepository;
        this.merchantRepository = merchantRepository;
        this.logRepository = logRepository;
        this.transactionRequestRepository = transactionRequestRepository;
        GetToken();
    }

    public UssdServiceImpl(TransactionRequestRepository transactionRequestRepository) throws Exception {
        GetToken();
        this.transactionRequestRepository = transactionRequestRepository;
    }

    private void GetToken() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        try {
            authResponse = mapper.readValue(decryptAES(readToken(coralTokenPath)), AuthResponse.class);

            if (DateTime().getTime() >= authResponse.ExpiresIn) {
                RefreshToken();
            }
            GenerateCoralSignature();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            RefreshToken();
        }
    }

    private void RefreshToken() throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        String endpoint = this.coral_base_url + "/authentication";

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(APPLICATION_JSON);
        HttpEntity<String> reqHttpEntity = new HttpEntity<String>(
                mapper.writeValueAsString(new AuthRequest(this.UserName, this.Password)), httpHeaders);

        System.out.println(reqHttpEntity);
        ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);
        if (response.getStatusCode() == HttpStatus.OK) {
            authResponse = mapper.readValue(response.getBody(), AuthResponse.class);
            if (authResponse.status.equalsIgnoreCase("SUCCESS")) {
                authResponse.ExpiresIn = new DateTime().plusDays(364).toDate().getTime();
                writeToken(encryptAES(mapper.writeValueAsString(authResponse)), coralTokenPath);
                GenerateCoralSignature();
            } else {
                System.out.println(authResponse.status);
                throw new Exception(authResponse.status);//
            }
        } else {
            throw new Exception("Error generating token");
        }
    }

    public UssdServiceImpl(TokenRepository tokenRepository, TransactionRequestRepository transactionRequestRepository) {
        this.transactionRequestRepository = transactionRequestRepository;
    }

    @Override
    public Object GenerateUssdCode(UssdDto ussd, MerchantVerResponse merchant, String trace,
            AppLogRepository logRepository) throws Exception {
        try {

            var checkMerReFree = transactionRequestRepository.findByMerchantTransactionRef(ussd.getReference());
            if (checkMerReFree.isPresent()) {
                throw new Exception("Duplicate transaction reference");
            }

            var refGen = new RandomString(10).nextString();
            String transRef = ussd.getReference() == null ? refGen : ussd.getReference();

            var checkReFree = transactionRequestRepository.findByTransactionRef(ussd.getReference());
            if (checkReFree.isEmpty()) {
                transactionRequestRepository
                        .save(new TransactionRequest(refGen, ussd.getReference(), ussd.getAmount(), merchant.getId()));
            }

            String endpoint = this.coral_base_url + "/InvokeReference";

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setBearerAuth(authResponse.Token);
            httpHeaders.setContentType(APPLICATION_JSON);

            var ussdObject = new GenerateUssdCodeRequest(ussd.getAmount(), trace + "_" + transRef,
                    ussd.getBankCode(), merchant.getName(), baseRequestDetails);

            var reqJson = ObjectToJson(ussdObject);

            // byte[] publicKeyByte =
            // CoralHelper.getKeyFileContentAsByteArray(this.coralPublicKey);
            // String encryptedPayload = PGPEncryption.encryptRequest(reqJson,
            // publicKeyByte).toUpperCase();
            HttpEntity<String> reqHttpEntity = new HttpEntity<String>(reqJson, httpHeaders);

            System.out.println(reqHttpEntity);

            ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);

            System.out.println(response.getStatusCode());
            System.out.println(response);
            ObjectMapper mapper = new ObjectMapper();
            logRepository.save(new AppLog(merchant.getId(), ussd.getReference(), transRef, null, "USSDReq",
                    "CoralPay", mapper.writeValueAsString(ussd), response.getStatusCode().toString(),
                    mapper.writeValueAsString(response.getBody())));
            // System.out.println(response.getBody());
            if (response.getStatusCode() == HttpStatus.OK) {
                // ObjectMapper mapper = new ObjectMapper();
                var ussdCode = mapper.readValue(response.getBody(), CoralResponse.class);
                if (Objects.equals(ussdCode.ResponseHeader.ResponseCode, "00")) {
                    var responseDetails = ussdCode.ResponseDetails;
                    return new UssdResponse(responseDetails.Reference, responseDetails.UssdString,
                            responseDetails.Amount,
                            responseDetails.TransactionId);
                }
                throw new Exception(ussdCode.ResponseHeader.ResponseMessage);
            }
            throw new Exception();
            // return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object VerifyUssdTransaction(UssdStatusDto transDetails,
            MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception {
        try {

            String endpoint = this.coral_base_url + "/statusquery";

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setBearerAuth(authResponse.Token);
            httpHeaders.setContentType(APPLICATION_JSON);

            var ussdObject = new VerifyUssdStatusRequest(transDetails.getAmount(), transDetails.getCodeReference(),
                    baseRequestDetails);

            var reqJson = ObjectToJson(ussdObject);

            // byte[] publicKeyByte =
            // CoralHelper.getKeyFileContentAsByteArray(this.coralPublicKey);
            // String encryptedPayload = PGPEncryption.encryptRequest(reqJson,
            // publicKeyByte).toUpperCase();
            HttpEntity<String> reqHttpEntity = new HttpEntity<String>(reqJson, httpHeaders);

            System.out.println(reqHttpEntity);
            ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);

            System.out.println(response.getStatusCode());
            System.out.println(response);
            // System.out.println(response.getBody());

            if (response.getStatusCode() == HttpStatus.OK) {
                ObjectMapper mapper = new ObjectMapper();
                var ussdCode = mapper.readValue(response.getBody(), CoralpayNotificationDto.class);
                if (Objects.equals(ussdCode.ResponseCode, "00")) {
                    var paysureRef = new RandomString(15).nextString();
                    CoralPayPaymentNotificationHandler(ussdCode, null, balanceRepository,
                            historyRepository, paysureRef);
                    return new VirtualAccountStatus(true, ussdCode.ResponseMessage, ussdCode.Amount, paysureRef);
                }
                if (Objects.equals(ussdCode.ResponseCode, "09")) {
                    return new VirtualAccountStatus(true,
                            ussdCode.ResponseMessage == null ? "Payment Pending" : ussdCode.ResponseMessage,
                            ussdCode.Amount, "");
                }
                throw new Exception(ussdCode.ResponseMessage);
            }
            throw new Exception();
            // return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public void NewCoralPayPaymentNotification(CoralpayNotificationDto payload, FIRepository fiRepository,
            MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository,
            TransactionRepository transactionRepository) throws Exception {

        CoralPayPaymentNotificationHandler(payload, fiRepository, balanceRepository,
                historyRepository, new RandomString(15).nextString());

    }

    @Override
    public void UpdateUssdBanks(UssdFIRepository ussdFiRepository) throws Exception {
        try {

            String endpoint = this.coral_base_url + "/getbanks";

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setBearerAuth(authResponse.Token);
            httpHeaders.setContentType(APPLICATION_JSON);

            HttpEntity<String> reqHttpEntity = new HttpEntity<String>(null, httpHeaders);

            System.out.println(reqHttpEntity);

            // ResponseEntity<UssdBanks> response = restTemplate.exchange(endpoint,
            // HttpMethod.GET, reqHttpEntity, UssdBanks.class);
            ResponseEntity<String> response = restTemplate.exchange(endpoint, HttpMethod.GET, reqHttpEntity,
                    String.class);

            System.out.println(response.getStatusCode());
            System.out.println(response);
            // System.out.println(response.getBody());
            if (response.getStatusCode() == HttpStatus.OK) {
                ObjectMapper mapper = new ObjectMapper();
                var ussdBankResponse = mapper.readValue(response.getBody(), UssdBankItem[].class);
                List<BankShortCodes> banks = new LinkedList<>();
                System.out.println(response.toString());
                for (UssdBankItem bank : ussdBankResponse) {
                    System.out.println(bank.toString());
                    var checker = ussdFiRepository.findByCode(bank.BankCode);
                    if (checker.isEmpty()) {
                        banks.add(new BankShortCodes(bank.BankName, bank.BankCode));
                    } else {
                        var existing = checker.get();
                        if (!Objects.equals(existing.getBank(), bank.BankName)) {
                            existing.setBank(bank.BankName);
                            ussdFiRepository.save(existing);
                        }
                    }
                }
                ussdFiRepository.saveAll(banks);
                return;
            }
            throw new Exception();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

    }

    @Override
    public List<UssdBankItem> ListUssdBanks(UssdFIRepository ussdFiRepository) {
        return ussdFiRepository.findShortCodes();
    }

//     @Override
//     public Object RequestUssdRefund(UssdReversalDto ussd) throws Exception {

//         try {
//             // Retrieve transaction from logRepository using requestId
//             Optional<AppLog> transactionLogOpt = logRepository.findByRequestId(ussd.getRequestId());
            
//             if (transactionLogOpt.isEmpty()) {
//                 throw new Exception("Transaction not found for Request ID: " + ussd.getRequestId());
//             }

//             AppLog transactionLog = transactionLogOpt.get();

//             // Validate if transaction was successful
//             if (!transactionLog.getResponseCode().equals("00")) {
//                 throw new Exception("Transaction was not successful, refund cannot be processed.");
//             }

//             // Extract merchantId and transactionId from log
//             long merchantId = transactionLog.getMerchant_id();
//             String transactionId = transactionLog.getTransactionId();

//             // Prepare refund request payload
//             String endpoint = this.coral_base_url + "/refund";
//             RestTemplate restTemplate = new RestTemplate();
//             HttpHeaders httpHeaders = new HttpHeaders();
//             httpHeaders.setBearerAuth(authResponse.Token);
//             httpHeaders.setContentType(APPLICATION_JSON);

//             var ussdObject = new UssdRefundRequest(
//                     ussd.getAmount(),
//                     transactionId, // Use transactionId from log
//                     ussd.getCodeReference(),
//                     baseRequestDetails
//             );

//             var reqJson = ObjectToJson(ussdObject);
//             HttpEntity<String> reqHttpEntity = new HttpEntity<>(reqJson, httpHeaders);
//             System.out.println(reqHttpEntity);

//             // Send refund request
//             ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);

//             System.out.println(response.getStatusCode());
//             System.out.println(response);

//             if (response.getStatusCode() == HttpStatus.OK) {
//                 ObjectMapper mapper = new ObjectMapper();
//                 var ussdCode = mapper.readValue(response.getBody(), CoralRefundResponse.class);

//                 if (Objects.equals(ussdCode.ResponseHeader.ResponseCode, "00")) {
//                     return response.getBody();
//                 }
//                 throw new Exception(ussdCode.ResponseHeader.ResponseMessage);
//             }
//             throw new Exception("Refund request failed.");
//         } catch (Exception e) {
//             e.printStackTrace();
//             throw new Exception(e.getMessage());
//         }
// }



//     @Override
//     public Object RequestUssdRefund(UssdReversalDto ussd) throws Exception {
//     try {
//         // Search for the transaction using the requestId
//         var transaction = transactionRepository.findByTransactionRef(ussd.getTransactionRef())
//                 .orElseThrow(() -> new Exception("Transaction not found"));

//         // Check if the transaction is successful
//         if (!"SUCCESS".equals(transaction.getStatus())) {
//             throw new Exception("Transaction is not successful");
//         }

//         // Retrieve the merchantID and transactionID from the logRepository
//         var logEntry = logRepository.findByTransactionRef(ussd.getTransactionRef())
//                 .orElseThrow(() -> new Exception("Log entry not found"));

//         String endpoint = this.coral_base_url + "/refund";

//         RestTemplate restTemplate = new RestTemplate();
//         HttpHeaders httpHeaders = new HttpHeaders();
//         httpHeaders.setBearerAuth(authResponse.Token);
//         httpHeaders.setContentType(APPLICATION_JSON);

//         var ussdObject = new UssdRefundRequest(ussd.getAmount(), ussd.getTransactionRef(),
//                 ussd.getCodeReference(), baseRequestDetails);

//         var reqJson = ObjectToJson(ussdObject);
//         HttpEntity<String> reqHttpEntity = new HttpEntity<>(reqJson, httpHeaders);

//         System.out.println(reqHttpEntity);

//         ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);

//         System.out.println(response.getStatusCode());
//         System.out.println(response);

//         if (response.getStatusCode() == HttpStatus.OK) {
//             ObjectMapper mapper = new ObjectMapper();
//             var ussdCode = mapper.readValue(response.getBody(), CoralRefundResponse.class);
//             if (Objects.equals(ussdCode.ResponseHeader.ResponseCode, "00")) {
//                 var responseDetails = ussdCode.RefundDetails;
//                 return new UssdResponse(responseDetails.Reference, responseDetails.UssdString,
//                         responseDetails.Amount, responseDetails.TransactionId);
//             }
//             throw new Exception(ussdCode.ResponseHeader.ResponseMessage);
//         }
//         throw new Exception();
//     } catch (Exception e) {
//         e.printStackTrace();
//         throw new Exception(e.getMessage());
//     }
// }

    @Override
    public Object RequestUssdRefund(UssdReversalDto ussd) throws Exception {
        try {

            String endpoint = this.coral_base_url + "/refund";

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setBearerAuth(authResponse.Token);
            httpHeaders.setContentType(APPLICATION_JSON);

            var ussdObject = new UssdRefundRequest(ussd.getAmount(), ussd.getTransactionRef(),
                    ussd.getCodeReference(), baseRequestDetails);

            var reqJson = ObjectToJson(ussdObject);

            // byte[] publicKeyByte =
            // CoralHelper.getKeyFileContentAsByteArray(this.coralPublicKey);
            // String encryptedPayload = PGPEncryption.encryptRequest(reqJson,
            // publicKeyByte).toUpperCase();
            HttpEntity<String> reqHttpEntity = new HttpEntity<String>(reqJson, httpHeaders);

            System.out.println(reqHttpEntity);

            ResponseEntity<String> response = restTemplate.postForEntity(endpoint, reqHttpEntity, String.class);

            System.out.println(response.getStatusCode());
            System.out.println(response);
            // System.out.println(response.getBody());
            if (response.getStatusCode() == HttpStatus.OK) {
                ObjectMapper mapper = new ObjectMapper();
                var ussdCode = mapper.readValue(response.getBody(), CoralRefundResponse.class);
                if (Objects.equals(ussdCode.ResponseHeader.ResponseCode, "00")) {
                    var responseDetails = ussdCode.RefundDetails;
                    return response.getBody();
                }
                throw new Exception(response.getBody());
            }
            throw new Exception();
            // return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage());
        }
    }

    public void CoralPayPaymentNotificationHandler(CoralpayNotificationDto payload, FIRepository fiRepository,
            MerchantBalanceRepository balanceRepository,
            BalanceHistoryRepository historyRepository, String payRef) throws Exception {
        try {

            System.out.println("trying to save");
            // String privKeyPath = this.paysurePrivateKey_coral;
            //// String privKeyPath = "ercas_coralpay_priv_key.txt";
            // byte[] ercasPrivateKeyByte =
            // CoralHelper.getKeyFileContentAsByteArray(privKeyPath);
            // String res = PGPEncryption.decryptResponseString(payload,
            // ercasPrivateKeyByte, this.paysurePrivateKey_coral_pass);
            // System.out.println(res);

            // ObjectMapper mapper = new ObjectMapper();
            // CoralpayNotificationDto cpnd = mapper.readValue(res,
            // CoralpayNotificationDto.class);
            this.TIME = payload.TimeStamp;
            GenerateCoralSignature();
            if (!Objects.equals(payload.MerchantId, baseRequestDetails.MerchantId)) {
                System.out.println("Check success MId");
                return;
            }
            if (!Objects.equals(payload.TerminalId, baseRequestDetails.TerminalId)) {
                System.out.println("Check success TId");
                return;
            }
            System.out.println("payload: " + payload.Signature + " ----- local: " + baseRequestDetails.Signature);
            if (!Objects.equals(payload.Signature, baseRequestDetails.Signature)) {
                System.out.println("payload: " + payload.Signature + " ----- local: " + baseRequestDetails.Signature);
                System.out.println("Check success Sign");
                // return;
            }
            ;

            System.out.println("Check success");

            ObjectMapper mapper = new ObjectMapper();
            logRepository.save(new AppLog(0, null, null, null, "WEBHOOK",
                    "CoralPay", mapper.writeValueAsString(payload), null, null));

            String[] merTraceSplit = payload.TraceId.split("_");
            // if(merTraceSplit[0].equals("RLZYLPWUDWSAUGGYJEJE")) merTraceSplit[0] =
            // "EJXVHJWNXSPYNW4XBFR2"; //"7AXSCCY8R3HABAN14QP7";
            if (merTraceSplit[0].equals("EJXVHJWNXSPYNW4XBFR2"))
                merTraceSplit[0] = "7AXSCCY8R3HABAN14QP7";
            var merchantByTrace = merchantRepository.findByProductionPublicKey("LIVE_" + merTraceSplit[0])
                    .orElseThrow();

            var pendingItem = transactionRequestRepository.findByTransactionRef(merTraceSplit[1]).orElse(null);

            BigDecimal confirmedAmount = payload.Amount;
            TransactionItem ti = new TransactionItem();
            // ti.setAmount(cardPay.getAmountPaid());
            // ti.setTotalAmount(cardPay.getTotalAmount());
            // ti.setAmount(authOtpResBody.getAmount());
            ti.setTotalAmount(confirmedAmount);
            ti.setStatus("SUCCESS");
            ti.setCustomerEmail("");
            ti.setCustomerPhone(payload.CustomerMobile);
            ti.setCustomerName(payload.CustomerId);
            ti.setNarration("USSD");
            ti.setMerchantId(merchantByTrace.getId());/// capture merchant id here
            ti.setMerchantTransactionRef(merTraceSplit[1]);
            ti.setTransactionId(payload.TransactionId);//
            ti.setTransactionRef(payload.TransactionId);

            ti.setPaysureRef(payRef);
            ti.setEnabler("CoralPay");
            ti.setChannel("USSD");
            ti.setProcessorId(payload.Reference);
            ti.setStatusSettle(false);
            ti.setCreatedDate(DateTime());
            ti.setTransactionDate(new DateTime(payload.TimeStamp).toString());
            // ti.setSourceBank(getFinInstName(cpnd.getInstitutionCode(), fiRepository));
            ti.setSourceBank(payload.BankName);
            //
            // if (mer.isApplyDefaultCharge())
            // {
            // var defaultPercentFee = (5 / 100) * confirmedAmount;
            // iswTransactionItem.Fee = _notificationSettings.IsDefaultFeePercent ?
            // defaultPercentFee <= mer.MaxFeeAmount ? defaultPercentFee : mer.MaxFeeAmount
            // : decimal.Parse(_notificationSettings.DefaultFee);
            // iswTransactionItem.FeeBearer = mer.FeeBearer;
            // iswTransactionItem.CardProcessingFee =
            // decimal.Parse(_notificationSettings.DefaultCardFee);
            // iswTransactionItem.CardProcessingFeeBearer = mer.CardFeeBearer;
            // }
            // else
            // {
            //
            // var percentFee = ((mer.getCharge().divide(new BigDecimal(100), 2)).multiply(
            // confirmedAmount));//
            //// ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <=
            // mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
            // ti.setFeeAmount(mer.isApplyChargeByPercent() ?
            // BigDecimal.valueOf(Math.min(percentFee.doubleValue(), mer.getMaxCharge())) :
            // mer.getCharge());
            // ti.setFeeBearer(mer.getFeeBearer());
            // ti.setCardFeeAmount(mer.getCardCharge());
            // ti.setCardFeeBearer(mer.getCardFeeBearer());

            ti.setFeeAmount(new BigDecimal(0));
            ti.setFeeBearer(null);
            ti.setCardFeeAmount(new BigDecimal(0));
            ti.setCardFeeBearer(null);
            // }
            ti.setAmount(confirmedAmount.subtract((ti.getFeeAmount().add(ti.getCardFeeAmount()))));

            if (pendingItem != null) {
                pendingItem.setCompleted(true);
                pendingItem.setUpdatedDate(DateTime());
                // pendingItem.setSuccessful(Objects.equals(transactionStatus.getResponseCode(),
                // "00"));
                pendingItem.setSuccessful(true);
                transactionRequestRepository.save(pendingItem);

                ti.setMerchantTransactionRef(pendingItem.getMerchantTransactionRef());
            }

            transactionRepository.save(ti);

            var mer = new MerchantVerResponse();
            mer.setWebHook(merchantByTrace.getWebHook());
            mer.setLive(true);
            var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, mer,
                    null);
            cerditMer.CreditMerchant(ti);

            //
            // String keyPathErcas = this.coralPublicKey;
            //
            // var noticeRes = new CoralPayResponseDto("00", "Successful");
            //
            //
            // ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            // String resJson = ow.writeValueAsString(noticeRes);
            //
            // byte[] pubKey = CoralHelper.getKeyFileContentAsByteArray(keyPathErcas);
            // return PGPEncryption.encryptRequest(resJson, pubKey);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("");
        }
    }

    private void GenerateCoralSignature() throws NoSuchAlgorithmException {
        // MerchantId+TerminalId+TimeStamp+Key
        var signData = MID + TID + TIME + authResponse.Key;
        MessageDigest createHash = MessageDigest.getInstance("SHA-256");
        createHash.update(signData.getBytes());
        byte[] digIt = createHash.digest();

        // StringBuilder stringBuffer = new StringBuilder();
        // for (byte bytes : digIt) {
        //// stringBuffer.append(String.format("%02x", bytes & 0xff));
        // stringBuffer.append(String.format("%02X", bytes & 0XFF));
        //// stringBuffer.append(bytes);
        // }
        //
        //
        //// return signKey.toString().toUpperCase(Locale.ROOT);
        //// return stringBuffer.toString().toUpperCase();
        // return String.valueOf(stringBuffer);

        baseRequestDetails = new BaseRequestDetails(TID, MID, TIME, Hex.encodeHexString(digIt));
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
            // writeMsg.append("-- \\r\\n");
            // writeMsg.append(String.valueOf(DateTime())).append("\\r\\n");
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
