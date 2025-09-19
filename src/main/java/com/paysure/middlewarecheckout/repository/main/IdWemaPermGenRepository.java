package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.IdWemaPermGen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//@Repository
public interface IdWemaPermGenRepository extends JpaRepository<IdWemaPermGen, Integer> {
    Optional<IdWemaPermGen> findByMerchantId(long mid);
}
