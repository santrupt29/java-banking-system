package banking;

import banking.model.Account;
import banking.service.BankService;
import banking.service.BankServiceImpl;
import banking.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {
        Account account = new Account();
        BankService bankService = new BankServiceImpl(account);
        ConsoleUI ui = new ConsoleUI(bankService);
        ui.start();
    }
}
