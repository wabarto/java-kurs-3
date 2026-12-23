package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
//    private int count = 0;

    // synchronized na metodzie
//    synchronized void increment() {
//        count++;
//    }
//
//    synchronized int get() {
//        return count;
//    }



    // synchronized na bloku

//    private final Object lock = new Object();
//
//    void increment() {
//        // prepareSomething()
//        synchronized (lock) {
//            count++;
//        }
//
//        // log()
//    }
//
//    int get() {
//        return count;
//    }


    // porownaj i zmien - jesli wartosc jest nadal taka jaka odczytalem to zapisz nowa, jesli inny watek zdazyl zmienic wartosc
    // to porownanie zawodzi i operacja jest ponawiana - bez blokowania
    private final AtomicInteger count = new AtomicInteger();

    void increment() {
        count.incrementAndGet();
    }

    int get() {
        return count.get();
    }
}
