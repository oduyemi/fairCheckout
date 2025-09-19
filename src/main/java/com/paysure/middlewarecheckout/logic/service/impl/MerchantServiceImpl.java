package com.paysure.middlewarecheckout.logic.service.impl;

import com.paysure.middlewarecheckout.logic.dto.*;
import com.paysure.middlewarecheckout.logic.service.MerchantService;
import com.paysure.middlewarecheckout.model.main.Merchant;
import com.paysure.middlewarecheckout.model.main.TransactionRequest;
import com.paysure.middlewarecheckout.repository.main.MerchantRepository;
import com.paysure.middlewarecheckout.repository.main.TransactionRequestRepository;
import net.bytebuddy.utility.RandomString;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class MerchantServiceImpl implements MerchantService {
    MerchantRepository merchantRepository;
    public MerchantServiceImpl(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;
    }


    @Override
    public Object ListMerchant(String search, String sortBy, int pageNo, int pageSize, boolean applyStatusFilter, boolean status) throws Exception {
        try{
            Pageable paging = PageRequest.of(pageNo, pageSize);
            if (search != null && search.trim().isEmpty()){
                return applyStatusFilter ? merchantRepository.findByIsDeletedAndIsLive(false, status, paging) : merchantRepository.findByIsDeleted(false, paging);
            } else {
                return applyStatusFilter ? merchantRepository.findByIsDeletedAndIsLiveAndNameContaining(false, status, search, paging) : merchantRepository.findByIsDeletedAndNameContaining(false, search, paging);
            }
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getCause().getMessage());
            throw new Exception(e.getMessage());
        }
    }


    @Override
    public MerchantVerResponse VerifyMerchant(String key) throws Exception {
        return VerifyMerchantHandler(key);
    }

    private MerchantVerResponse VerifyMerchantHandler(String key) throws Exception {
        try {
            System.out.println(key);
            if (Objects.equals(key, "live_AVRxEoTWMBEqY6cQ")) key = "LIVE_CHZJXOCDI5GUJW4ENSTS";
            if (Objects.equals(key, "test_AVRxEoTWMBEqY6cQ")) key = "TEST_DUTICSHHQ3EVZJTUEEHQ";
            if (Objects.equals(key, "live_3cLhXAYy4R3va7fp")) key = "live_8uJ8Kc3MgjWiBdhvqijj";
            if (Objects.equals(key, "test_3cLhXAYy4R3va7fp")) key = "test_54E7lJ1gbGMjhkPY7fpg";
            System.out.println("newKey "+key);
            String[] keySplit = key.split("_");
            var verifyRes = new MerchantVerResponse();

            var merchantOpt = Objects.equals(keySplit[0].toLowerCase(), "live") ? merchantRepository.findByProductionPublicKeyAndIsLiveAndIsDeleted(key, true, false) : merchantRepository.findByTestPublicKeyAndIsDeleted(key, false);
            System.out.println("found? "+ merchantOpt.isPresent());
            if (merchantOpt.isPresent()){
                var merchant = merchantOpt.get();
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
                        } else {
                            verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                            verifyRes.setCharge(new BigDecimal(0));
                            verifyRes.setMaxCharge(0.0);

                        }
                        verifyRes.setCode(String.valueOf(merchant.getId()));
                        verifyRes.setTransactionCode("102");
                        verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer().toUpperCase(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                        verifyRes.setShouldChargeCard(merchant.isChargeCard());
                        verifyRes.setCardFeeBearer(merchant.getCardFeeBearer());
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
                    } else {
                        verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                        verifyRes.setCharge(new BigDecimal(0));
                        verifyRes.setMaxCharge(0.0);

                    }
//                    verifyRes.setId(merchant.getId());
                    verifyRes.setCode(String.valueOf(merchant.getId()));
                    verifyRes.setTransactionCode("101");// transaction prefix
                    verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer().toUpperCase(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                }
                verifyRes.setWebHook(merchant.getWebHook());
                verifyRes.setTestWebhook(merchant.getTestWebHook());

            }
            System.out.println(verifyRes);
            return verifyRes;
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("Please contact Admin");
        }
    }


    @Override
    public Merchant GetMerchantById(long i) throws Exception {
        try {
            var merchantOptional = merchantRepository.findById(i);
            if (merchantOptional.isEmpty()) throw new Exception("Merchant does not exist");
            return merchantOptional.get();
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getCause().getMessage());
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public void UpdateMerchant(Merchant merchant) throws Exception {
        try {
            merchantRepository.saveAndFlush(merchant);
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getCause().getMessage());
            throw new Exception(e.getMessage());
        }

    }

    @Override
    public Merchant GetMerchantByKey(String key) throws Exception {
        try {
            String[] keySplit = key.split("_");
            switch (keySplit[0].toLowerCase()) {
                case "test":
                    return merchantRepository.findByTestPublicKeyAndIsLiveAndIsDeleted(key, false, false).orElseThrow();
                case "live":
                    return merchantRepository.findByProductionPublicKeyAndIsLiveAndIsDeleted(key, true, false).orElseThrow();
            }
            throw new Exception("Merchant not found");
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new Exception("Merchant not found");
        }
    }

    @Override
    public MerchantVerResponse VerifyMerchantById(long i, boolean isLive) throws Exception {

        var verifyRes = new MerchantVerResponse();
        try {
            var merchantOpt = isLive ? merchantRepository.findByIdAndIsLiveAndIsDeleted(i, true, false) : merchantRepository.findByIdAndIsDeleted(i, false);
            System.out.println("found? "+ merchantOpt.isPresent());
            if (merchantOpt.isPresent()){
                var merchant = merchantOpt.get();
                verifyRes.setId(merchant.getId());
                System.out.println(merchant);

                if (isLive && !merchant.isLive()) throw new Exception("Please contact Admin");
                if (isLive && merchant.isLive()){
                    verifyRes.setLive(merchant.isLive());
                    if(!merchant.isApproved()) throw new Exception("Authorization pending");
                    if(merchant.isReceivePayment()) {
                        verifyRes.setName(merchant.getName());
                        if (Objects.equals(merchant.getFeeBearer(), "CUSTOMER")){
                            verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                            verifyRes.setCharge(merchant.getFee());
                            verifyRes.setMaxCharge(merchant.getMaxFeeAmount());
                        }
                        verifyRes.setCode(String.valueOf(merchant.getId()));
                        verifyRes.setTransactionCode("1010101000");
                        verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                    } else {
                        throw new Exception("Please contact Admin");
                    }
                } else {
                    verifyRes.setLive(merchant.isLive());
                    verifyRes.setName(merchant.getName());
                    if (Objects.equals(merchant.getFeeBearer(), "CUSTOMER")){
                        verifyRes.setApplyChargeByPercent(merchant.isFeeByPercentage());
                        verifyRes.setCharge(merchant.getFee());
                        verifyRes.setMaxCharge(merchant.getMaxFeeAmount());
                    }
//                    verifyRes.setId(merchant.getId());
                    verifyRes.setCode(String.valueOf(merchant.getId()));
                    verifyRes.setTransactionCode("1010101000");// transaction prefix
                    verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
                }
                verifyRes.setWebHook(merchant.getWebHook());
                verifyRes.setTestWebhook(merchant.getTestWebHook());
            }
            return verifyRes;
        } catch (Exception e){
            e.printStackTrace();
//            System.out.println(e.getCause().getMessage());
            throw new Exception("Please contact Admin");
        }
    }

    @Override
    public Object VerifyMerchantExt(String key, BigDecimal amount, String requestId, TransactionRequestRepository transactionRequestRepository) throws Exception {

        var merCheck = VerifyMerchantHandler(key);
        var cardFee = merCheck.isShouldChargeCard() ?  merCheck.getCardCharge() == null ? new BigDecimal(0) : merCheck.getCharge() : new BigDecimal(0);
//        verifyRes.setCardCharge(merchant.isChargeCard() && Objects.equals(merchant.getCardFeeBearer().toUpperCase(), "CUSTOMER") ? merchant.getCardFee() : new BigDecimal(0));
        var percentFee = ((merCheck.getCharge().divide(new BigDecimal(100), RoundingMode.CEILING)).multiply( amount));//
//        var fee = merCheck.isApplyChargeByPercent() ? BigDecimal.valueOf(Math.min(percentFee.doubleValue(), merCheck.getMaxCharge())) : merCheck.getCharge();
//        if (merCheck.isShouldChargeCard() && Objects.equals(merCheck.getCardFeeBearer(), "CUSTOMER")) amount = amount.add(cardFee);
//        amount = amount.add(fee);
        var refGen = new RandomString(15).nextString().toUpperCase();
        transactionRequestRepository.save(new TransactionRequest(refGen, requestId, amount, merCheck.getId()));
        return new VerifyMerchantResponseDto(
                "0000",
                merCheck.getName(),
                refGen,
                merCheck.getCharge(),
                merCheck.isApplyChargeByPercent(),
                BigDecimal.valueOf(merCheck.getMaxCharge()),
                Objects.equals(merCheck.getCardFeeBearer(), "CUSTOMER") ? cardFee : new BigDecimal(0),
                merCheck.isLive()
                );
    }
}

