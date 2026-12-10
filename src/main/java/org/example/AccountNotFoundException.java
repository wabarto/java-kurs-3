package org.example;

public class AccountNotFoundException extends BankException {
    private final String accountNumber;

    AccountNotFoundException(String accountNumber) {
        super("Account does not exist: " + accountNumber, "ACCOUNT_NOT_FOUND");
        this.accountNumber = accountNumber;
    }

}
