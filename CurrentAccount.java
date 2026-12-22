public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String number, String name,
                          double balance, double overdraftLimit) {

        super(number, name, balance);

        if (balance < 0 || overdraftLimit < 0) {
            throw new IllegalArgumentException(
                    "Invalid current account details.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        if (balance - amount < -overdraftLimit) {
            throw new InsufficientFundsException(
                    "Overdraft limit exceeded!");
        }

        balance -= amount;

        history.add(new Transaction("Withdrawal", amount, balance));

        System.out.println("Current account withdrawal successful.");
    }
}