package org.example;

import java.math.BigDecimal;

public record StatementDTO(String accountNumber, String accountType, BigDecimal balance) {

    public static String UNKNOWN = "UNKNOWN";

    public StatementDTO { // konstrukt kompaktowy
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Numer konta jest wymagany");
        }

        accountNumber = accountNumber.toUpperCase(); // przpusanie do PARAMETRU
    }

    public String formatted() {
        return String.format("%s [%s] - %.2f zł", accountNumber, accountType, balance);
    }

    public static StatementDTO from(BankAccount other) {
        return new StatementDTO(other.getAccountNumber(), other.getAccountType(), other.getBalance());
    }
}
