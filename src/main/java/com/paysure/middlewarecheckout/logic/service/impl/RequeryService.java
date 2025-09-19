package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.paysure.middlewarecheckout.logic.common.Helper;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.isw.TransactionStatusDto;
import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;
import com.paysure.middlewarecheckout.repository.main.*;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.paysure.middlewarecheckout.logic.common.Helper.getFinInstName;

@Component
public class RequeryService {
    @Autowired
    TransactionRequestRepository transactionRequestRepository;
    @Autowired
    TransactionRepository transactionRepository;
    @Autowired
    BalanceHistoryRepository historyRepository;
    @Autowired
    MerchantBalanceRepository balanceRepository;
    @Autowired
    MerchantRepository merchantRepository;
    @Autowired
    FIRepository fiRepository;


    private final long rate = 1000 * 60 * 10;
    @Scheduled(fixedRate = rate, initialDelay = 1000)
    private void DoReQuery(){
        try {
            System.out.println("STARTED");
//            var allPendingNotice = transactionRepository.findAll();

            DateTime today = new DateTime();
//            Date maxDate = today.minusMonths(2).toDate();
            Date maxDate = today.minusDays(2).toDate();
            int totalPages;
            int pageNo = 0;
            int pageSize = 100;

            do {

                System.out.println("page no: "+pageNo);

                Pageable paging = PageRequest.of(pageNo, pageSize).withSort(Sort.Direction.ASC, "id"); //
                Page<TransactionRequest> allPendingNotice =  transactionRequestRepository.findByIsCompletedAndCreatedDateGreaterThan(false, maxDate, paging);

                int ittrCount = 0;
                System.out.println("all items: "+ allPendingNotice.getTotalElements());
                System.out.println("page size: "+ allPendingNotice.getTotalPages());
                System.out.println("content size: "+ allPendingNotice.getContent().size());
                System.out.println("page paged: "+ allPendingNotice.getPageable());
                System.out.println("page contents isEmpty: "+ allPendingNotice.getContent().isEmpty());

                totalPages = allPendingNotice.getContent().size();

                RestTemplate restTemplate = new RestTemplate();
//                HttpHeaders httpHeaders = new HttpHeaders();
                //        httpHeaders.setBearerAuth(authToken);
//                httpHeaders.setContentType(MediaType.APPLICATION_JSON);

//                    for (PosTransactions item : allPendingNotice) {
                for (TransactionRequest item : allPendingNotice.getContent()) {
                    System.out.println("Iterating page elements" + ittrCount++);
                    System.out.println("Iterating page elements" + item.getCreatedDate());
                    System.out.println(item.getTransactionRef());
//                        var checkPosOpt = posTerminalExtRepository.findByTerminalIdOrDestinationTerminalId(item.getTerminalId(), item.getResponseTerminalId());

                    try {

//                        Map<String, String> params = new HashMap<>();
//                        params.put("merchantCode", merchantCode);
//                        params.put("transactionReference", item.getTransactionRef());
//                        params.put("amount", String.valueOf((long) (item.getAmount().doubleValue() * 100)));
//            ResponseEntity<String> res = restTemplate.(confirmUrl, String.class, params);
                        ResponseEntity<String> res = restTemplate.getForEntity("https://webpay.interswitchng.com/collections/api/v1/gettransaction.json?merchantCode=MX102960&amount="+String.valueOf((long) (item.getAmount().doubleValue() * 100))+ "&transactionReference=" + item.getTransactionRef(), String.class);
//            ResponseEntity<AltTransactionStatusDto> res = restTemplate.getForEntity(confirmUrl +"?merchantCode="+merchantCode+"&amount="+String.valueOf((long) (amount * 100))+ "&transactionReference=" + ref, AltTransactionStatusDto.class);
                        System.out.println(res.getBody());

                        ObjectMapper mapper = new ObjectMapper();
                        var transactionStatus = mapper.readValue(res.getBody(), TransactionStatusDto.class);

                        if (res.getStatusCode() == HttpStatus.OK) {
                            System.out.println("SUCCESS");
                            item.setUpdatedDate(DateTime());
                            item.setSuccessful(Objects.equals(transactionStatus.getResponseCode(), "00") || Objects.equals(transactionStatus.getResponseCode(), "10") || Objects.equals(transactionStatus.getResponseCode(), "11"));

                            item.setCompleted(item.isSuccessful() ? item.isSuccessful() : TimeUnit.MILLISECONDS.toMinutes(DateTime().getTime() - item.getCreatedDate().getTime()) > 30);
                            transactionRequestRepository.save(item);


//                            var transactionStatus = GetTransactionStatus(authOtpResBody.getTransactionRef(), authOtpResBody.getAmount());
                            if((Objects.equals(transactionStatus.getResponseCode(), "00") || Objects.equals(transactionStatus.getResponseCode(), "10") || Objects.equals(transactionStatus.getResponseCode(), "11"))
                                    && transactionStatus.getAmount()/100 == item.getAmount().doubleValue()) {

                                var mer = VerifyMerchantHandler(item.getMerchantId());
                                var refSplit = transactionStatus.getPaymentReference().split("\\|");
                                var payRef = "FSP|" + refSplit[refSplit.length - 2] + "|" + refSplit[refSplit.length - 1];
//                                retPayRef = payRef;

                                BigDecimal confirmedAmount = BigDecimal.valueOf(transactionStatus.getAmount()/100);
                                TransactionItem ti = new TransactionItem();
//                    ti.setAmount(cardPay.getAmountPaid());
//                    ti.setTotalAmount(cardPay.getTotalAmount());
//                    ti.setAmount(authOtpResBody.getAmount());
                                ti.setTotalAmount(confirmedAmount);
                                ti.setStatus("SUCCESS");
                                ti.setCustomerEmail("");
                                ti.setCustomerPhone("");
                                ti.setCustomerName("");
//                    ti.setNarration(cardPayOtp.getPaymentDesc());
                                ti.setNarration("API");
                                ti.setMerchantId(mer.getId());/// capture merchant id here
//                    ti.setMerchantTransactionRef(cardPayOtp.getTransactionId());
                                ti.setTransactionId(transactionStatus.getRetrievalReferenceNumber()+item.getTransactionRef());//
                                ti.setTransactionRef(transactionStatus.getPaymentReference());
//                    ti.setPaysureRef(authOtpResBody.getTransactionIdentifier());
                                ti.setPaysureRef(item.getTransactionRef());
                                ti.setEnabler("ISW");
                                ti.setChannel("Card");
                                ti.setProcessorId(transactionStatus.getRetrievalReferenceNumber());
                                ti.setStatusSettle(false);
                                ti.setCreatedDate(Helper.DateTime());
                                ti.setTransactionDate(transactionStatus.getTransactionDate());
                                ti.setMerchantTransactionRef(item.getMerchantTransactionRef());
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
                                var percentFee = ((mer.getCharge().divide(new BigDecimal(100), 2)).multiply(confirmedAmount));//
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
                            }

                        } else {
                            System.out.println("FAILED");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println(e.getMessage());
                    }
                }

                pageNo++;
                System.out.println("next page: "+ pageNo);

            } while (pageNo <= totalPages - 1);
        } catch (Exception e){
            e.printStackTrace();
            System.out.println("Error notifying ==>>"+e.getMessage());
        }
    }

    private Timestamp DateTime(){

        Calendar calendar = Calendar.getInstance();
        java.util.Date currentTime = calendar.getTime();
        long time = currentTime.getTime();

        return new Timestamp(time);
    }


    private MerchantVerResponse VerifyMerchantHandler(long id) throws Exception {
        try {
            var verifyRes = new MerchantVerResponse();

            var merchantOpt = merchantRepository.findById(id);
            System.out.println("found? "+ merchantOpt.isPresent());
            if (merchantOpt.isPresent()){
                var merchant = merchantOpt.get();

                String[] keySplit = merchant.getProductionPublicKey().split("_");
                verifyRes.setId(merchant.getId());
                System.out.println(merchant);
                if (Objects.equals(keySplit[0].toLowerCase(), "live") && !merchant.isLive()) throw new Exception("Please contact Admin");
                if (Objects.equals(keySplit[0].toLowerCase(), "live") && merchant.isLive()){
                    verifyRes.setLive(merchant.isLive());
                    if(!merchant.isApproved()) throw new Exception("Authorization pending");
                    if(merchant.isReceivePayment()) {
                        verifyRes.setName(merchant.getName());
                        if (Objects.equals(merchant.getFeeBearer().toUpperCase(), "CUSTOMER")){
                            verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                            verifyRes.setCharge(merchant.getFee());
                            verifyRes.setMaxCharge(merchant.getMaxFeeAmount());
                        }
                        verifyRes.setCode(String.valueOf(merchant.getId()));
                        verifyRes.setTransactionCode("102");
                        verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer().toUpperCase(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                    } else {
                        throw new Exception("Please contact Admin");
                    }
                } else {
                    verifyRes.setLive(merchant.isLive());
                    verifyRes.setName(merchant.getName());
                    if (Objects.equals(merchant.getFeeBearer().toUpperCase(), "CUSTOMER")){
                        verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                        verifyRes.setCharge(merchant.getFee());
                        verifyRes.setMaxCharge(merchant.getMaxFeeAmount());
                    }
//                    verifyRes.setId(merchant.getId());
                    verifyRes.setCode(String.valueOf(merchant.getId()));
                    verifyRes.setTransactionCode("101");// transaction prefix
                    verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer().toUpperCase(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                }
                verifyRes.setWebHook(merchant.getWebHook());
                verifyRes.setTestWebhook(merchant.getTestWebHook());

            }
            return verifyRes;
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("Please contact Admin");
        }
    }


}
