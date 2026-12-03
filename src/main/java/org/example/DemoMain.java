package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DemoMain {
    public static void main(String[] args) {
        BankAccount account = new SavingsAccount("PL01", BigDecimal.valueOf(0), BigDecimal.valueOf(0.03));

        for (int i = 0; i < 10; i++) {
            account.deposit(new BigDecimal("0.1"));
        }


        System.out.println(account.getBalance());


        System.out.println(new BigDecimal(0.1));
        System.out.println(new BigDecimal("0.1"));
        System.out.println(BigDecimal.valueOf(0.1));



        BigDecimal a = new BigDecimal("100.50");
        BigDecimal b = new BigDecimal("30.25");

        BigDecimal sum = a.add(b);
        System.out.println(sum);
        a.subtract(b);
        a.multiply(b);
        a.remainder(b); // reszta z dzielenia
        a.negate(); // -100.5
        a.abs(); // wartosc bezwzgledna


        BigDecimal x = new BigDecimal("3.14159");
        BigDecimal x1 = new BigDecimal("3.14559");
        BigDecimal x2 = new BigDecimal("3.145");
        BigDecimal x3 = new BigDecimal("3.145000");
        BigDecimal x4 = new BigDecimal("3.155000");

        BigDecimal x5 = new BigDecimal("-3.151");
        x.scale(); // ile miejsc po przecinku
        x.setScale(2, RoundingMode.HALF_UP); // 3.14
        x.setScale(0, RoundingMode.HALF_UP); // 3
        new BigDecimal("5.2000").stripTrailingZeros(); // 5.2


        new BigDecimal("-7").signum(); // -1
        BigDecimal.ZERO.signum(); // 0
        new BigDecimal("7").signum(); // 1



        new BigDecimal("10").divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);

        System.out.println(x.setScale(2, RoundingMode.UP)); // zawsze do gory // 3.15
        System.out.println(x.setScale(2, RoundingMode.DOWN)); // zawsze do dolu // 3.14


        System.out.println(x.setScale(2, RoundingMode.HALF_UP)); // w przypadku polowki do gory, powyzej polowki do gory i ponizej polowki do dolu // 3.14
        System.out.println(x1.setScale(2, RoundingMode.HALF_UP)); // w przypadku polowki do gory, powyzej polowki do gory i ponizej polowki do dolu // 3.15


        System.out.println(x.setScale(2, RoundingMode.HALF_DOWN)); // w przypadku polowki do dolu, powyzej polowki do gory i ponizej polowki do dolu // 3.14
        System.out.println(x1.setScale(2, RoundingMode.HALF_DOWN)); // w przypadku polowki do gory, powyzej polowki do gory i ponizej polowki do dolu // 3.15
        System.out.println(x2.setScale(2, RoundingMode.HALF_DOWN)); // w przypadku polowki do gory, powyzej polowki do gory i ponizej polowki do dolu // 3.14
        System.out.println(x3.setScale(2, RoundingMode.HALF_DOWN)); // w przypadku polowki do gory, powyzej polowki do gory i ponizej polowki do dolu // 3.14



        System.out.println(x4.setScale(2, RoundingMode.HALF_EVEN)); // w przypadku polowki do najblizszej parzystej, powyzej polowki do gory i ponizej polowki do dolu // 3.16
        System.out.println(x.setScale(2, RoundingMode.HALF_EVEN)); // w przypadku polowki do najblizszej parzystej, powyzej polowki do gory i ponizej polowki do dolu // 3.14
        System.out.println(x1.setScale(2, RoundingMode.HALF_EVEN)); // w przypadku polowki do najblizszej parzystej, powyzej polowki do gory i ponizej polowki do dolu // 3.15
        System.out.println(x2.setScale(2, RoundingMode.HALF_EVEN)); // w przypadku polowki do najblizszej parzystej, powyzej polowki do gory i ponizej polowki do dolu // 3.14

        System.out.println(x4.setScale(2, RoundingMode.HALF_EVEN)); // w przypadku polowki do najblizszej parzystej, powyzej polowki do gory i ponizej polowki do dolu // 3.16

        System.out.println(x5.setScale(2, RoundingMode.CEILING)); // zawsze w gore osi liczbowej do + nieskonczonosci, dodatnie jak UP, ujemne jak DOWN // - 3.15

        System.out.println(x5.setScale(2, RoundingMode.FLOOR)); // zawsze w dol osi liczbowej do - nieskonczonosci, dodatnie jak DOWN, ujemne jak UP // -3.16


        BigDecimal a1 = new BigDecimal("5.0");
        BigDecimal a2 = new BigDecimal("5.00");

        System.out.println(a1.equals(a2));

        System.out.println(a1.compareTo(a2) == 0);

        long start = System.nanoTime();
        String slow = "";

        for (int i = 0; i < 50_000; i++) {
            slow += i + "\n";
        }

        System.out.println(System.nanoTime() - start);

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 50_000; i++) {
            sb.append(i).append("\n");
        }

        String fast = sb.toString();

        System.out.println(System.nanoTime() - start);


        // StringBuffer - te same metody co StringBuilder ale metody sa synchronizowane - bezpieczne przy dostepie z wilu watkow i przez to wolniejsze
    }
}
