package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.coralTransfer.AccountPaymentStatus;
import com.paysure.middlewarecheckout.logic.dto.coralTransfer.GenerateAccount;
import com.paysure.middlewarecheckout.logic.dto.coralTransfer.TransRequestHeader;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.AccountResponseDto;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.GenerateAccountRequest;
import com.paysure.middlewarecheckout.logic.dto.wema.*;
import com.paysure.middlewarecheckout.logic.service.CoralPayTransferService;
import com.paysure.middlewarecheckout.model.main.*;
import com.paysure.middlewarecheckout.repository.main.*;
import net.bytebuddy.utility.RandomString;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;
import static com.paysure.middlewarecheckout.logic.common.Helper.ObjectToJson;
import static org.springframework.http.MediaType.APPLICATION_JSON;

public class CoralPayTransferServiceImpl implements CoralPayTransferService {

    private MerchantRepository merchantRepository;
    private AppLogRepository logRepository;
    private long merchantId;
    private TransRequestHeader coralReqHeader;
    private String ClientId = "4008946DFETPS095";
    private String ClientUserName = "FairSure_User";
    private String ClientPassword = "9ET$T09GL4I#L#@D&8^0G$$&OFGX?JX";
    public CoralPayTransferServiceImpl(MerchantRepository merchantRepository, long merchantId, AppLogRepository logRepository) {
        this.merchantRepository = merchantRepository;
        this.merchantId = merchantId;
        this.logRepository = logRepository;
        this.coralReqHeader = new TransRequestHeader(ClientId, "Bank Transfer");
    }

    @Override
    public Object GenerateNewAccount(GenerateAccountRequest generateAccountRequest) {
        return null;
    }

    @Override
    public Object AccountEnquiry(VerifyAccountDto verifyAccountDto, WemaPermAccountRepository permAccountRepository, WemaTempAccountRepository wemaTempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) {

        var temporarayAccountLimit = wemaPermGenRepository.findById(2).orElseThrow();
        if (Long.parseLong(verifyAccountDto.getAccountnumber()) >= temporarayAccountLimit.getStart()
                && Long.parseLong(verifyAccountDto.getAccountnumber()) <= temporarayAccountLimit.getEnd()){
            var findAccount = wemaTempAccountRepository.findByAccountNumber(verifyAccountDto.getAccountnumber());

            if (findAccount == null) {
                return new VerifyAccountResponseDto("", "07", "Account not found");
            }
            return new VerifyAccountResponseDto(findAccount.getAccountName(), "00", "Success");

        } else {
            var findAccount = permAccountRepository.findByAccountNumber(verifyAccountDto.getAccountnumber());

            if (findAccount == null) {
                return new VerifyAccountResponseDto("", "07", "Account not found");
            }
            return new VerifyAccountResponseDto(findAccount.getAccountName(), "00", "Success");
        }
    }

    @Override
    public Object NewTransactionNotification(WemaNotification notification, TransactionRepository transactionRepository,
                                             WemaPermAccountRepository wemaPermAccountRepository, MerchantBalanceRepository balanceRepository,
                                             BalanceHistoryRepository historyRepository, WemaTempAccountRepository wemaTempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception {
        try{

            ObjectMapper mapper = new ObjectMapper();
            logRepository.save(new AppLog(0, null, null, null, "WEBHOOK",
                    "Wema", mapper.writeValueAsString(notification), null, null));
            var isTemAccount = false;
            WemaTempAccount customerTempAcc = new WemaTempAccount();
            WemaPemAccount customerAcc = new WemaPemAccount();

            Merchant merchant = new Merchant();

            String transRef = new RandomString(15).nextString();

            var temporarayAccountLimit = wemaPermGenRepository.findById(2).orElseThrow();

            if (Long.parseLong(notification.getCraccount()) >= temporarayAccountLimit.getStart()
                    && Long.parseLong(notification.getCraccount()) <= temporarayAccountLimit.getEnd()){
                isTemAccount = true;

                customerTempAcc = wemaTempAccountRepository.findByAccountNumber(notification.getCraccount());

                customerTempAcc.setPaid(true);
                customerTempAcc.setAmountPaid(BigDecimal.valueOf(Double.parseDouble(notification.getAmount())).add(new BigDecimal(0)));
                customerTempAcc.setUpdatedDate(DateTime());
                customerTempAcc.setCustomerName(notification.getOriginatorname());
                customerTempAcc.setTransactionDate(DateTime());

                System.out.println(customerTempAcc.getMerchant().getId());

                merchant = merchantRepository.findById(customerTempAcc.getMerchant().getId()).orElseThrow();

            } else {

                customerAcc =  wemaPermAccountRepository.findByAccountNumber(notification.getCraccount());

                var previousBalance = customerAcc.getBalance() == null ? 0 : customerAcc.getBalance().doubleValue();
                customerAcc.setPreviousBalance(BigDecimal.valueOf(previousBalance));
                customerAcc.setBalance(BigDecimal.valueOf(previousBalance + Double.parseDouble(notification.getAmount())));
                customerAcc.setUpdatedDate(DateTime());

                System.out.println(customerAcc.getMerchant().getId());

                merchant = merchantRepository.findById(customerAcc.getMerchant().getId()).orElseThrow();
            }

//            Merchant mer = merchantRepository.findByApiApp(getToken());
//            Merchant mer = merchantRepository.findById(customerAcc.getMerchant().getId()).orElse(null);
//            assert mer != null;
//            System.out.println(mer.getId());
            TransactionItem ti = new TransactionItem();
//                    ti.setAmount(cardPay.getAmountPaid());
//                    ti.setTotalAmount(cardPay.getTotalAmount());
//                    ti.setAmount(authOtpResBody.getAmount());
            ti.setTotalAmount(BigDecimal.valueOf(Double.parseDouble(notification.getAmount())));
            ti.setStatus("SUCCESS");
            ti.setCustomerEmail(notification.getOriginatoraccountnumber()+"@coralpay.mail");
            ti.setCustomerPhone(notification.getOriginatoraccountnumber());
            ti.setCustomerName(notification.getOriginatorname());
//                    ti.setNarration(cardPayOtp.getPaymentDesc());
            ti.setNarration(notification.getNarration());
            ti.setMerchantId(merchant.getId());
            ti.setMerchantTransactionRef(notification.getPaymentreference());
            ti.setTransactionId(notification.getSessionid());//
            ti.setTransactionRef(notification.getPaymentreference());
            ti.setPaysureRef(transRef);
            ti.setEnabler("WEMA");
            ti.setProcessorId("WEMA");
            ti.setChannel("Transfer");
            ti.setStatusSettle(false);
            ti.setCreatedDate(DateTime());
            ti.setSourceBank(notification.getBankname());
            ti.setTransactionDate(DateTime().toString());
//                        var percentFee = ((mer.getCharge() / 100) * Double.parseDouble(amountPaid));
//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <= mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? Math.min(percentFee, mer.getMaxCharge()) : mer.getCharge());
            ti.setFeeAmount(new BigDecimal(0));
            ti.setFeeBearer(null);
//                    }
            ti.setAmount(BigDecimal.valueOf(Double.parseDouble(notification.getAmount())));

            try {
                transactionRepository.save(ti);
                if(isTemAccount)
                    wemaTempAccountRepository.save(customerTempAcc);
                else
                    wemaPermAccountRepository.save(customerAcc);

                transactionRepository.save(ti);
                var mer = new MerchantVerResponse();
                mer.setWebHook(merchant.getWebHook());
                mer.setLive(true);
                var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, mer, customerAcc);
                cerditMer.CreditMerchant(ti);
            } catch (Exception e){
                System.out.println(e.getMessage());
                throw new Exception(e.getMessage());
            }

            return new WemaNotificationResponse(transRef, "00", "Success");

        } catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object TransactionQuery(TransactionQueryRequest queryRequest) {
        return null;
    }

    @Override
    public Object GenerateNewTempAccount(GenerateWemaAccountRequest payReq,
                                         WemaTempAccountRepository tempAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception {
        try{

            var reqId = new RandomString(15).nextString();
            var newCoralAccount = new GenerateAccount(this.coralReqHeader, payReq.getCustomerId(), reqId, payReq.getAmount());
            var accountGen = coralTransferPostReq(newCoralAccount, "http://sandbox1.coralpay.com:8080/paywithtransfer/moneytransfer/apis/dynamicAccount");

//            var merchant = merchantRepository.findById(merchantId).orElseThrow();
//            var newAccount =  tempAccountRepository.save(new WemaTempAccount(
//                    payReq.getCustomerId(),
//                    "",
//                    "Wema Bank",
//                    BigDecimal.valueOf(Double.parseDouble(payReq.getAmount())),
//                    payReq.getRequestId(),
//                    reqId,
//                    merchant,
//                    null,
//                    null,
//                    null));
//
////            return new JSONObject(ObjectToJson(newAccount));
//            var res = new AccountResponseDto();
//            res.setAccount_number(newAccount.getAccountNumber());
//            res.setBank(newAccount.getBank());
//            res.setName(newAccount.getAccountName());
//            return res;
            return accountGen;
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object GenerateNewPermAccount(GenerateAccountRequest payReq,
                                         WemaPermAccountRepository permAccountRepository, IdWemaPermGenRepository wemaPermGenRepository) throws Exception {
        try{
            System.out.println(merchantId);
            var lastIdOpt = wemaPermGenRepository.findByMerchantId(merchantId);
//            var lastId = new IdWemaPermGen();
//            lastId = lastIdOpt.orElseGet(() -> wemaPermGenRepository.save(new IdWemaPermGen(1, 0, "856")));
            if(lastIdOpt.isEmpty()) throw new Exception("Invalid Account block");
            var lastId = lastIdOpt.get();
            if(lastId.getLastIns() == lastId.getEnd()) throw new Exception("Account block exhausted");
//            var count = permAccountRepository.count();
            var newAccount =  permAccountRepository.save(new WemaPemAccount(payReq.getName(), getAccountNumber(lastId, merchantId), "Wema Bank", payReq.getRequestId(),
                    merchantRepository.findById(merchantId).orElseThrow(), DateTime()));
            lastId.setLastIns(lastId.getLastIns()+1);
            wemaPermGenRepository.save(lastId);
//            return new JSONObject(ObjectToJson(newAccount));
            var res = new AccountResponseDto();
            res.setAccount_number(newAccount.getAccountNumber());
            res.setBank(newAccount.getBank());
            res.setName(newAccount.getAccountName());
            return res;
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }


    @Override
    public Object TempAccountStatus(String account, WemaTempAccountRepository wemaTempAccountRepository) throws Exception {


        var ratedOpt = wemaTempAccountRepository.findByAccountNumberAndIsPaid(account, true).orElseThrow();

        var reqId = new RandomString(15).nextString();
        var newCoralAccount = new AccountPaymentStatus(this.coralReqHeader, ratedOpt.getReference());
        var accountGen = coralTransferPostReq(newCoralAccount, "http://sandbox1.coralpay.com:8080/paywithtransfer/moneytransfer/apis/getTransactionDetails");

//        var ratedOpt = wemaTempAccountRepository.findByAccountNumberAndIsPaid(account, true);
//        if (ratedOpt.isPresent()) {
//            System.out.println(ratedOpt.get().toString());
//            var ret = ratedOpt.get();
//            return  new VirtualAccountStatus(ret.isPaid(), "", ret.getAmountPaid(), ret.getAccountNumber());
//        }
//        throw new Exception("Payment pending");

        return accountGen;
    }

    private String getAccountNumber(IdWemaPermGen l, long merchantId) {
//        return "856"+(String.format("%07d", l.getLastIns()+1));
        return "737"+(String.format("%07d", l.getLastIns()+l.getStart()+1));
    }

    private String coralTransferPostReq(Object reqObject, String url) throws Exception {

//        String endpoint = this.coral_transfer_base_url + "/InvokeReference";

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBasicAuth(ClientUserName, ClientPassword);
        httpHeaders.add("", "");
        httpHeaders.setContentType(APPLICATION_JSON);


        var reqJson = ObjectToJson(reqObject);



//            byte[] publicKeyByte = CoralHelper.getKeyFileContentAsByteArray(this.coralPublicKey);
//            String encryptedPayload = PGPEncryption.encryptRequest(reqJson, publicKeyByte).toUpperCase();
        HttpEntity<String> reqHttpEntity = new HttpEntity<String>(reqJson
                , httpHeaders);

        System.out.println(reqHttpEntity);

        ResponseEntity<String> response = restTemplate.postForEntity(url, reqHttpEntity, String.class);

        System.out.println(response.getStatusCode());
        System.out.println(response);
//            System.out.println(response.getBody());
        if (response.getStatusCode() == HttpStatus.OK){
            return response.getBody();
        }
        throw new Exception();
    }
}
