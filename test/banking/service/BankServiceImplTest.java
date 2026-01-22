package banking.service;

import banking.exception.InsufficientFundsException;
import banking.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankServiceImplTest {

    private BankService bankService;

    @BeforeEach
    void setUp() {
        Account account = new Account(100.0);
        bankService = new BankServiceImpl(account);
    }

    @Test
    void deposit_shouldIncreaseBalance_whenAmountIsPositive() {
        bankService.deposit(50.0);
        assertEquals(150.0, bankService.getBalance());
    }

    @Test
    void deposit_shouldThrowException_whenAmountIsNegative() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> bankService.deposit(-10.0));

        assertEquals("Deposit amount must be positive", exception.getMessage());
    }

    @Test
    void withdraw_shouldDecreaseBalance_whenSufficientFunds() {
        bankService.withdraw(40.0);
        assertEquals(60.0, bankService.getBalance());
    }

    @Test
    void withdraw_shouldThrowException_whenInsufficientFunds() {
        InsufficientFundsException exception =
                assertThrows(InsufficientFundsException.class,
                        () -> bankService.withdraw(200.0));

        assertEquals("Insufficient funds", exception.getMessage());
    }

    @Test
    void withdraw_shouldThrowException_whenAmountIsNegative() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> bankService.withdraw(-5.0));

        assertEquals("Withdraw amount must be positive", exception.getMessage());
    }
}
