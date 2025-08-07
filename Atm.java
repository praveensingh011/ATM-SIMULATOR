import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        final int USER_PIN = 1234;       // predefined correct PIN
        double balance = 10000.0;        // initial balance
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = scanner.nextInt();

        if (enteredPin != USER_PIN) {
            System.out.println("Incorrect PIN. Access Denied!");
            return;
        }

        int choice;

        do {
            System.out.println("\n==== ATM MENU ====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Your current balance is ₹%.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    if (depositAmount <= 0) {
                        System.out.println("Enter a valid amount.");
                    } else {
                        balance += depositAmount;
                        System.out.printf("₹%.2f deposited successfully.%n", depositAmount);
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    if (withdrawAmount <= 0) {
                        System.out.println("Enter a valid amount.");
                    } else if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance -= withdrawAmount;
                        System.out.printf("₹%.2f withdrawn successfully.%n", withdrawAmount);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}