package com.paysure.middlewarecheckout.logic.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.paysure.middlewarecheckout.logic.dto.MerchantVerResponse;
import com.paysure.middlewarecheckout.logic.dto.NotificationDto;
import com.paysure.middlewarecheckout.model.main.MerchantBalanceHistory;
import com.paysure.middlewarecheckout.model.main.TransactionItem;
import com.paysure.middlewarecheckout.model.main.WemaPemAccount;
import com.paysure.middlewarecheckout.repository.main.BalanceHistoryRepository;
import com.paysure.middlewarecheckout.repository.main.MerchantBalanceRepository;
import com.paysure.middlewarecheckout.repository.main.TransactionRepository;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;
import static com.paysure.middlewarecheckout.logic.common.Helper.ObjectToJson;

public class MerchantBalanceUtility {
    MerchantBalanceRepository balanceRepository;
    BalanceHistoryRepository historyRepository;
    TransactionRepository transactionRepository;
    MerchantVerResponse merchantVer;
    WemaPemAccount customerAccount;
    MerchantBalanceUtility(MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository, TransactionRepository transactionRepository, MerchantVerResponse mer, WemaPemAccount customerAcc){
        this.balanceRepository = balanceRepository;
        this.historyRepository = historyRepository;
        this.transactionRepository = transactionRepository;
        this.merchantVer = mer;
        this.customerAccount = customerAcc;
    }

    public void CreditMerchant(TransactionItem newTransaction) throws Exception {
        try {
            if (merchantVer.isLive()) {
//                var mer = this.balanceRepository.findById(newTransaction.getMerchantId()).orElseThrow();
//                var currentBal = mer.getBalance();
//                var newBal = newTransaction.getAmount().add(mer.getBalance());
//                mer.setBalance(newBal);
//                mer.setUpdatedDate(DateTime().getTime());
//
//                this.historyRepository.save(
//                        new MerchantBalanceHistory(
//                                mer,
//                                newTransaction.getAmount(),
//                                "Credit",
//                                currentBal,
//                                newBal,
//                                newTransaction.getTransactionRef(),
//                                "Transaction settlement")
//                );
//
//                this.balanceRepository.save(mer);
//                if (newTransaction.getTotalAmount().doubleValue() - newTransaction.getAmount().doubleValue() > 0) {
//                    CreditMiddleware(newTransaction);
//                }
                NotifyMerchant(newTransaction, merchantVer.getWebHook());
            } else {
                NotifyMerchant(newTransaction, merchantVer.getTestWebhook());

            }
        } catch (Exception ex){
            ex.printStackTrace();
            System.out.println(ex.getMessage());
            throw new Exception("Error crediting merchant");
        }
    }

    private void NotifyMerchant(TransactionItem newTransaction, String webhook) throws JsonProcessingException, InterruptedException {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.setBearerAuth(authToken);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);



        var reqJson = ObjectToJson(new NotificationDto(
                customerAccount != null ? customerAccount.getAccountNumber() : "",
                newTransaction.getAmount(),
                newTransaction.getSourceBank(),
                newTransaction.getMerchantTransactionRef(),
                newTransaction.getTransactionDate(),
                newTransaction.getNarration(),
                "",
                "credit",
                newTransaction.getCustomerName(),
                customerAccount != null ? customerAccount.getAccountName() : "",
                newTransaction.getChannel(),
                newTransaction.getTransactionId()
        ));

        HttpEntity<String> reqHttpEntity = new HttpEntity<String>(reqJson
                , httpHeaders);

        System.out.println(reqHttpEntity);
//
//        for (int count = 0; count < 5; count++){
//            ResponseEntity<String> response = restTemplate.postForEntity(webhook, reqHttpEntity, String.class);
//
//            System.out.println(response.getStatusCode());
//            System.out.println(response);
//            System.out.println(response.getBody());
//            if (response.getStatusCode() == HttpStatus.OK){
//                newTransaction.setNotificationSent(true);
//                newTransaction.setNotificationSentDate(DateTime());
//
//                transactionRepository.save(newTransaction);
//                break;
//            }
//        }

        HttpStatus responseCode;
        int count = 0;
        System.out.println("send count: "+count);

        do{
            try {

                ResponseEntity<String> response = restTemplate.postForEntity(webhook, reqHttpEntity, String.class);

                System.out.println(response.getStatusCode());
                System.out.println(response);
                System.out.println(count);
                System.out.println(response.getBody());

//                responseCode = response.getStatusCode();
                if (response.getStatusCode() == HttpStatus.OK){
                    var updateNotification = transactionRepository.findByPaysureRef(newTransaction.getPaysureRef()).orElseThrow();

                    updateNotification.setNotificationSent(true);
                    updateNotification.setNotificationSentDate(DateTime());

                    transactionRepository.save(updateNotification);
                    System.out.println("Success break");
                    break;
                } else {
                    System.out.println("Next try");
                    count++;
                }
            } catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());
                break;
            }
            wait(1000*5);
        }while (count <= 5);

    }

    public void CreditMiddleware(TransactionItem newTransaction) throws Exception {
        try {
            var mer = this.balanceRepository.findById(1L).orElseThrow();
            var fee = newTransaction.getTotalAmount().subtract(newTransaction.getAmount());
            var newBal = fee.add(mer.getBalance());
            mer.setBalance(newBal);
            mer.setUpdatedDate(DateTime().getTime());

            this.historyRepository.save(
                    new MerchantBalanceHistory(
                            mer,
                            fee,
                            "Credit",
                            mer.getBalance(),
                            newBal,
                            newTransaction.getTransactionRef(),
                            "Transaction fee")
            );

            this.balanceRepository.save(mer);
        } catch (Exception ex){
            ex.printStackTrace();
            System.out.println(ex.getMessage());
            throw new Exception("Error crediting merchant");
        }
    }

    public void DebitMerchant(TransactionItem newTransaction) throws Exception {
        try {
            var mer = this.balanceRepository.findById(newTransaction.getMerchantId()).orElseThrow();
            var newBal = newTransaction.getAmount().add(mer.getBalance());
            mer.setBalance(newBal);
            mer.setUpdatedDate(DateTime().getTime());

            this.historyRepository.save(
                    new MerchantBalanceHistory(
                            mer,
                            newTransaction.getAmount(),
                            "Debit",
                            mer.getBalance(),
                            newBal,
                            newTransaction.getTransactionRef(),
                            "")
            );

            this.balanceRepository.save(mer);
        } catch (Exception ex){
            ex.printStackTrace();
            System.out.println(ex.getMessage());
            throw new Exception("Error debiting merchant");
        }
    }
}
