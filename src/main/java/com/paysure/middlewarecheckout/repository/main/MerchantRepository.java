package com.paysure.middlewarecheckout.repository.main;

import com.paysure.middlewarecheckout.model.main.Merchant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    Merchant findByUserId(long UserId);
    Merchant findByApiApp(String api);
    Optional<Merchant> findByIdAndIsDeleted(long id, boolean isDeleted);
    Page<Merchant> findByIsDeletedAndIsLive(boolean isDeleted, boolean isLive, Pageable pageable);
    Page<Merchant> findByIsDeleted(boolean isDeleted, Pageable pageable);
    Page<Merchant> findByIsDeletedAndIsLiveAndNameContaining(boolean isDeleted, boolean isLive, String name, Pageable pageable);
    Page<Merchant> findByIsDeletedAndNameContaining(boolean isDeleted, String name, Pageable pageable);
    Optional<Merchant> findByTestPublicKey(String key);
    Optional<Merchant> findByProductionPublicKey(String key);
    Optional<Merchant> findByTestPublicKeyAndIsLiveAndIsDeleted(String key, boolean isLive, boolean isDeleted);
    Optional<Merchant> findByTestPublicKeyAndIsDeleted(String key, boolean isDeleted);
    Optional<Merchant> findByProductionPublicKeyAndIsLiveAndIsDeleted(String key, boolean isLive, boolean isDeleted);

    Optional<Merchant> findByIdAndIsLiveAndIsDeleted(long id, boolean isLive, boolean isDeleted);
}
