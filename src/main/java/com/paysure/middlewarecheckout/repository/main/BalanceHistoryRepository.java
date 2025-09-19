package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.MerchantBalanceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BalanceHistoryRepository extends JpaRepository<MerchantBalanceHistory, Long> {

}
