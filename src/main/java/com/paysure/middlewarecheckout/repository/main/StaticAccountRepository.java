package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.StaticAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaticAccountRepository extends JpaRepository<StaticAccount, Long> {
}
