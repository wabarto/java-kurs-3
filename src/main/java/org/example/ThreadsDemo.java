package org.example;

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class ThreadsDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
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
//        monitorThread.start();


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

        Account accountA = new Account("A", 1000);
        Account accountB = new Account("B", 1000);

        // dwa przelewy
//        new Thread(() -> transfer(accountA, accountB, 100), "prelew1").start();
//        new Thread(() -> transfer(accountB, accountA, 200), "prelew2").start();

        new Thread(() -> {
            try {
                transferWithRetry(accountA, accountB, 100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "prelew3").start();
        new Thread(() -> {
            try {
                transferWithRetry(accountB, accountA, 200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "prelew4").start();


        ExecutorService fixed = Executors.newFixedThreadPool(4);
        ExecutorService cached = Executors.newCachedThreadPool();
        ExecutorService single = Executors.newSingleThreadExecutor();
        ExecutorService scheduled = Executors.newScheduledThreadPool(2); // zadania cykliczne, opoznione


        for (int i = 0; i < 10; i++) {
            int number = i;
            fixed.submit(() -> {
                System.out.printf("task %d w %s%n", number, Thread.currentThread().getName());
            });
        }

        fixed.shutdown(); // uprzejma, nie przyjmuje nowych zadan ale dokancza wszystkie zgloszone
//        fixed.shutdownNow(); // przerywa dzialajace zadania i zwraca liste tych ktore nie zdazyly sie zaczac

        try {
            if (!fixed.awaitTermination(10, TimeUnit.SECONDS)) {
                fixed.shutdownNow();
            }
        } catch (InterruptedException e) {
            fixed.shutdownNow();
            Thread.currentThread().interrupt();
        }


        ExecutorService pool = Executors.newFixedThreadPool(2);
        Future<Integer> result = pool.submit(() -> 42);

        System.out.println("do something");
        System.out.println("ready?" + result.isDone());

        Integer value = null;
        try {
            value = result.get(2, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            result.cancel(true);
        }

        System.out.println("result: " + value);



        List<Callable<String>> tasks = List.of(
                () -> "A",
                () -> "B",
                () -> "C"
        );

        List<Future<String>> results = pool.invokeAll(tasks); // czeka na wszystkie, zwraca liste Future w kolejnosci zgloszenia
        for (Future<String> f : results) {
            System.out.println(f.get());
        }


        String fastest = pool.invokeAny(tasks); // zwraca result pierwszego ukonczonego, reszte anuluje
        System.out.println(fastest);






    }

    static void transfer(Account from, Account to, double amount) {
        Account first = from.getId().compareTo(to.getId()) < 0 ? from : to;
        Account second = (first == from) ? to : from;

        synchronized (first) {
            System.out.printf("%s: mam %s, czekam na %s%n", Thread.currentThread().getName(), from.getId(), to.getId());

            synchronized(second) {
                from.withdraw(amount);
                to.deposit(amount);
                System.out.printf("%s: przelano z %s na %s%n", Thread.currentThread().getName(), from.getId(), to.getId());
            }
        }
    }

    static void transferWithRetry(Account from, Account to, double amount) throws InterruptedException {
        int attempt = 0;
        while (!tryTransfer(from, to, amount)) {
            attempt++;
            System.out.printf("%s: proba %d nieudana, czekam%n", Thread.currentThread().getName(), attempt);

        }
    }

    static boolean tryTransfer(Account from, Account to, double amount) throws InterruptedException {
        if (!from.getLock().tryLock(200, TimeUnit.MILLISECONDS)) {
            return false;
        }

        try {

            if (!to.getLock().tryLock()) {
                return false;
            }

            try {
                from.withdraw(amount);
                to.deposit(amount);
                System.out.printf("%s: przelano z %s na %s%n", Thread.currentThread().getName(), from.getId(), to.getId());
                return true;
            } finally {
                to.getLock().unlock();
            }
        } finally {
            from.getLock().unlock();
        }
    }
}
