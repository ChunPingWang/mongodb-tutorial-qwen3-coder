package com.course.m05springdatacrud.repository;

import com.course.m05springdatacrud.domain.BankAccount;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BankAccountRepository extends MongoRepository<BankAccount, String> {

    Optional<BankAccount> findByAccountNumber(String accountNumber);

    List<BankAccount> findByCustomerId(String customerId);

    List<BankAccount> findByStatus(BankAccount.AccountStatus status);

    boolean existsByAccountNumber(String accountNumber);
}
