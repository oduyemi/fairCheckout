package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.logic.dto.AccountPaymentDto;
import com.paysure.middlewarecheckout.model.main.DynamicAccount;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.List;

public interface DynamicAccountRepository extends JpaRepository<DynamicAccount, Long> {
    DynamicAccount findByLinkingReference(String linkingRef);
    
    DynamicAccount findByAccountNumber(String accNo);
    
    DynamicAccount findByReference(String ref);


    @Query("SELECT new com.paysure.middlewarecheckout.logic.dto.AccountPaymentDto(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate) FROM DynamicAccount WHERE isPaid = :isPaid AND createdDate BETWEEN :startDate AND :endDate")
//    @Query(value = "SELECT accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
//            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate FROM DynamicAccount")
    List<AccountPaymentDto> fetchIsPaid(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("isPaid") boolean isPaid);
//    List<DynamicAccount> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanEqualAndIsPaid(Sort sortBy, Timestamp startDate, Timestamp endDate, boolean isPaid);



    @Query("SELECT new com.paysure.middlewarecheckout.logic.dto.AccountPaymentDto(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate) FROM DynamicAccount  WHERE createdDate BETWEEN :startDate " +
            "AND :endDate")
    List<AccountPaymentDto> fetchAll(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate);



    @Query("SELECT new com.paysure.middlewarecheckout.logic.dto.AccountPaymentDto(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate) FROM DynamicAccount WHERE isPaid = :isPaid AND createdDate BETWEEN :startDate " +
            "AND :endDate AND merchant = :id")
//    @Query(value = "SELECT accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
//            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate FROM DynamicAccount")
    List<AccountPaymentDto> fetchMerchantIdPaid(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate")Timestamp endDate, @Param("isPaid") boolean isPaid, @Param("id") long id);
//    List<DynamicAccount> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateLessThanEqualAndIsPaidAndMerchant_id(Sort sortBy, Timestamp startDate, Timestamp endDate, boolean isPaid, long id);



    @Query("SELECT new com.paysure.middlewarecheckout.logic.dto.AccountPaymentDto(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, customerName, " +
            "customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid, createdDate, updatedDate) FROM DynamicAccount WHERE createdDate BETWEEN :startDate " +
            "AND :endDate AND merchant = :id")
    List<AccountPaymentDto> fetchAllMerchantId(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("id") long id);
}
