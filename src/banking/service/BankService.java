package banking.service;

public interface BankService {

    void deposit(double amount);

    void withdraw(double amount);

    double getBalance();
}
