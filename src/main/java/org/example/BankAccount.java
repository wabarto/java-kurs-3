package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// sealed - typ z zamknieta lista podtypow
// po permits wymieniamy klasy, ktore moga go implementowac
// kazda klasa po permits musi zadeklarowac co z dziedziczeniem dalej
// final - nikt nie moze dziedziczyc
// sealed - dziedziczyc moga tylko Ci ktorych wymienie po permits
// non-sealed - dziedziczyc moze kazdy
sealed abstract class BankAccount implements Comparable<BankAccount> permits SavingsAccount, CheckingAccount {
    private final String accountNumber; // final - ustawiany raz
    private BigDecimal balance; // private - niedostepne z zewnatrz
    private static int accountsCreated = 0; // jedno na klase
    private static final double MIN_INITIAL_BALANCE = 0.0; // stala
    private static int nextNumber = 100;

    private int transactionCount;

    private AccountStatus status = AccountStatus.ACTIVE;

    private final List<String> history = new ArrayList<>();

    // konstruktor prywatny idzie w parze z metodami wytworczymi po to zeby ich nie omijac przy tworzeniu obiektu
//    private BankAccount(String accountNumber, double balance) {
//        if (accountNumber == null || accountNumber.isBlank()) {
//            throw new IllegalArgumentException("Numer konta jest wymagany");
//        }
//
//        if (balance < 0) {
//            throw new IllegalArgumentException("Saldo nie moze byc ujemne");
//        }
//
//        this.accountNumber = accountNumber;
//        this.balance = balance;
//        history.add("WPLATA:" + balance);
//    }

    public BankAccount(String accountNumber, BigDecimal balance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Numer konta jest wymagany");
        }

        if (balance.signum() < 0) {
            throw new IllegalArgumentException("Saldo nie moze byc ujemne");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        history.add("WPLATA:" + balance);
    }


    // constructor chaining
    public BankAccount(String accountNumber) {
        this(accountNumber, new BigDecimal("0.0")); // musi byc pierwsza instrukcja
    }

    public BankAccount(BankAccount other) {
        this(other.accountNumber, other.balance);
        this.history.addAll(other.history);
    }

    public abstract String getAccountType();

    public abstract double getMonthlyCost();

    // metoda wytworcza - statyczna metoda zwracajaca obiekt swojej klasy
//    public static BankAccount open(double initialBalance) {
//        return new BankAccount("PL" + ++nextNumber, initialBalance);
//    }

//    public static BankAccount openWithBonus(double initialBalance) {
//        BankAccount account = open(initialBalance);
//        account.deposit(150);
//        return account;
//    }

    public BigDecimal getBalance() {
        return balance;
    }

    // metoda biznesowa
    public void withdraw(BigDecimal amount) {
        if (balance.signum() <= 0) {
            throw new IllegalArgumentException("Kwota wyplaty musi byc dodatnia");
        }

        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException(amount, balance);
        }

        if (!status.canWithdraw()) {
            throw new IllegalStateException("Wyplata niemozliwa");
        }

         balance = balance.subtract(amount);
    }


    // overload
    public void deposit(BigDecimal amount) {
        deposit(amount, "WPŁATA");
    }

    // overload
    public void deposit(BigDecimal amount, String description) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Kwota wplaty musi byc dodatnia");
        }

        balance = balance.add(amount);
        history.add(description);
    }

//    public void setBalance(double balance) {
//        this.balance = balance;
//    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public List<String> getHistory() {
//        return List.copyOf(history);
        return new ArrayList<>(history);
    }

    public static int getAccountsCreated() {
        return accountsCreated;
    }

    public void depositAll(BigDecimal... amounts) { // varargs, tylko jeden w metodzie i tylko na koncu
        for (BigDecimal amount : amounts) {
            deposit(amount);
        }
    }

    @Override
    public String toString() {
        return String.format("BankAccount[%s, saldo=%.2f]", accountNumber, balance);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        BankAccount other = (BankAccount) o;
        return Objects.equals(accountNumber, other.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);

    }

    public String getDescription() {
        return String.format("%s: %.2f zł", accountNumber, balance);
    }


    // final na metodzie - nie da sie jej nadpisac
    public final String formatBalance() {
        return String.format("%.2f PLN", balance);
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public int getTransactionCount() {
        return transactionCount;
    }


    @Override
    public int compareTo(BankAccount other) {
        return this.accountNumber.compareTo(other.accountNumber);
    }

}
