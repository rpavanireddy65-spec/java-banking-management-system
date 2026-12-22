import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    protected String accountNumber;
    protected String holderName;
    protected double balance;

    protected List<Transaction> history;

    public Account(String accountNumber, String holderName,
                   double initialBalance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;

        history = new ArrayList<>();

        if (initialBalance > 0) {
            history.add(new Transaction(
                    "Opening Balance", initialBalance, balance));
        }
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be positive.");
        }

        balance += amount;

        history.add(new Transaction("Deposit", amount, balance));

        System.out.println("Money deposited successfully.");
    }

    public abstract void withdraw(double amount)
            throws InsufficientFundsException;

    public void printStatement() {

        System.out.println("\n========== ACCOUNT STATEMENT ==========");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Current Balance: " + balance);

        System.out.println("\nDate and Time          Type            Amount       Balance");
        System.out.println("------------------------------------------------------------");

        for (Transaction transaction : history) {
            transaction.display();
        }

        System.out.println("============================================================");
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }
}