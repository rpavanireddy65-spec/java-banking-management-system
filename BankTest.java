import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    void testDeposit() {

        SavingsAccount account =
                new SavingsAccount("101", "Arun", 5000, 1000, 5);

        account.deposit(2000);

        assertEquals(7000, account.getBalance());
    }

    @Test
    void testSavingsWithdrawal() throws InsufficientFundsException {

        SavingsAccount account =
                new SavingsAccount("102", "Ravi", 5000, 1000, 5);

        account.withdraw(2000);

        assertEquals(3000, account.getBalance());
    }

    @Test
    void testSavingsMinimumBalance() {

        SavingsAccount account =
                new SavingsAccount("103", "Kiran", 5000, 2000, 4);

        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(3500));

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testCurrentAccountOverdraft()
            throws InsufficientFundsException {

        CurrentAccount account =
                new CurrentAccount("104", "Raj", 3000, 2000);

        account.withdraw(4000);

        assertEquals(-1000, account.getBalance());
    }

    @Test
    void testOverdraftLimitExceeded() {

        CurrentAccount account =
                new CurrentAccount("105", "Sam", 3000, 1000);

        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(5000));

        assertEquals(3000, account.getBalance());
    }

    @Test
    void testSuccessfulTransfer()
            throws InsufficientFundsException {

        Bank bank = new Bank();

        SavingsAccount sender =
                new SavingsAccount("106", "A", 10000, 1000, 5);

        SavingsAccount receiver =
                new SavingsAccount("107", "B", 2000, 1000, 5);

        bank.openAccount(sender);
        bank.openAccount(receiver);

        bank.transfer("106", "107", 3000);

        assertEquals(7000, sender.getBalance());
        assertEquals(5000, receiver.getBalance());
    }

    @Test
    void testTransferWithInsufficientFunds() {

        Bank bank = new Bank();

        SavingsAccount sender =
                new SavingsAccount("108", "A", 3000, 1000, 5);

        SavingsAccount receiver =
                new SavingsAccount("109", "B", 2000, 1000, 5);

        bank.openAccount(sender);
        bank.openAccount(receiver);

        assertThrows(InsufficientFundsException.class,
                () -> bank.transfer("108", "109", 3000));

        assertEquals(3000, sender.getBalance());
        assertEquals(2000, receiver.getBalance());
    }

    @Test
    void testTransferToSameAccount() {

        Bank bank = new Bank();

        SavingsAccount account =
                new SavingsAccount("110", "A", 5000, 1000, 5);

        bank.openAccount(account);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer("110", "110", 1000));

        assertEquals(5000, account.getBalance());
    }
}