package com.dox.doxygen;

import org.springframework.stereotype.Component;

/**
 * Represents a card-based account (e.g., debit card).
 * Inherits from BankAccount.
 */
public class CardAccount extends BankAccount{
    private String cardNumber;

    /**
     * Creates a new card account with an initial balance and card number.
     * @param initialBalance starting balance
     * @param cardNumber the associated card number
     */
    public CardAccount(double initialBalance, String cardNumber) {
        super(initialBalance);
        this.cardNumber = cardNumber;
    }

    /**
     * Returns the card number.
     * @return the card number
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Makes a payment using the card.
     * @param amount the amount to pay
     */
    public void makePayment(double amount) {
        withdraw(amount);
    }
}
