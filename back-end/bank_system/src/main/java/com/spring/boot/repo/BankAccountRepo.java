package com.spring.boot.repo;

import com.spring.boot.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountRepo  extends JpaRepository<BankAccount, Integer> {
}
