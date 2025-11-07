package app;

import repository.AccountRepository;
import repository.TransactionRepository;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ✅ Shared repositories
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        // ✅ Use shared instances in BankService
        BankService bankService = new BankServiceImpl(accountRepository, transactionRepository);

        boolean running = true;
        System.out.println("Welcome to Console Bank");

        while (running) {
            System.out.println("""
                     1) Open Account
                     2) Deposit
                     3) Withdraw 
                     4) Transfer 
                     5) Account Statement 
                     6) List Accounts 
                     0) Exit 
                    """);

            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> openAccount(scanner, bankService);
                case "2" -> deposit(scanner, bankService);
                case "3" -> withdraw(scanner, bankService);
                case "4" -> transfer(scanner, bankService);
                case "5" -> statement(scanner, bankService);
                case "6" -> listAccounts(bankService);
                case "0" -> running = false;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("Thank you for using Console Bank!");
    }

    private static void openAccount(Scanner scanner, BankService bankService) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Customer Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Account Type (SAVINGS/CURRENT): ");
        String type = scanner.nextLine().trim();

        System.out.print("Initial Deposit (optional, blank for 0): ");
        String input = scanner.nextLine().trim();
        double initial = input.isEmpty() ? 0.0 : Double.parseDouble(input);

        String accountNumber = bankService.openAccount(name, email, type);

        if (initial > 0)
            bankService.deposit(accountNumber, initial, "Initial Deposit");

        System.out.println("✅ Account opened successfully! Account Number: " + accountNumber);
    }

    private static void deposit(Scanner scanner, BankService bankService) {
        System.out.print("Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        bankService.deposit(accountNumber, amount, "Deposit");
        System.out.println("✅ Amount deposited successfully!");
    }

    private static void withdraw(Scanner scanner, BankService bankService) {
        System.out.print("Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        bankService.withdraw(accountNumber, amount, "Withdraw");
        System.out.println("✅ Amount withdrawn successfully!");
    }

    private static void transfer(Scanner scanner, BankService bankService) {
        System.out.print("From Account: ");
        String from = scanner.nextLine().trim();

        System.out.print("To Account: ");
        String to = scanner.nextLine().trim();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        bankService.transfer(from, to, amount, "Transfer");
        System.out.println("✅ Transfer completed successfully!");
    }

    private static void statement(Scanner scanner, BankService bankService) {
        System.out.print("Account Number: ");
        String account = scanner.nextLine().trim();

        var transactions = bankService.getStatement(account);

        if (transactions.isEmpty()) {
            System.out.println("⚠️  No transactions found for this account.");
            return;
        }

        System.out.println("-----------------------------------------------------------");
        System.out.println("Timestamp             | Type          | Amount     | Note");
        System.out.println("-----------------------------------------------------------");

        transactions.forEach(t ->
                System.out.println(t.getTimestamp() + " | " + t.getType() + " | " + t.getAmount() + " | " + t.getNote())
        );

        System.out.println("-----------------------------------------------------------");
    }

    private static void listAccounts(BankService bankService) {
        bankService.listAccounts().forEach(a ->
                System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance()));
    }
}
