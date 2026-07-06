import java.util.Scanner;

public class Bankaccount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 0;
        int choice;
        double amount;

        while (true) {

            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    amount = sc.nextDouble();
                    balance = balance + amount;
                    System.out.println("Deposited successfully!");
                    break;

                case 2:
                    System.out.print("Enter withdraw amount: ");
                    amount = sc.nextDouble();

                    if (amount <= balance) {
                        balance = balance - amount;
                        System.out.println("Withdraw successful!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: " + balance);
                    break;

                case 4:
                    System.out.println("Thank you !");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}