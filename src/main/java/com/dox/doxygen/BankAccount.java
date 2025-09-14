package com.dox.doxygen;

/**
 * Represents a bank account with deposit and withdrawal operations.
 */
public class BankAccount {
    protected double balance;

    /**
     * Creates a new bank account with an initial balance.
     * @param initialBalance starting balance
     */
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    /**
     * Deposits money into the account.
     * @param amount the amount to deposit
     */
    public void deposit(double amount) {
        balance += amount;
    }

    /**
     * Withdraws money from the account.
     * @param amount the amount to withdraw
     * @throws IllegalArgumentException if balance is insufficient
     */
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
    }

    /**
     * Returns the current balance.
     * @return the account balance
     */
    public double getBalance() {
        return balance;
    }
}
