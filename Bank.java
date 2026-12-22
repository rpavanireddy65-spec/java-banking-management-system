import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts = new HashMap<>();

    public void openAccount(Account account) {

        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Account number already exists.");
        }

        accounts.put(account.getAccountNumber(), account);

        System.out.println("Account opened successfully.");
    }

    public Account findAccount(String number) {

        Account account = accounts.get(number);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account does not exist.");
        }

        return account;
    }

    public void transfer(String from, String to, double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be positive.");
        }

        Account sender = findAccount(from);
        Account receiver = findAccount(to);

        if (sender == receiver) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account.");
        }

        // Withdraw first so an invalid transfer cannot credit money.
        sender.withdraw(amount);

        try {
            receiver.deposit(amount);
        } catch (RuntimeException exception) {
            // Restore the sender if the receiving operation fails.
            sender.deposit(amount);
            throw exception;
        }

        System.out.println("Transfer completed successfully.");
    }
}