package com.spring.boot.repo;

import com.spring.boot.model.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransferRepo extends JpaRepository<Transfer, Long> {
    Optional<Transfer> findBySenderAccountNumber(String accountNumber);

    List<Transfer> findAllBySenderAccountNumber(String senderAccountNumber);
}
