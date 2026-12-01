package org.example;

public enum AccountStatus {
    ACTIVE("Aktywne", true, true),
    BLOCKED("Zablokowane", true, false),
    CLOSED("Zamkniete", false, false);

    private final String label;

    private final boolean canDeposit;

    private final boolean canWithdraw;

    AccountStatus(String label, boolean canDeposit, boolean canWithdraw) { // zawsze prywatny
        this.label = label;
        this.canDeposit = canDeposit;
        this.canWithdraw = canWithdraw;
    }

    public String getLabel() {
        return label;
    }

    public boolean canDeposit() {
        return canDeposit;
    }

    public boolean canWithdraw() {
        return canWithdraw;
    }


    public boolean canTransitionTo(AccountStatus target) {
        return switch (this) {
            case ACTIVE -> target == BLOCKED || target == CLOSED;
            case BLOCKED ->  target == ACTIVE;
            case CLOSED -> false;
        };
    }
}
