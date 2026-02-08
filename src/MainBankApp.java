
import java.util.Scanner;

public class MainBankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankService bankService = new BankService();
        int choice;

        do {
            System.out.println("\nAvailable Choices:");
            System.out.println("1. Create a new Account");
            System.out.println("2. Display all Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

           switch (choice) {
                case 1:
                    bankService.createAccount(scanner);
                    break;
                case 2:
                    bankService.displayAllAccounts();
                    break;
                case 3:
                    bankService.deposit(scanner);
                    break;
                case 4:
                    bankService.withdraw(scanner);
                    break;
               case 5:
                    bankService.transfer(scanner);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}