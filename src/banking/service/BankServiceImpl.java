package banking.service;

import banking.exception.InsufficientFundsException;
import banking.model.Account;

public class BankServiceImpl implements BankService {

    private final Account account;

    public BankServiceImpl(Account account) {
        this.account = account;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        account.setBalance(account.getBalance() + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (amount > account.getBalance()) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        account.setBalance(account.getBalance() - amount);
    }

    @Override
    public double getBalance() {
        return account.getBalance();
    }
}
