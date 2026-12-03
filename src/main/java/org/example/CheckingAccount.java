package org.example;


import java.math.BigDecimal;

public non-sealed class CheckingAccount extends BankAccount {
    private final BigDecimal monthlyFee;

    public CheckingAccount(String accountNumber, BigDecimal balance, BigDecimal monthlyFee) {
        super(accountNumber, balance);
        this.monthlyFee = monthlyFee;
    }

    public void chargeMonthlyFee() {
        withdraw(monthlyFee);
    }

    @Override
    public String getAccountType() {
        return "checking";
    }

    @Override
    public double getMonthlyCost() {
        return 50.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " checking";
    }
}
