package com.course.m05springdatacrud;

import com.course.m05springdatacrud.domain.BankAccount;
import com.course.m05springdatacrud.repository.BankAccountRepository;
import com.course.m05springdatacrud.service.BankAccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class BankAccountServiceTest {

    @Autowired
    private BankAccountService bankAccountService;

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Test
    void shouldCreateAccount() {
        var account = bankAccountService.createAccount("C001", new BigDecimal("10000"));
        
        assertThat(account.getId()).isNotNull();
        assertThat(account.getAccountNumber()).startsWith("A");
        assertThat(account.getCustomerId()).isEqualTo("C001");
        assertThat(account.getBalance()).isEqualByComparingTo(new BigDecimal("10000"));
        assertThat(account.getStatus()).isEqualTo(BankAccount.AccountStatus.ACTIVE);
    }

    @Test
    void shouldDeposit() {
        var account = bankAccountService.createAccount("C002", new BigDecimal("10000"));
        
        var updated = bankAccountService.deposit(account.getAccountNumber(), new BigDecimal("5000"));
        
        assertThat(updated.getBalance()).isEqualByComparingTo(new BigDecimal("15000"));
    }

    @Test
    void shouldWithdraw() {
        var account = bankAccountService.createAccount("C003", new BigDecimal("10000"));
        
        var updated = bankAccountService.withdraw(account.getAccountNumber(), new BigDecimal("3000"));
        
        assertThat(updated.getBalance()).isEqualByComparingTo(new BigDecimal("7000"));
    }

    @Test
    void shouldFreezeAccount() {
        var account = bankAccountService.createAccount("C004", new BigDecimal("10000"));
        
        var frozen = bankAccountService.freeze(account.getAccountNumber());
        
        assertThat(frozen.getStatus()).isEqualTo(BankAccount.AccountStatus.FROZEN);
    }
}
