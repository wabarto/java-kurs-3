package org.example;

import java.math.BigDecimal;

@Audited("HIGH")
public final class SavingsAccount extends BankAccount {
    private final BigDecimal interestRate;

    public SavingsAccount(String accountNumber, BigDecimal balance, BigDecimal interestRate) {
        super(accountNumber, balance);

        if (interestRate.signum() < 0) {
            throw new IllegalArgumentException("interest rate >= 0");
        }

        this.interestRate = interestRate;
    }

    @Audited
    public void addInterest() {
        deposit(getBalance().add(interestRate));
    }

    @Override
    @Audited(value = "CRITICAL", logAmount = true)
    public String getAccountType() {
        return "savings";
    }

    @Override
    public double getMonthlyCost() {
        return 0.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " savings";
    }


    // nie da sie nadpisac
//    @Override
//    public String formatBalance() {
//        return super.getDescription() + " savings";
//    }
}
