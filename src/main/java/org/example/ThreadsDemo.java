package org.example;

import java.util.*;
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

        pool.shutdown();


        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // jednorazowo za 2 sekundy
        scheduler.schedule(() -> System.out.println("reminder"), 2, TimeUnit.SECONDS);


        // co sekunde, liczac od startu poprzedniego
        scheduler.scheduleAtFixedRate(() -> System.out.println("reminder"), 0, 1, TimeUnit.SECONDS);


        // z odstepem po zakonczeniu - zawsze zagwarantowany ten odstep miedzy zadaniami
        scheduler.scheduleWithFixedDelay(() -> System.out.println("reminder"), 0, 1, TimeUnit.SECONDS);

        scheduler.shutdown();

        // CompletableFuture

        // supplyAsync
        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> "dane");

        System.out.println(task2.join());

        // runAsync
        CompletableFuture<Void> notification = CompletableFuture.runAsync(() -> System.out.println("notification"));


        // completedFuture
        CompletableFuture<String> ready = CompletableFuture.completedFuture("cache");

        ExecutorService ourPool = Executors.newFixedThreadPool(20);

        CompletableFuture<String> request = CompletableFuture.supplyAsync(() -> "dane", ourPool);

        ourPool.shutdown();


        // thenApply
        CompletableFuture<Integer> length = CompletableFuture
                .supplyAsync(() -> "Anna Nowak")
                .thenApply(String::trim)
                .thenApply(String::toUpperCase)
                .thenApply(String::length);

        System.out.println(length.join());

        // thenCompose

        CompletableFuture<CompletableFuture<String>> wrong = findId("anna")
                .thenApply(id -> fetchData(id));


        CompletableFuture<String> correct = findId("anna")
                .thenCompose(id -> fetchData(id));

        System.out.println(correct.join());


        // thenCombine

        long start = System.currentTimeMillis();
        CompletableFuture<String> user = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Anna";
        });

        CompletableFuture<String> orders = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "3 zamowienia";
        });

        CompletableFuture<String> weather = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "18 stopni";
        });

        String profiles = user
                .thenCombine(orders, (u, o) -> u + " - " + o)
                .thenCombine(weather, (uo, w) -> uo + "," + w)
                .join();

        System.out.println(profiles);

        System.out.println(System.currentTimeMillis() - start);


        // allOf
        List<String> logins = List.of("anna", "piotrek", "celina");

        List<CompletableFuture<String>> tasks2 = logins.stream()
                .map(login -> CompletableFuture.supplyAsync(() -> "profiles " + login))
                .toList();

        CompletableFuture.allOf(tasks2.toArray(new CompletableFuture[0])).join();

        List<String> profiles2 = tasks2.stream()
                .map(CompletableFuture::join)
                .toList();

        System.out.println(profiles2);

        // thenAccept - konsumuje wynik, nic nie zwraca jak Consumer
        CompletableFuture.supplyAsync(() -> "ready")
                .thenAccept(System.out::println);

        // thenRun - nie interesuje go wynik, po prostu cos robi
        CompletableFuture.supplyAsync(() -> "zapis do bazy")
                .thenRun(() -> System.out.println("example"));

        // anyOf - bierze wynik pierwszego ukonczonego
        CompletableFuture<Object> fastest2 = CompletableFuture.anyOf(
                CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return "1";
                }),
                CompletableFuture.supplyAsync(() -> "2"),
                CompletableFuture.supplyAsync(() -> "3")
        );

        System.out.println(fastest2.join());


        // exceptionally - wykonuje sie tylko przy bledzie
        String result4 = CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException();
            }
            return "data";
        }).exceptionally(ex -> {
            System.err.println("error" + ex.getMessage());
            return "dane z cache";
        }).join();

        System.out.println(result4);

        // handle - dostaje result i wyjatek - jeden z nich jest nullem
        String result5 = CompletableFuture.supplyAsync(() -> "data")
                .handle((data, ex) -> {
                    if (ex != null) {
                        System.err.println("error" + ex.getMessage());
                        return "dane z cache";
                    }
                    return data.toUpperCase();
                }).join();

        System.out.println(result5);

        // whenComplete - tylko podejrzenie, wynik przechodzi dalej bez zmian
        CompletableFuture.supplyAsync(() -> "data")
                .whenComplete((data, ex) -> {
                    if (ex != null) {
                        System.err.println("error " + ex.getMessage());
                    } else {
                        System.out.println(data);
                    }
                }).join();


        Map<String, Integer> plain = new HashMap<>();
        Map<String, Integer> safe = new ConcurrentHashMap<>();

        Runnable task6 = () -> {
            for (int i = 0; i < 1000; i++) {
                plain.merge("klucz", 1, Integer::sum);
                safe.merge("klucz", 1, Integer::sum);
            }
        };

        Thread a1 = new Thread(task6);
        Thread b1 = new Thread(task6);
        a1.start();
        b1.start();
        a1.join();
        b1.join();

        System.out.println("HashMap: " + plain.get("klucz"));
        System.out.println("ConcurrentHashMap: " + safe.get("klucz"));


        List<String> plainList = new CopyOnWriteArrayList<>();
        for (int i = 0; i < 10_000; i++) {
            plainList.add("module-" + i);
        }

        Runnable reading = () -> {
            for (int i = 0; i < 1_000; i++) {
                int total = 0;
                for (String module : plainList) {
                    total += module.length();
                }
            }
            System.out.println("reading - end");
        };

        Runnable writing = () -> {
            for (int i = 0;  i < 10_000; i++) {
                plainList.add("extra " + i);
            }
            System.out.println("writing - end");
        };

        Thread reader = new Thread(reading);
        Thread writer = new Thread(writing);
        reader.start();
        writer.start();
        reader.join();
        writer.join();


        List<String> syncList = Collections.synchronizedList(new ArrayList<>());


        Runnable adding = () -> {
            for (int i = 0; i < 10_000; i++) {
                syncList.add("x");
            }
        };

        Thread x1 = new Thread(adding);
        Thread x2 = new Thread(adding);
        x1.start();
        x2.start();
        x1.join();
        x2.join();

        System.out.println(syncList.size());



        new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                syncList.add("y");
            }
        }).start();


        synchronized (syncList) {
            int total = 0;
            for (String val : syncList) {
                total += val.length();
            }

            System.out.println(total);
        }


        Set<String> stringSet = new CopyOnWriteArraySet<>();


        BlockingQueue<String> queue = new LinkedBlockingQueue<>(5); // opcjonalny limit
        final String END = "END";


        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i <= 10; i++) {
                    queue.put("task-" + i);
                    System.out.println("produced task-" + i);
                }
                queue.put(END);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "producer");

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String element = queue.take();
                    System.out.println("consumed: " + element);
                    if (END.equals(element)) {
                        break;
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "consumer");


        producer.start();
        consumer.start();
        producer.join();
        consumer.join();


        BlockingQueue<String> fixedSize = new ArrayBlockingQueue<>(3); // rozmiar ustalony na stale przy tworzeniu
        BlockingQueue<Integer> byPriority = new PriorityBlockingQueue<>(); // kolejnosc wedlug komparatora
        byPriority.put(5);
        byPriority.put(1);
        byPriority.put(3);

        System.out.println(byPriority.take());

        BlockingQueue<String> syncQueue = new SynchronousQueue<>(); // pojemnosc zero - przekazanie z rak do rak

    }

    static CompletableFuture<Long> findId(String login) {
        return CompletableFuture.supplyAsync(() -> 42L);
    }

    static CompletableFuture<String> fetchData(Long id) {
        return CompletableFuture.supplyAsync(() -> "data " + id);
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
