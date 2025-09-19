package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.IswTransferPayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IswTransferRepository extends JpaRepository<IswTransferPayment, Long> {
    IswTransferPayment findTopByOrderByIdDesc();

    IswTransferPayment findByAccountNumber(String accountnumber);

    IswTransferPayment findByTransactionReference(String transactionReference);
}
