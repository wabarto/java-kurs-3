package org.example;

@FunctionalInterface
public interface InterestPolicy {
    double calculate(double balance);


    default int getInt() {
        return 1;
    }

    static boolean alwaysTrue() {
        return true;
    }
}
