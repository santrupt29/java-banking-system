package banking.ui;

import banking.service.BankService;

import java.util.Scanner;

public class ConsoleUI {

    private final BankService bankService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(BankService bankService) {
        this.bankService = bankService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1 -> showBalance();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> running = false;
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Thank you! Have a nice day!");
        scanner.close();
    }

    private void printMenu() {
        System.out.println("***************");
        System.out.println("BANKING PROGRAM");
        System.out.println("***************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private void showBalance() {
        System.out.printf("Balance: $%.2f%n", bankService.getBalance());
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        bankService.deposit(amount);
        System.out.println("Deposit successful");
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        bankService.withdraw(amount);
        System.out.println("Withdrawal successful");
    }
}
