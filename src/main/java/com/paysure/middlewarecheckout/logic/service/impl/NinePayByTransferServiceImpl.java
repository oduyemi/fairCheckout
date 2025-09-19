package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.*;
import com.paysure.middlewarecheckout.logic.dto.ninePsb.TransactionItem;
import com.paysure.middlewarecheckout.logic.service.NinePayByTransferService;
import com.paysure.middlewarecheckout.model.main.*;
import com.paysure.middlewarecheckout.repository.main.*;
import jakarta.ws.rs.core.Request;
import jakarta.ws.rs.core.Response;
import net.bytebuddy.utility.RandomString;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.ZoneId;
import java.util.*;

import static com.paysure.middlewarecheckout.logic.common.Helper.*;

public class NinePayByTransferServiceImpl implements NinePayByTransferService {
    private AppLogRepository logRepository;

//    private String baseUrl = "https://baasstaging.9psbapi.com/vmw-api/v1/merchant/";
//    private String pubKey = "pubs_ZfQXmVBVnH9NNMxwXUPrdwhkCU72gMbeBNt";
//    private String privKey = "prvs_eZsgJ6eL2JYj8YUMkAyLnrMYF9RQHbH65bp";
//

    private String baseUrl = "https://baas.9psbapi.com/vmw-api/v1/merchant/";
    private String pubKey = "lpk_UALwNYCzKi6mSVeGT9X47r1b8Fo2qJ";
    private String privKey = "spk_nDGzpwF29yhckEqXPBt1SRhvUla5jm";


    private String transRef = new RandomString(15).nextString();

    private MerchantRepository merchantRepository;

    public NinePayByTransferServiceImpl(MerchantRepository merchantRepository, long merchantId, AppLogRepository logRepository) {
        this.merchantRepository = merchantRepository;
        this.logRepository = logRepository;
    }

    @Override
    public Object GenerateDynamic(GenerateAccountRequest dynamicAccount, DynamicAccountRepository dynamicAccountRepository) throws Exception {
        try {


            Merchant us = merchantRepository.findByApiApp(getToken());

            var duration = new ExpiryTime();
            duration.setHours(dynamicAccount.getHours());

            var customerAccount = new CustomerAccount();
            customerAccount.setName(dynamicAccount.getName());
            customerAccount.setType(dynamicAccount.getAccountType());
            customerAccount.setExpiry(duration);

            var order = new OrderDetials();
            order.setAmount(dynamicAccount.getAmount());
            order.setCountry("NG");
            order.setCurrency("NGN");
            order.setDescription(dynamicAccount.getDescription());

            var transRef = new TransactionRef();
            transRef.setReference(this.transRef);

            var customer = new CustomerDetails();
            customer.setAccount(customerAccount);

            var genAcc = new GenerateAccount();
            genAcc.setCustomer(customer);
            genAcc.setOrder(order);
            genAcc.setTransaction(transRef);

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }


            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(genAcc);
            HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);

            System.out.println(request);

            var res = restTemplate.postForEntity(this.baseUrl + "account/generate", request, DynamicAccountGenerate.class);
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "S20")) {
                var resBody = res.getBody();
                System.out.println(res);
                System.out.println(res.getBody().toString());
                System.out.println("saving needed");
                var retRes = new AccountResponseDto();
                retRes.setAccount_number(resBody.getCustomer().getAccount().getNumber());
                retRes.setName(resBody.getCustomer().getAccount().getName());
                retRes.setBank(resBody.getCustomer().getAccount().getBank());
                retRes.setAccountType(resBody.getCustomer().getAccount().getType());
                retRes.setLinkingreference(resBody.getTransaction().getLinkingreference());
                retRes.setRequestId(dynamicAccount.getRequestId());

                var currExt = resBody.getCustomer().getAccount().getExpiry();
                ZoneId nigeriaZoneId = ZoneId.of("Africa/Lagos");
                currExt.setDate(doTimeZoneChange(currExt.getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")));
                retRes.setExpiry(currExt);


                var newDynamicAccount = new DynamicAccount();
//                retRes.getName(), retRes.getAccount_number(), retRes.getBank(),
//                        retRes.getRequestId(), retRes.getLinkingreference(), us, dynamicAccount.getAmount(), dynamicAccount.getCustomer().getName(),
//                        dynamicAccount.getCustomer().getPhone(), dynamicAccount.getCustomer().getEmail());
                newDynamicAccount.setAccountName(retRes.getName());
                newDynamicAccount.setAccountNumber(retRes.getAccount_number());
                newDynamicAccount.setBank(retRes.getBank());
                newDynamicAccount.setRequestId(retRes.getRequestId());
                newDynamicAccount.setReference(resBody.getTransaction().getReference());
                newDynamicAccount.setLinkingReference(retRes.getLinkingreference());
                newDynamicAccount.setMerchant(us);
                newDynamicAccount.setAmountRaised(BigDecimal.valueOf(Double.parseDouble(dynamicAccount.getAmount())));
                newDynamicAccount.setCustomerName(dynamicAccount.getCustomer().getName());
                newDynamicAccount.setCustomerPhone(dynamicAccount.getCustomer().getPhone());
                newDynamicAccount.setCustomerEmail(dynamicAccount.getCustomer().getEmail());
                newDynamicAccount.setCreatedDate(DateTime());

                dynamicAccountRepository.save(newDynamicAccount);

                return retRes;
//                return new JSONObject(ObjectToJson(retRes));
            }
            return res.getBody().getMessage();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object GenerateStatic(GenerateAccountRequest dynamicAccount, StaticAccountRepository staticAccountRepository) throws Exception {
        try {


            Merchant us = merchantRepository.findByApiApp(getToken());

            var duration = new ExpiryTime();
            duration.setHours(dynamicAccount.getHours());

            var customerAccount = new CustomerAccount();
            customerAccount.setName(dynamicAccount.getName());
            customerAccount.setType(dynamicAccount.getAccountType());
            customerAccount.setExpiry(duration);

            var order = new OrderDetials();
            order.setAmount(dynamicAccount.getAmount());
            order.setCountry("NG");
            order.setCurrency("NGN");
            order.setDescription(dynamicAccount.getDescription());

            var transRef = new TransactionRef();
            transRef.setReference(this.transRef);

            var customer = new CustomerDetails();
            customer.setAccount(customerAccount);

            var genAcc = new GenerateAccount();
            genAcc.setCustomer(customer);
            genAcc.setOrder(order);
            genAcc.setTransaction(transRef);

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }


            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(genAcc);
            HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);

            System.out.println(request);


            var res = restTemplate.postForEntity(this.baseUrl + "account/generate", request, DynamicAccountGenerate.class);
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "S20")) {
                var resBody = res.getBody();
                System.out.println(res);
                System.out.println(res.getBody().toString());
                System.out.println("saving needed");
                var retRes = new AccountResponseDto();
                retRes.setAccount_number(resBody.getCustomer().getAccount().getNumber());
                retRes.setName(genAcc.getCustomer().getAccount().getName());
                retRes.setBank(resBody.getCustomer().getAccount().getBank());
                retRes.setAccountType(resBody.getCustomer().getAccount().getType());
                retRes.setExpiry(resBody.getCustomer().getAccount().getExpiry());
                retRes.setLinkingreference(resBody.getTransaction().getLinkingreference());
                retRes.setRequestId(dynamicAccount.getRequestId());



                var newStaticAccount = new StaticAccount();
                newStaticAccount.setAccountName(retRes.getName());
                newStaticAccount.setAccountNumber(retRes.getAccount_number());
                newStaticAccount.setBank(retRes.getBank());
                newStaticAccount.setRequestId(retRes.getRequestId());
                newStaticAccount.setReference(resBody.getTransaction().getReference());
                newStaticAccount.setLinkingReference(retRes.getLinkingreference());
                newStaticAccount.setMerchant(us);

                newStaticAccount.setCreatedDate(DateTime());
                staticAccountRepository.save(newStaticAccount);


                return retRes;
//                return new JSONObject(ObjectToJson(retRes));
            }
            return res.getBody().getMessage();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Object UpdateAccount(UpdateAccountRequest payReq) throws Exception {
        try {

                var customerAccount = new CustomerAccount();
                customerAccount.setName(payReq.getName());
                customerAccount.setNumber(payReq.getNumber());


                var customer = new CustomerDetails();
                customer.setAccount(customerAccount);


                var transRef = new TransactionRef();
                transRef.setReference(this.transRef);

                var updAcc = new GenerateAccount();
                updAcc.setCustomer(customer);
                updAcc.setTransaction(transRef);


                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                try {
                    headers.setBearerAuth(GetToken());
                } catch (Exception e) {
                    throw new Exception("Error generating token");
                }


                ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
                String reqJson = ow.writeValueAsString(updAcc);
                HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);

                System.out.println(request);


                var res = restTemplate.postForEntity(this.baseUrl + "account/update", request, DynamicAccountGenerate.class);
                if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "S20") || Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "00") || Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "0")) {
                    System.out.println("Update STATIC Account....");
                    return res.getBody();

                }
                return res.getBody().getMessage();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public String BlockAccount(BlockAccountRequest payReq) throws Exception {
        try {

            var customerAccount = new CustomerAccount();
            customerAccount.setNumber(payReq.getNumber());


            var customer = new CustomerDetails();
            customer.setAccount(customerAccount);


            var transRef = new TransactionRef();
            transRef.setReference(this.transRef);

            var updAcc = new GenerateAccount();
            updAcc.setCustomer(customer);
            updAcc.setTransaction(transRef);


            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }


            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(updAcc);
            HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);

            System.out.println(request);


            var res = restTemplate.postForEntity(this.baseUrl + "account/block", request, DynamicAccountGenerate.class);
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "S20")) {
                System.out.println("saving needed");
                return res.getBody().getMessage();
            }
            return res.getBody().getMessage();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public String UnBlockAccount(BlockAccountRequest payReq) throws Exception {
        try {

            var customerAccount = new CustomerAccount();
            customerAccount.setNumber(payReq.getNumber());


            var customer = new CustomerDetails();
            customer.setAccount(customerAccount);


            var transRef = new TransactionRef();
            transRef.setReference(this.transRef);

            var updAcc = new GenerateAccount();
            updAcc.setCustomer(customer);
            updAcc.setTransaction(transRef);


            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }


            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(updAcc);
            HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);

            System.out.println(request);


            var res = restTemplate.postForEntity(this.baseUrl + "account/unblock", request, DynamicAccountGenerate.class);
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "S20")) {
                System.out.println("saving needed");
                return res.getBody().getMessage();
            }
            return res.getBody().getMessage();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public TransactionItemResponseDto GetStaticTransactionByLinkRef(String linkingreference, DynamicAccountRepository dynamicAccountRepository,
                                                                    TransactionRepository transactionRepository, FIRepository fiRepository, QueryType queryType, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }

            var existingAcc = new DynamicAccount();
//            if (Objects.equals(queryType.getChannel(), "account_no")){
//                var existingAcc = dynamicAccountRepository.findByLinkingReference(linkingreference);
//            }

            switch (queryType){
                case ACCOUNT_NO:
                    existingAcc = dynamicAccountRepository.findByAccountNumber(linkingreference);
                    linkingreference = existingAcc.getLinkingReference();
                    break;
                case SYS_REF:
                    existingAcc = dynamicAccountRepository.findByReference(linkingreference);
                    linkingreference = existingAcc.getLinkingReference();
                    break;
                case LINKING_REF:
                    existingAcc = dynamicAccountRepository.findByLinkingReference(linkingreference);
                    break;
                default:
                    throw new Exception("Record not found");
            }
            if(existingAcc == null) throw new Exception("Record not found");

            HttpEntity<String> request = new HttpEntity<String>(null, headers);

            var res = restTemplate.exchange(this.baseUrl + "account/transaction?linkingreference=" + linkingreference, HttpMethod.GET, request,  TransactionsList.class);
            System.out.println(res);
            System.out.println(res.getBody());
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "SUCCESS")) {
                System.out.println("saving needed");
                System.out.println(res.getBody().getCode());
                var resBody = res.getBody().getTransactions();

                if (Objects.equals(resBody.get(0).getCode(), "00")){
                    //
//                    if (Double.parseDouble(resBody.get(0).getOrder().getAmount()) > 0){

                        var amountPaid = resBody.get(0).getOrder().getAmountpaid() == null ? resBody.get(0).getOrder().getAmount() : resBody.get(0).getOrder().getAmountpaid();
//                        var existingAcc = dynamicAccountRepository.findByLinkingReference(linkingreference);
                        existingAcc.setUpdatedDate(DateTime());
                        existingAcc.setAmountPaid(BigDecimal.valueOf(Double.parseDouble(amountPaid)));
                        existingAcc.setPaid(true);



                        Merchant mer = merchantRepository.findByApiApp(getToken());
                        com.paysure.middlewarecheckout.model.main.TransactionItem ti = new com.paysure.middlewarecheckout.model.main.TransactionItem();
//                    ti.setAmount(cardPay.getAmountPaid());
//                    ti.setTotalAmount(cardPay.getTotalAmount());
//                    ti.setAmount(authOtpResBody.getAmount());
                        ti.setTotalAmount(BigDecimal.valueOf(Double.parseDouble(amountPaid)));
                        ti.setStatus("SUCCESS");
                        ti.setCustomerEmail(existingAcc.getCustomerEmail());
                        ti.setCustomerPhone(existingAcc.getCustomerPhone());
                        ti.setCustomerName(resBody.get(0).getCustomer().getAccount().getSendername());
//                    ti.setNarration(cardPayOtp.getPaymentDesc());
                        ti.setNarration("API");
                        ti.setMerchantId(1); /////// get merchant id
                        ti.setMerchantTransactionRef(existingAcc.getRequestId());
                        ti.setTransactionId(resBody.get(0).getTransaction().getExternalreference());//
                        ti.setTransactionRef(resBody.get(0).getTransaction().getLinkingreference());
                        ti.setPaysureRef(resBody.get(0).getTransaction().getReference());
                        ti.setEnabler("9PSB");
                        ti.setProcessorId("9PSB");
                        ti.setChannel("Transfer");
                        ti.setStatusSettle(false);
                        ti.setCreatedDate(DateTime());
                        ti.setSourceBank(Objects.equals(resBody.get(0).getCode(), "00") ? getFinInstName(resBody.get(0).getCustomer().getAccount().getSenderbankcode(), fiRepository) : null);
                        ti.setTransactionDate(resBody.get(0).getTransaction().getDate());

//                        var percentFee = ((mer.getCharge() / 100) * Double.parseDouble(amountPaid));
//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? percentFee <= mer.getMaxCharge() ? percentFee : mer.getMaxCharge() : mer.getCharge());
//                        ti.setFeeAmount(mer.isApplyChargeByPercent() ? Math.min(percentFee, mer.getMaxCharge()) : mer.getCharge());
                        ti.setFeeAmount(new BigDecimal(0));
                        ti.setFeeBearer(mer.getFeeBearer());
//                    }
                        ti.setAmount(BigDecimal.valueOf(Double.parseDouble(amountPaid) - (ti.getFeeAmount().doubleValue() + ti.getCardFeeAmount().doubleValue())));

                        try {
                            transactionRepository.save(ti);

                            dynamicAccountRepository.save(existingAcc);

                            var merVer = new MerchantVerResponse();
                            mer.setWebHook(mer.getWebHook());
                            mer.setLive(true);

                            var cerditMer = new MerchantBalanceUtility(balanceRepository, historyRepository, transactionRepository, merVer, null);
                            cerditMer.CreditMerchant(ti);
                        } catch (Exception e){
                            System.out.println(e.getMessage());
                        }

//                    }
                }

                var retRes = new TransactionItemResponseDto();
                retRes.setSessionId(resBody.get(0).getTransaction().getExternalreference());
                retRes.setAccount_number(resBody.get(0).getCustomer().getAccount().getNumber());
                retRes.setCode(resBody.get(0).getCode());
                retRes.setName(resBody.get(0).getCustomer().getAccount().getName());
                retRes.setBank(resBody.get(0).getCustomer().getAccount().getBank());
                retRes.setAmount(resBody.get(0).getOrder().getAmount());
                retRes.setCurrency(resBody.get(0).getOrder().getCurrency());
                retRes.setLinkingreference(resBody.get(0).getTransaction().getLinkingreference());
                retRes.setReference(resBody.get(0).getTransaction().getReference());
                retRes.setMessage(resBody.get(0).getMessage());
                retRes.setAmountpaid(resBody.get(0).getOrder().getAmountpaid());
                retRes.setStatus(resBody.get(0).getOrder().getStatus());
                retRes.setSenderaccountnumber(resBody.get(0).getCustomer().getAccount().getSenderaccountnumber());
                retRes.setSenderbankcode(resBody.get(0).getCustomer().getAccount().getSenderbankcode());
//                retRes.setSenderbankname(resBody.get(0).getCustomer().getAccount().getSenderbankname());
                retRes.setSendername(resBody.get(0).getCustomer().getAccount().getSendername());
                retRes.setDescription(resBody.get(0).getOrder().getDescription());
                retRes.setType(resBody.get(0).getCustomer().getAccount().getType());
//                retRes.setDate(resBody.get(0).getTransaction().getDate());


//                ZoneId nigeriaZoneId = ZoneId.of("Africa/Lagos");
//                var currExt = Timestamp.valueOf(resBody.get(0).getTransaction().getDate().toLocalDateTime().atZone(nigeriaZoneId).toLocalDateTime());
                retRes.setSenderbankname(Objects.equals(resBody.get(0).getCode(), "00") ? getFinInstName(resBody.get(0).getCustomer().getAccount().getSenderbankcode(), fiRepository) : null);
//                retRes.setDate(Objects.equals(resBody.get(0).getCode(), "00") ? doTimeZoneChange(resBody.get(0).getTransaction().getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")) : null);
//                retRes.setDate(resBody.get(0).getTransaction().getDate());
                retRes.setDate(doTimeZoneChangeAlt(resBody.get(0).getTransaction().getDate(), TimeZone.getTimeZone("WAT"), TimeZone.getTimeZone("UTC")));

                return retRes;
            }
//            return res.getBody();
            throw new Exception(res.getBody().getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public TransactionItemResponseDto GetStaticTransactionBySession(String session, FIRepository fiRepository) throws Exception {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }

            HttpEntity<String> request = new HttpEntity<String>(null, headers);

            var res = restTemplate.exchange(this.baseUrl + "account/transaction?externalreference=" + session, HttpMethod.GET, request, TransactionsList.class);
            System.out.println(res);
            System.out.println(res.getBody());
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "SUCCESS")) {
                System.out.println("saving needed");

                var resBody = res.getBody().getTransactions();

                var retRes = new TransactionItemResponseDto();
                retRes.setAccount_number(resBody.get(0).getCustomer().getAccount().getNumber());
                retRes.setSessionId(resBody.get(0).getTransaction().getExternalreference());
                retRes.setCode(resBody.get(0).getCode());
                retRes.setName(resBody.get(0).getCustomer().getAccount().getName());
                retRes.setBank(resBody.get(0).getCustomer().getAccount().getBank());
                retRes.setAmount(resBody.get(0).getOrder().getAmount());
                retRes.setCurrency(resBody.get(0).getOrder().getCurrency());
                retRes.setLinkingreference(resBody.get(0).getTransaction().getLinkingreference());
                retRes.setReference(resBody.get(0).getTransaction().getReference());
                retRes.setMessage(resBody.get(0).getMessage());
                retRes.setAmountpaid(resBody.get(0).getOrder().getAmountpaid());
                retRes.setStatus(resBody.get(0).getOrder().getStatus());
                retRes.setSenderaccountnumber(resBody.get(0).getCustomer().getAccount().getSenderaccountnumber());
                retRes.setSenderbankcode(resBody.get(0).getCustomer().getAccount().getSenderbankcode());
//                retRes.setSenderbankname(resBody.get(0).getCustomer().getAccount().getSenderbankname());
                retRes.setSendername(resBody.get(0).getCustomer().getAccount().getSendername());
                retRes.setDescription(resBody.get(0).getOrder().getDescription());
                retRes.setType(resBody.get(0).getCustomer().getAccount().getType());
//                retRes.setDate(resBody.get(0).getTransaction().getDate());


//                ZoneId nigeriaZoneId = ZoneId.of("Africa/Lagos");
//                var currExt = Timestamp.valueOf(resBody.get(0).getTransaction().getDate().toLocalDateTime().atZone(nigeriaZoneId).toLocalDateTime());
//                retRes.setDate(resBody.get(0).getTransaction().getDate());
                retRes.setDate(doTimeZoneChangeAlt(resBody.get(0).getTransaction().getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")));


                retRes.setSenderbankname(Objects.equals(resBody.get(0).getCode(), "00") ? getFinInstName(resBody.get(0).getCustomer().getAccount().getSenderbankcode(), fiRepository) : null);
//                retRes.setDate(Objects.equals(resBody.get(0).getCode(), "00") ? doTimeZoneChange(resBody.get(0).getTransaction().getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")) : null);
                retRes.setDate(resBody.get(0).getTransaction().getDate());
                return retRes;
//                return res.getBody();
            }
//            return res.getBody();
            throw new Exception(res.getBody().getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }


    @Override
    public TransactionsListResponseDto GetStaticTransactionByAccountNumber(String accountNumber, int pageNumber, int pageSize, FIRepository fiRepository) throws Exception {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            try {
                headers.setBearerAuth(GetToken());
            } catch (Exception e) {
                throw new Exception("Error generating token");
            }

            HttpEntity<String> request = new HttpEntity<String>(null, headers);
            System.out.println(this.baseUrl + "account/transaction?accountnumber=" + accountNumber + "&page="+ pageNumber + "&perpage=" + pageSize);
            var res = restTemplate.exchange(this.baseUrl + "account/transaction?accountnumber=" + accountNumber + "&page="
                    + pageNumber + "&perpage=" + pageSize, HttpMethod.GET, request,  TransactionsList.class);

            System.out.println(res.getBody().toString());
            if (Objects.equals(Objects.requireNonNull(res.getBody()).getCode(), "SUCCESS")) {
                System.out.println("saving needed");


                var resBody = res.getBody().getTransactions();

                if (Objects.equals(resBody.get(0).getMessage(), "00")){

                }

                List<TransactionItemResponseDto> retTransList = new LinkedList<>();

                for ( TransactionItem item: resBody) {
                    var retRes = new TransactionItemResponseDto();

                    retRes.setSessionId(item.getTransaction().getExternalreference());
                    retRes.setAccount_number(item.getCustomer().getAccount().getNumber());
                    retRes.setCode(item.getCode());
                    retRes.setName(item.getCustomer().getAccount().getName());
                    retRes.setBank(item.getCustomer().getAccount().getBank());
                    retRes.setAmount(item.getOrder().getAmount());
                    retRes.setCurrency(item.getOrder().getCurrency());
                    retRes.setLinkingreference(item.getTransaction().getLinkingreference());
                    retRes.setReference(item.getTransaction().getReference());
                    retRes.setMessage(item.getMessage());
                    retRes.setAmountpaid(item.getOrder().getAmountpaid());
                    retRes.setStatus(item.getOrder().getStatus());
                    retRes.setSenderaccountnumber(item.getCustomer().getAccount().getSenderaccountnumber());
                    retRes.setSenderbankcode(item.getCustomer().getAccount().getSenderbankcode());
//                    retRes.setSenderbankname(item.getCustomer().getAccount().getSenderbankname());
                    retRes.setSendername(item.getCustomer().getAccount().getSendername());
                    retRes.setDescription(item.getOrder().getDescription());
                    retRes.setType(item.getCustomer().getAccount().getType());
//                    retRes.setDate(item.getTransaction().getDate());


//                    ZoneId nigeriaZoneId = ZoneId.of("Africa/Lagos");
//                    var currExt = Timestamp.valueOf(item.getTransaction().getDate().toLocalDateTime().atZone(nigeriaZoneId).toLocalDateTime());
//                    retRes.setDate(item.getTransaction().getDate());
//                    retRes.setDate(doTimeZoneChange(item.getTransaction().getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")));
                    retRes.setSenderbankname(Objects.equals(item.getCode(), "00") ? getFinInstName(item.getCustomer().getAccount().getSenderbankcode(), fiRepository) : null);
//                    retRes.setDate(Objects.equals(item.getCode(), "00") ? doTimeZoneChange(item.getTransaction().getDate(), TimeZone.getTimeZone("UTC"), TimeZone.getTimeZone("WAT")) : null);
                    retRes.setDate(item.getTransaction().getDate());
                    retTransList.add(retRes);
                }
                var response = new TransactionsListResponseDto(retTransList, res.getBody().get_metadata(), res.getBody().getMessage());



                return response;
//                return res.getBody();
            }
//            return res.getBody().getMessage();
//            return res.getBody();

            throw new Exception(res.getBody().getMessage());
//            return null;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }



    @Override
    public void NewPaymentNotification(NotificationDto notificationDto, TransactionRepository transactionRepository, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository) throws Exception {

        try {

            System.out.println(notificationDto.toString());
//            RequestLogger(notificationDto.toString(), "C:\\Users\\jotrix\\JavaStudioProjects\\spring-boot\\payment-service\\ninePsbNotification.txt");
            RequestLogger(notificationDto.toString(), "/home/middleware-popup/ninePsbNotification.txt");



            ObjectMapper mapper = new ObjectMapper();
            logRepository.save(new AppLog(0, null, null, null, "WEBHOOK",
                    "CoralPay", mapper.writeValueAsString(notificationDto), null, null));
        } catch (Exception e)
        {
            System.out.println("===Req Log ex===");
            e.printStackTrace();
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }

    }

    @Override
    public List<PayByTransferLog> GetAllAccountTransations(TransferPaymentRepository transferPaymentRepository, Timestamp startDate, Timestamp endDate, boolean applyStatus, boolean isPaid) throws Exception {
        try {
            Merchant us = merchantRepository.findByApiApp(getToken());
//            Sort sortBy = Sort.by( Sort.Direction.DESC, String.valueOf("created_date"));
//                    and(Sort.Direction.DESC, String.valueOf("transaction_date"));
            Sort sortBy = Sort.by(
                    Sort.Order.desc("created_date"),
                    Sort.Order.desc("is_paid"));


            List<PayByTransferLog> accList = new LinkedList<>();
            if (applyStatus){
                accList = us == null ? transferPaymentRepository.fetchIsPaid(sortBy, startDate, endDate, isPaid) : transferPaymentRepository.fetchMerchantIdPaid(sortBy, startDate, endDate, isPaid, us.getId());
            } else {
                accList = us == null ? transferPaymentRepository.fetchAll(sortBy, startDate, endDate) : transferPaymentRepository.fetchAllMerchantId(sortBy, startDate, endDate, us.getId());
//                accList = transferPaymentRepository.fetchAll(sortBy, startDate, endDate);
            }
            return accList;
//            return transferPaymentRepository.findAll(sortBy);
//            return transferPaymentRepository.findAll();
        } catch (Exception e){
            System.out.println("===Req Log ex===");
            e.printStackTrace();
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception(e.getMessage());
        }
    }

    private String GetToken() throws Exception {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            var tokReq = new TokenReq();
            tokReq.setPublickey(this.pubKey);
            tokReq.setPrivatekey(this.privKey);
//            tokReq.setPublickey("lpk_UALwNYCzKi6mSVeGT9X47r1b8Fo2qJ");
//            tokReq.setPrivatekey("spk_nDGzpwF29yhckEqXPBt1SRhvUla5jm");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String reqJson = ow.writeValueAsString(tokReq);
//            HttpEntity<String> request = new HttpEntity<>(tokReq, headers);
            HttpEntity<String> request = new HttpEntity<String>(reqJson, headers);
//
//            System.out.println(request);

            var res = restTemplate.postForObject( this.baseUrl + "authenticate", request, TokenRes.class);
//            ResponseEntity<AuthToken> res = restTemplate.postForEntity(env.getProperty("nibss.token_url"), request, AuthToken.class);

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
            assert res != null;
            return res.getAccess_token();
//            return response.getBody().getAccess_token();
        } catch (Exception e){
            e.printStackTrace();
            throw new Exception("Error generating token");
        }
    }

    private static void RequestLogger(String secrete, String pathName) {
        try {
            File keysFile = new File(pathName);
            if (keysFile.createNewFile()) {
                System.out.println("File created: " + keysFile.getName());
            } else {
                System.out.println("File already exists.");
            }

            FileWriter writeKeys = new FileWriter(pathName);
            writeKeys.append(secrete);
//            writeKeys.append("-- \\r\\n");
//            writeKeys.append(String.valueOf(DateTime.now()) + "\\r\\n");
            writeKeys.append(String.valueOf(DateTime()) + "\\r\\n");
            writeKeys.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

}
