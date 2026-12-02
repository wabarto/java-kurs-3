package org.example;

@Audited("HIGH")
public final class SavingsAccount extends BankAccount {
    private final double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);

        if (interestRate < 0) {
            throw new IllegalArgumentException("interest rate >= 0");
        }

        this.interestRate = interestRate;
    }

    @Audited
    public void addInterest() {
        deposit(getBalance() + interestRate);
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
