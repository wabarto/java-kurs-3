package org.example;

import java.util.concurrent.atomic.*;

public class ThreadsDemo {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 10_000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(counter.get());

        new PrinterThread().start();

        new Thread(new PrintTask()).start();

        Thread t = new Thread(() -> System.out.println(Thread.currentThread().getName()));
        t.start();


        Runnable task1 = () -> {
            for (int i = 0; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        };

        System.out.println("----start-----");
        Thread a = new Thread(task1, "A");
        Thread b = new Thread(task1, "B");
        a.start();
        b.start();
        a.join();
        b.join();


        System.out.println("----run----");
        new Thread(task1, "C").run();
        new Thread(task1, "D").run();


        // InterruptedException
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // poprawne - przywrocic flage przerwania, nie zrobienie nic nie jest poprawne
            }
        });



        Thread monitorThread = new Thread(() -> {
            while (true) {
                System.out.println("monitoring");
            }
        });

        monitorThread.setDaemon(true);
        monitorThread.start();


        AtomicInteger counter1 = new AtomicInteger(10);
        counter1.incrementAndGet(); // zwraca wartosc po zmianie
        counter1.getAndIncrement(); // wartosc przed zmiana, a potem podniesienie
        counter1.addAndGet(5); // dowolna wartosc
        counter1.compareAndSet(17, 42);


        AtomicLong long1 = new AtomicLong(0);
        AtomicBoolean flag = new AtomicBoolean(false);
        AtomicReference<String> text = new AtomicReference<>("123");

        LongAdder adder = new LongAdder();
        adder.increment();
        adder.add(5);
        System.out.println(adder.sum());

        Worker worker1 = new Worker();

        new Thread(worker1).start();

        worker1.stop();








    }
}
