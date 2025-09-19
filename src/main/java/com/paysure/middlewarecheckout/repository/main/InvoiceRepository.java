package com.paysure.middlewarecheckout.repository.main;


import com.paysure.middlewarecheckout.logic.dto.InvoiceDto;
import com.paysure.middlewarecheckout.model.main.Invoice;
import com.paysure.middlewarecheckout.model.main.InvoiceStatus;
import com.paysure.middlewarecheckout.model.main.InvoiceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    @Query(value = "SELECT new com.paysure.middlewarecheckout.logic.dto.InvoiceDto(id, firstName, lastName, email, phoneNumber, amount, description, invoiceStatus, uniqueRef, modifiedDate, initiatedDate, transactionRef, invoiceType, merchantId, paymentDate, dateExpired, dateClosed) " +
            "FROM Invoice WHERE uniqueRef =:invoice " +
            "AND invoiceStatus =:status",
            countQuery = "select count(id) from Invoice WHERE uniqueRef =:invoice " +
                    "AND invoiceStatus =:status")
    Optional<InvoiceDto> findByUniqueRefAndInvoiceStatus(@Param("invoice")String invoice, @Param("status")InvoiceStatus invoiceStatus);

    @Query(value = "SELECT new com.paysure.middlewarecheckout.logic.dto.InvoiceDto(id, firstName, lastName, email, phoneNumber, amount, description, invoiceStatus, uniqueRef, modifiedDate, initiatedDate, transactionRef, invoiceType, merchantId, paymentDate, dateExpired, dateClosed) " +
            "FROM Invoice WHERE uniqueRef = :invoice",
            countQuery = "select count(id) from Invoice WHERE uniqueRef =:invoice")
    Optional<InvoiceDto> findByUniqueRef(@Param("invoice")String invoice);
}
