import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Authentication settings
        final int CORRECT_PIN = 1234;
        final int MAX_ATTEMPTS = 3;
        int attempts = 0;
        boolean isAuthenticated = false;

        // PIN verification using a while loop
        while (attempts < MAX_ATTEMPTS && !isAuthenticated) {
            System.out.print("Enter your PIN: ");
            int enteredPin = scanner.nextInt();
            attempts++;

            if (enteredPin == CORRECT_PIN) {
                isAuthenticated = true;
                System.out.println("Login successful!\n");
            } else {
                System.out.println("Incorrect PIN. Attempts remaining: " + (MAX_ATTEMPTS - attempts));
            }
        }

        // Exit if authentication fails
        if (!isAuthenticated) {
            System.out.println("Maximum attempts reached. Card blocked.");
            scanner.close();
            return;
        }

        // Account data and transaction history array
        double balance = 1000.00; // Starting balance
        String[] transactions = new String[100];
        int transactionCount = 0;
        int choice = 0;

        // Main menu loop
        while (choice != 5) {
            System.out.println("=== ATM Main Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Current Balance: $%.2f%n%n", balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    if (depositAmount > 0) {
                        balance += depositAmount;
                        if (transactionCount < transactions.length) {
                            transactions[transactionCount] = String.format("Deposited: +$%.2f", depositAmount);
                            transactionCount++;
                        }
                        System.out.printf("Successfully deposited $%.2f%n%n", depositAmount);
                    } else {
                        System.out.println("Invalid amount. Please enter a positive value.\n");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    if (withdrawAmount <= 0) {
                        System.out.println("Invalid amount. Please enter a positive value.\n");
                    } else if (withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        if (transactionCount < transactions.length) {
                            transactions[transactionCount] = String.format("Withdrew: -$%.2f", withdrawAmount);
                            transactionCount++;
                        }
                        System.out.printf("Successfully withdrew $%.2f%n%n", withdrawAmount);
                    } else {
                        System.out.println("Error: Insufficient balance.\n");
                    }
                    break;

                case 4:
                    System.out.println("--- Transaction History ---");
                    if (transactionCount == 0) {
                        System.out.println("No transactions recorded yet.");
                    } else {
                        // Display transactions in order using a for loop
                        for (int i = 0; i < transactionCount; i++) {
                            System.out.println((i + 1) + ". " + transactions[i]);
                        }
                    }
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Thank you for using the BANK OF SOUTH SUDAN. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }

        scanner.close();
    }
}