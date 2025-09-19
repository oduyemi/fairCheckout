package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.AppLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppLogRepository extends JpaRepository<AppLog, Long> {
}
