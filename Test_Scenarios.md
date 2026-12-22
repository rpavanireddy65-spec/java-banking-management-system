Test Scenarios – Java Banking Management System
1. Introduction

This document contains the test scenarios for the Java Banking Management System.

The purpose of testing is to verify that account creation, deposits, withdrawals, transfers, overdraft facilities, and transaction history work correctly.

Testing is performed using JUnit 5.

2. Test Scenarios
Test ID	Test Scenario	Expected Result
TS01	Create a savings account with valid details	Account should be created successfully
TS02	Create a current account with valid details	Account should be created successfully
TS03	Create an account with a negative initial balance	Invalid account details should be rejected
TS04	Deposit a valid amount	Balance should increase
TS05	Deposit zero amount	IllegalArgumentException should occur
TS06	Deposit a negative amount	IllegalArgumentException should occur
TS07	Withdraw an amount within the available savings balance	Withdrawal should succeed
TS08	Withdraw an amount that violates the minimum balance	InsufficientFundsException should occur
TS09	Withdraw an amount within the current account overdraft limit	Withdrawal should succeed
TS10	Withdraw beyond the overdraft limit	InsufficientFundsException should occur
TS11	Transfer money between two valid accounts	Sender balance decreases and receiver balance increases
TS12	Transfer more money than the sender can withdraw	Transfer should fail
TS13	Transfer money to the same account	Transfer should be rejected
TS14	Transfer a negative amount	Transfer should be rejected
TS15	Print account statement	Transaction history should be displayed
TS16	Add interest to a savings account	Balance should increase by the interest amount
TS17	Attempt to find a nonexistent account	Appropriate error should be displayed
TS18	Open an account with an existing account number	Duplicate account should be rejected
3. JUnit Test Cases

The following test cases are implemented in BankTest.java.

TC01 – Deposit Test

Objective: Verify that money is deposited correctly.

Initial balance: 5000
Deposit amount: 2000
Expected balance: 7000
Expected result: Pass
TC02 – Savings Withdrawal Test

Objective: Verify a successful withdrawal.

Initial balance: 5000
Minimum balance: 1000
Withdrawal amount: 2000
Expected balance: 3000
Expected result: Pass
TC03 – Minimum Balance Restriction Test

Objective: Verify that the minimum balance is maintained.

Initial balance: 5000
Minimum balance: 2000
Withdrawal amount: 3500
Expected result: InsufficientFundsException
TC04 – Current Account Overdraft Test

Objective: Verify withdrawal using the overdraft facility.

Initial balance: 3000
Overdraft limit: 2000
Withdrawal amount: 4000
Expected balance: -1000
Expected result: Pass
TC05 – Overdraft Limit Test

Objective: Verify that withdrawals cannot exceed the overdraft limit.

Initial balance: 3000
Overdraft limit: 1000
Withdrawal amount: 5000
Expected result: InsufficientFundsException
TC06 – Successful Transfer Test

Objective: Verify money transfer between two accounts.

Sender initial balance: 10000
Receiver initial balance: 2000
Transfer amount: 3000
Expected sender balance: 7000
Expected receiver balance: 5000
Expected result: Pass
TC07 – Insufficient Funds Transfer Test

Objective: Verify that an invalid transfer is rejected.

Sender initial balance: 3000
Receiver initial balance: 2000
Sender minimum balance: 1000
Transfer amount: 3000
Expected result: InsufficientFundsException
Both balances should remain unchanged.
TC08 – Same Account Transfer Test

Objective: Verify that an account cannot transfer money to itself.

Account number: 110
Transfer amount: 1000
Expected result: IllegalArgumentException
4. Test Execution Summary
Category	Number of Tests
Deposit	1
Savings withdrawal	2
Current account withdrawal	2
Money transfer	3
Total	8
5. Conclusion

The JUnit test cases verify the main banking operations, including deposits, withdrawals, minimum balance restrictions, overdraft facilities, and money transfers.

The application is designed to handle invalid operations through exception handling and maintain accurate account balances during successful transactions.
