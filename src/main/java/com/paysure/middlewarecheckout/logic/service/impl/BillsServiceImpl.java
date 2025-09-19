package com.paysure.middlewarecheckout.logic.service.impl;

import com.paysure.middlewarecheckout.logic.dto.InvoiceDto;
import com.paysure.middlewarecheckout.logic.dto.InvoicePaymentDto;
import com.paysure.middlewarecheckout.logic.service.BillsService;
import com.paysure.middlewarecheckout.model.main.*;
import com.paysure.middlewarecheckout.repository.main.*;

import java.util.Optional;

import static com.paysure.middlewarecheckout.logic.common.Helper.DateTime;

public class BillsServiceImpl implements BillsService {
    private InvoiceRepository invoiceRepository;
    private InvoicePaymentRepository invoicePaymentRepository;
    private TransactionRepository transactionRepository;

    public BillsServiceImpl(InvoiceRepository invoiceRepository, TransactionRepository transactionRepository, MerchantBalanceRepository balanceRepository, BalanceHistoryRepository historyRepository, InvoicePaymentRepository invoicePaymentRepository) {
        this.invoiceRepository = invoiceRepository;
        this.invoicePaymentRepository = invoicePaymentRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public InvoiceDto getInvoice(String invoice) throws Exception {
        try{
//            var invoiceOpt = invoiceRepository.findByUniqueRefAndInvoiceStatus(invoice, InvoiceStatus.ACTIVE);
            var invoiceOpt = invoiceRepository.findByUniqueRef(invoice);
            if (invoiceOpt.isPresent()){
                var invoiceDto = invoiceOpt.get();
                if (invoiceDto.getInvoiceStatus().equals(InvoiceStatus.CLOSED)) throw new Exception("Invoice closed");
                if (invoiceDto.getInvoiceStatus().equals(InvoiceStatus.PAID) && invoiceDto.getInvoiceType().equals(InvoiceType.SINGLE)) throw new Exception("Invoice paid");
                if (invoiceDto.getInvoiceStatus().equals(InvoiceStatus.EXPIRED)) throw new Exception("Invoice expired");
                return invoiceDto;
            }
            throw new Exception("invoice not found");
        } catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public void updateInvoice(InvoicePaymentDto invoiceDto) throws Exception {
        Optional<Invoice> invoiceOpt = invoiceRepository.findById(invoiceDto.getId());
        if (invoiceOpt.isPresent()){
            // check transaction

            TransactionItem trans = transactionRepository.findByPaysureRef(invoiceDto.getTransactionRef()).orElse(null);
            if (trans == null){
                throw new NullPointerException("Payment not confirmed");
            }

            String[] uniqueRefInv = invoiceDto.getPaymentRef().split("-");
            var invoice = invoiceOpt.get();
            if (invoice.getUniqueRef().equals(uniqueRefInv[0])) {
                invoice.setTransactionRef(invoiceDto.getTransactionRef());
                invoice.setInvoiceStatus(InvoiceStatus.PAID);
                invoice.setPaymentDate(DateTime());
                invoice.setModifiedDate(DateTime());

                invoiceRepository.save(invoice);
            }
            invoicePaymentRepository.save(new InvoicePayment(invoiceDto.getAmount(), invoiceDto.getPaymentRef(),
                    invoiceDto.getTransactionRef(), DateTime(), invoiceDto.getId(), invoiceDto.getName(),
                    invoiceDto.getPhoneNumber(), invoiceDto.getEmail()));
        }

    }
}
