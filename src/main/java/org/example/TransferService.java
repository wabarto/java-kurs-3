package org.example;

import java.math.BigDecimal;

// dependency injection
public class TransferService {
    private final Notifier notifier;

    public TransferService(Notifier notifier) {
        if (notifier == null) {
            throw new IllegalArgumentException("Notifier is required");
        }

        this.notifier = notifier;
    }

    public void transfer(BankAccount from, BankAccount to, BigDecimal amount) {
        from.withdraw(amount);
        to.deposit(amount);
        notifier.send(String.format("Przelew %.2f zł z %s na %s", amount, from.getAccountNumber(), to.getAccountNumber()));
    }
}
