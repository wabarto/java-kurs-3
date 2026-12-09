package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MemoryMain {

    // 1. TYP PROSTY - metoda zmienia swoja kopie liczby
    static void doubleIt(int amount) {
        amount = amount * 2;
    }

    // 2. MODYFIKACJA OBIEKTU -
    static void depositTo(BankAccount account) {
        account.deposit(new BigDecimal("1000"));
    }

    static void replaceAccount(BankAccount account) {
        account = new SavingsAccount("PL99", new BigDecimal("9999"), new BigDecimal("0.03"));
    }

    static BankAccount createReplacement() {
        return new SavingsAccount("PL99", new BigDecimal("9999"), new BigDecimal("0.03"));
    }

    public static void main(String[] args) { // 1
//        int amount = 100;
//        doubleIt(amount);
//        System.out.println(amount); // 100
//
//        BankAccount account = new SavingsAccount("PL01", new BigDecimal("5000"), new BigDecimal("0.03"));
//        depositTo(account);
//        System.out.println(account.getBalance()); // 6000
//
//        replaceAccount(account);
//        System.out.println(account.getBalance()); // 6000
//
//        account = createReplacement();
//        System.out.println(account.getBalance());



        BigDecimal amount = new BigDecimal("500"); // 2
        BankAccount account = new SavingsAccount("PL01", new BigDecimal("5000"), new BigDecimal("0.03")); // 3
        withdrawFrom(account, amount); // 4
        System.out.println("koniec"); // 7

//        count(1);


        List<BankAccount> accounts = new ArrayList<>();

//        int i = 0;
//        while (true) {
//            accounts.add(new SavingsAccount("PL" + i++, new BigDecimal("1000"), new BigDecimal("0.03")));
//        }


        BankAccount old = new SavingsAccount("PL00", new BigDecimal("1000"), new BigDecimal("0.03"));
        BankAccount acc = new SavingsAccount("PL01", new BigDecimal("5000"), new BigDecimal("0.04"));
        acc.deposit(new BigDecimal("500"));
        old = null;



        String a = "PL01";
        String b = "PL01";
        String c = new String("PL01");
        String d = "PL" + "01";
        String prefix = "PL";
        String e = prefix + "01";


        System.out.println(a == b); // true
        System.out.println(a == c); // false
        System.out.println(a == d); // true
        System.out.println(a == e); // false





    }


    static int count(int n) {
        return count(n + 1);
    }



    static void withdrawFrom(BankAccount account, BigDecimal amount) { // 4
        BigDecimal before = account.getBalance(); // 5
        account.withdraw(amount); // 6
    }
}
