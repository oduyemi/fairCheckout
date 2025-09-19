package com.paysure.middlewarecheckout.repository.ids;

import com.paysure.middlewarecheckout.model.ids.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Integer> {
    Optional<Token> findByEnv(String env);
}
