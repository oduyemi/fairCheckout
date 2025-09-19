package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.PayByTransferLog;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.List;

public interface TransferPaymentRepository extends JpaRepository<PayByTransferLog, Long> {
////    List<PayByTransferLog> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanEqualAndIsPaid(Timestamp startDate, Timestamp endDate, boolean isPaid, Sort sortBy);
////
////    List<PayByTransferLog> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateLessThanEqualAndIsPaidAndMerchantId(Timestamp startDate, Timestamp endDate, boolean isPaid, long id, Sort sortBy);
////
////    List<PayByTransferLog> fetchAllByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThan(Timestamp startDate, Timestamp endDate, Sort sortBy);
////
////    List<PayByTransferLog> fetchAllByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanAndMerchantId(Timestamp startDate, Timestamp endDate, long id, Sort sortBy);
//
//    List<PayByTransferLog> findByCreatedDateDateGreaterThanEqualAndCreatedDateLessThanEqualAndIsPaidAndMerchantId(Timestamp startDate, Timestamp endDate, boolean isPaid, long id, Sort sortBy);
//
//    List<PayByTransferLog> findByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanAndMerchantId(Timestamp startDate, Timestamp endDate, long id, Sort sortBy);
//
//    List<PayByTransferLog> findByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThan(Timestamp startDate, Timestamp endDate, Sort sortBy);
//
//    List<PayByTransferLog> findByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanEqualAndIsPaid(Timestamp startDate, Timestamp endDate, boolean isPaid, Sort sortBy);

//    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
//            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
//            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) " +
//            "FROM PayByTransferLog WHERE isPaid = :isPaid AND date(transactionDate) BETWEEN date(:startDate) AND date(:endDate)")
    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) " +
            "FROM PayByTransferLog WHERE isPaid = :isPaid AND createdDate BETWEEN :startDate AND :endDate")
    List<PayByTransferLog> fetchIsPaid(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("isPaid") boolean isPaid);
//    List<DynamicAccount> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateDateLessThanEqualAndIsPaid(Sort sortBy, Timestamp startDate, Timestamp endDate, boolean isPaid);



    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) FROM PayByTransferLog  WHERE createdDate BETWEEN :startDate " +
            "AND :endDate")
//    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
//            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
//            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) FROM PayByTransferLog  WHERE date(transactionDate) BETWEEN date(:startDate) " +
//            "AND date(:endDate)")
    List<PayByTransferLog> fetchAll(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate);



//    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
//            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
//            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) FROM PayByTransferLog WHERE isPaid = :isPaid AND date(transactionDate) BETWEEN date(:startDate) " +
//            "AND date(:endDate) AND merchant_id = :id")
    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) FROM PayByTransferLog WHERE isPaid = :isPaid AND createdDate BETWEEN :startDate " +
            "AND :endDate AND merchantId = :id")
    List<PayByTransferLog> fetchMerchantIdPaid(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("isPaid") boolean isPaid, @Param("id") long id);
//    List<DynamicAccount> findAllByCreatedDateDateGreaterThanEqualAndCreatedDateLessThanEqualAndIsPaidAndMerchant_id(Sort sortBy, Timestamp startDate, Timestamp endDate, boolean isPaid, long id);


//    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
//            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
//            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) " +
//            "FROM PayByTransferLog WHERE date(transactionDate) BETWEEN date(:startDate) AND date(:endDate) AND merchant_id = :id")
    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) " +
            "FROM PayByTransferLog WHERE createdDate BETWEEN :startDate AND :endDate AND merchantId = :id")
    List<PayByTransferLog> fetchAllMerchantId(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("id") long id);



    @Query("SELECT new com.paysure.middlewarecheckout.model.main.PayByTransferLog(accountName, accountNumber, bank, amountRaised, requestId, reference, linkingReference, merchantId," +
            "                            merchantTerminalId, customerName, customerEmail, customerPhone, isPaid, isExpired, transactionDate, amountPaid," +
            "                            createdDate, updatedDate, sourceBank, sessionId, payerName) " +
            "FROM PayByTransferLog WHERE createdDate BETWEEN :startDate AND :endDate AND merchantId = :id")
    List<PayByTransferLog> fetchAllMerchantIdX(Sort sortBy, @Param("startDate") Timestamp startDate, @Param("endDate") Timestamp endDate, @Param("id") long id);
}
