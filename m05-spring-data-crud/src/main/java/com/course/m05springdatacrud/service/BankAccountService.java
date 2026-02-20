package com.course.m05springdatacrud.service;

import com.course.m05springdatacrud.domain.BankAccount;
import com.course.m05springdatacrud.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankAccountService {

    private final BankAccountRepository repository;

    public BankAccountService(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccount createAccount(String customerId, BigDecimal initialBalance) {
        if (initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("初始餘額不能為負數");
        }
        
        String accountNumber = generateAccountNumber();
        var account = new BankAccount(accountNumber, customerId, initialBalance);
        return repository.save(account);
    }

    public Optional<BankAccount> getAccount(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

    public List<BankAccount> getAccountsByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }

    public BankAccount deposit(String accountNumber, BigDecimal amount) {
        var account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("帳戶不存在"));
        
        account.deposit(amount);
        return repository.save(account);
    }

    public BankAccount withdraw(String accountNumber, BigDecimal amount) {
        var account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("帳戶不存在"));
        
        if (account.getStatus() != BankAccount.AccountStatus.ACTIVE) {
            throw new IllegalStateException("帳戶狀態異常，無法提款");
        }
        
        account.withdraw(amount);
        return repository.save(account);
    }

    public BankAccount freeze(String accountNumber) {
        var account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("帳戶不存在"));
        
        account.freeze();
        return repository.save(account);
    }

    private String generateAccountNumber() {
        return "A" + System.currentTimeMillis();
    }
}
