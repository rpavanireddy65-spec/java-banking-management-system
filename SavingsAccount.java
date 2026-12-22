public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(String number, String name,
                          double balance, double minimumBalance,
                          double interestRate) {

        super(number, name, balance);

        if (minimumBalance < 0 || balance < minimumBalance
                || interestRate < 0) {
            throw new IllegalArgumentException(
                    "Invalid savings account details.");
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        if (balance - amount < minimumBalance) {
            throw new InsufficientFundsException(
                    "Withdrawal denied! Minimum balance must be maintained.");
        }

        balance -= amount;

        history.add(new Transaction("Withdrawal", amount, balance));

        System.out.println("Savings withdrawal successful.");
    }

    public void addInterest() {

        double interest = balance * interestRate / 100;

        balance += interest;

        history.add(new Transaction("Interest", interest, balance));
    }
}