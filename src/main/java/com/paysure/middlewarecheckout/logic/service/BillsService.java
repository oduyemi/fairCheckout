package com.paysure.middlewarecheckout.logic.service;

import com.paysure.middlewarecheckout.logic.dto.InvoiceDto;
import com.paysure.middlewarecheckout.logic.dto.InvoicePaymentDto;

public interface BillsService {
    InvoiceDto getInvoice(String invoice) throws Exception;
    void updateInvoice(InvoicePaymentDto invoice) throws Exception;

}
