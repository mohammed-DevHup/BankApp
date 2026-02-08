import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class BankService {
    private List<Account> accounts = new ArrayList<>();

    
    private boolean isAccountExist(int accountNumber) {
        return findAccount(accountNumber) != null;
    }

    private Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) return acc;
        }
        return null;
    }

    
    public void createAccount(Scanner scanner) {
        System.out.println("Select account type: 1. Salary 2. Savings 3. Current");
        int type = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        int number;
        while (true) {
            System.out.print("Enter Account Number: ");
            number = scanner.nextInt();
            scanner.nextLine();

            if (!isAccountExist(number)) break;
            System.out.println("Account number exists. Use a different number.");
        }

        int balance;
        while (true) {
            System.out.print("Enter Initial Balance: ");
            balance = scanner.nextInt();
            scanner.nextLine();

           int minBalance;
            switch (type) {
                case 1: minBalance = 0; break;      
                case 2: minBalance = 1000; break;    
                case 3: minBalance = 1000; break;    
                default:
                    System.out.println("Invalid account type!");
                    return;
            }

            if (balance >= minBalance) break;
            System.out.println("Initial balance must be at least " + minBalance);
        }

        Account newAccount;
        switch (type) {
            case 1:
                newAccount = new SalaryAccount(name, number, balance);
                break;
            case 2:
                newAccount = new SavingsAccount(name, number, balance);
                break;
            case 3:
                newAccount = new CurrentAccount(name, number, balance);
                break;
            default:
                return; 
        }

        accounts.add(newAccount);
        System.out.println("Account created successfully!");
    }

    
    public void deposit(Scanner scanner) {
        System.out.print("Enter Account Number: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        Account acc = findAccount(number);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("Deposit must be positive!");
            return;
        }

        acc.deposit(amount);
        System.out.println("Deposit successful! Current Balance: " + acc.getBalance());
    }

    // السحب
    public void withdraw(Scanner scanner) {
        System.out.print("Enter Account Number: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        Account acc = findAccount(number);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("Withdrawal must be positive!");
            return;
        }

        if (acc.withdraw(amount)) {
            System.out.println("Withdrawal successful! Current Balance: " + acc.getBalance());
        } else {
            System.out.println("Cannot withdraw. Minimum balance requirement not met.");
        }
    }
public void transfer(Scanner scanner) {
    System.out.print("Enter sender account number: ");
    int senderNumber = scanner.nextInt();
    scanner.nextLine();

    Account sender = findAccount(senderNumber);
    if (sender == null) {
        System.out.println("Sender account not found!");
        return;
    }

    System.out.print("Enter receiver account number: ");
    int receiverNumber = scanner.nextInt();
    scanner.nextLine();

    Account receiver = findAccount(receiverNumber);
    if (receiver == null) {
        System.out.println("Receiver account not found!");
        return;
    }

    System.out.print("Enter amount to transfer: ");
    int amount = scanner.nextInt();
    scanner.nextLine();

    if (amount <= 0) {
        System.out.println("Transfer amount must be positive!");
        return;
    }

   
    if (!sender.withdraw(amount)) {
        System.out.println("Cannot transfer. Sender does not have enough balance respecting minimum limit!");
        return;
    }

    receiver.deposit(amount);
    System.out.println("Transfer successful!");
    System.out.println("Sender new balance: " + sender.getBalance());
    System.out.println("Receiver new balance: " + receiver.getBalance());
}
    
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts to display.");
            return;
        }
        for (Account acc : accounts) {
            acc.display();
        }
    }
}