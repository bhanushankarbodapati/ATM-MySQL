import java.util.Scanner;

public class ATMSystem {
    private Scanner scanner;

    public ATMSystem() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("===== Welcome to the ATM System =====");
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        BankAccount account = new BankAccount(accNum, pin);

        if (!account.authenticate()) {
            System.out.println("❌ Invalid credentials. Access denied!");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println("💰 Balance: ₹" + account.getBalance());
                case 2 -> {
                    System.out.print("Enter amount to deposit: ");
                    double amt = scanner.nextDouble();
                    account.deposit(amt);
                }
                case 3 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double amt = scanner.nextDouble();
                    account.withdraw(amt);
                }
                case 4 -> account.showMiniStatement();
                case 5 -> System.out.println("👋 Thank you for using the ATM!");
                default -> System.out.println("❌ Invalid choice.");
            }
        } while (choice != 5);
    }
}
