import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int choice;

        do {
            System.out.println("\n========== BANK MANAGEMENT SYSTEM ==========");
            System.out.println("1. Open Savings Account");
            System.out.println("2. Open Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Print Account Statement");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Account Number: ");
                        String sn = sc.nextLine();

                        System.out.print("Holder Name: ");
                        String sh = sc.nextLine();

                        System.out.print("Initial Balance: ");
                        double sb = sc.nextDouble();

                        System.out.print("Minimum Balance: ");
                        double min = sc.nextDouble();

                        System.out.print("Interest Rate (%): ");
                        double rate = sc.nextDouble();

                        bank.openAccount(
                                new SavingsAccount(sn, sh, sb, min, rate));
                        break;

                    case 2:
                        System.out.print("Account Number: ");
                        String cn = sc.nextLine();

                        System.out.print("Holder Name: ");
                        String ch = sc.nextLine();

                        System.out.print("Initial Balance: ");
                        double cb = sc.nextDouble();

                        System.out.print("Overdraft Limit: ");
                        double limit = sc.nextDouble();

                        bank.openAccount(
                                new CurrentAccount(cn, ch, cb, limit));
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        String da = sc.nextLine();

                        System.out.print("Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        bank.findAccount(da).deposit(deposit);
                        break;

                    case 4:
                        System.out.print("Account Number: ");
                        String wa = sc.nextLine();

                        System.out.print("Withdrawal Amount: ");
                        double withdrawal = sc.nextDouble();

                        bank.findAccount(wa).withdraw(withdrawal);
                        break;

                    case 5:
                        System.out.print("Sender Account: ");
                        String sender = sc.nextLine();

                        System.out.print("Receiver Account: ");
                        String receiver = sc.nextLine();

                        System.out.print("Transfer Amount: ");
                        double amount = sc.nextDouble();

                        bank.transfer(sender, receiver, amount);
                        break;

                    case 6:
                        System.out.print("Account Number: ");
                        String accountNo = sc.nextLine();

                        bank.findAccount(accountNo).printStatement();
                        break;

                    case 7:
                        System.out.println("Thank you for using our bank!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InsufficientFundsException |
                     IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 7);

        sc.close();
    }
}