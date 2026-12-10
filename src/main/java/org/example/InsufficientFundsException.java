package org.example;

import java.math.BigDecimal;

public class InsufficientFundsException extends BankException {
    private final BigDecimal requested;

    private final BigDecimal available;

    InsufficientFundsException(BigDecimal requested, BigDecimal available) {
        super("No balance, requested %.2f, available %.2f".formatted(requested, available), "INSUFFICIENT_FUNDS");
        this.requested = requested;
        this.available = available;
    }
}
