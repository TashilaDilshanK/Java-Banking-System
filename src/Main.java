import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            // Console menu eka display karanawa
            System.out.println("\n=== Console Banking System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Show All Accounts");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // newline character eka clear karanawa

            switch (choice) {
                case 1:
                    System.out.print("Enter holder name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter account number: ");
                    String accNo = scanner.nextLine();
                    System.out.print("Enter initial balance: ");
                    double initBalance = scanner.nextDouble();
                    bank.createAccount(name, accNo, initBalance);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    String depAcc = scanner.nextLine();
                    System.out.print("Enter deposit amount: ");
                    double depAmount = scanner.nextDouble();
                    bank.depositToAccount(depAcc, depAmount);
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    String witAcc = scanner.nextLine();
                    System.out.print("Enter withdraw amount: ");
                    double witAmount = scanner.nextDouble();
                    bank.withdrawFromAccount(witAcc, witAmount);
                    break;

                case 4:
                    System.out.print("From account number: ");
                    String fromAcc = scanner.nextLine();
                    System.out.print("To account number: ");
                    String toAcc = scanner.nextLine();
                    System.out.print("Enter transfer amount: ");
                    double trAmount = scanner.nextDouble();
                    bank.transfer(fromAcc, toAcc, trAmount);
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    String checkAcc = scanner.nextLine();
                    Account found = bank.getAccount(checkAcc);
                    if (found != null) {
                        System.out.println("Balance for " + found.getAccountNumber() + ": " + found.getBalance());
                    } else {
                        System.out.println("Account not found");
                    }
                    break;

                case 6:
                    bank.showAllAccounts();
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting Banking System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}