package org.example;

import com.sun.source.tree.Tree;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> skus = new ArrayList<>();
        skus.add("001");
        skus.add(0, "002");
        skus.addAll(List.of("003", "004"));

        String first = skus.get(0);
        int pos = skus.indexOf("001");
        boolean has = skus.contains("001");

        skus.set(0, "0001");
        skus.remove("001");
        skus.remove(2);
        skus.removeIf(s -> s.startsWith("001"));

        skus.size();
        skus.isEmpty();


        List<Integer> quantities = new ArrayList<>(List.of(10, 20, 30));
        quantities.remove(1);
        quantities.remove(Integer.valueOf(1));


        List<String> stale = List.of("ELEC", "FOOD", "BOOk");
        // stale.add("123"); UnsupportedOperationException
        // stale.set(0, "1234");

        List<String> mutable = new ArrayList<>(List.of("ELEC", "FOOD"));
        mutable.add("123");


        List<String> copy = List.copyOf(mutable);

        List<String> arrayList = Arrays.asList("123", "456");
        arrayList.set(0, "1234");


        // nie modyfikujemy w trakcie iteracji
//        for (String sku : skus) {
//            if (sku.equals("003")) {
//                skus.remove(sku);
//            }
//        }

        skus.removeIf(s -> s.equals("003"));

        System.out.println(skus);

        List<String> toRemove = new ArrayList<>();

        for (String sku : skus) {
            if (sku.equals("003")) {
                toRemove.add(sku);
            }
        }

        skus.removeAll(toRemove);


        Set<String> categories = new HashSet<>();
        categories.add("ELEKTRONIKA");
        categories.add("SPOZYWCZE");
        categories.add("ELEKTRONIKA");

        System.out.println(categories);

        List<String> duplicates = List.of("A", "B", "A");
        Set<String> uniques = new HashSet<>(duplicates);
        System.out.println(uniques);

        Set<String> catalog = new HashSet<>(Set.of("A", "B", "C", "D"));
        Set<String> warehouse = new HashSet<>(Set.of("C", "D", "E"));

        Set<String> sum = new HashSet<>(catalog);
        sum.addAll(warehouse);

        System.out.println(sum);

        Set<String> common = new HashSet<>(catalog);
        common.retainAll(warehouse);
        System.out.println(common);

        Set<String> missing = new HashSet<>(catalog);
        missing.removeAll(warehouse);
        System.out.println(missing);



        Set<String> hash = new HashSet<>(List.of("Anna", "C", "B", "A", "H", "F", "Bartek"));
        Set<String> linked = new LinkedHashSet<>(List.of("Anna", "C", "B", "A", "H", "F", "Bartek"));
        Set<String> tree = new TreeSet<>(List.of("Anna", "C", "B", "A", "H", "F", "Bartek"));

        System.out.println(hash);
        System.out.println(linked);
        System.out.println(tree);

        TreeSet<Integer> prices = new TreeSet<>(List.of(10, 20, 30, 40, 50));

        System.out.println(prices.first());
        System.out.println(prices.last());
        System.out.println(prices.floor(25)); // najwiekszy z zakresu <= 25
        System.out.println(prices.ceiling(25)); // najmniejszy z zakresu >= 25
        System.out.println(prices.headSet(30)); // mniejsze niz 30
        System.out.println(prices.tailSet(30)); // od 30 w gore
        System.out.println(prices.subSet(20, 40)); // od 20 wlacznie, do 40 wylacznie


        Set<String> byLength = new TreeSet<>(Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()));
        byLength.add("ABC");
        byLength.add("XYZ");
        System.out.println(byLength);


        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();


        for (Map<String, Integer> m : List.of(hashMap, linkedHashMap, treeMap)) {
            m.put("ELEC-001", 5);
            m.put("FOOD-002", 12);
            m.put("BOOK-003", 3);
        }

        System.out.println(hashMap);
        System.out.println(linkedHashMap);
        System.out.println(treeMap);


        TreeMap<String, Integer> stock = new TreeMap<>();

        stock.put("ELEC-001", 5);
        stock.put("FOOD-002", 12);
        stock.put("BOOK-003", 3);
        stock.put("ELEC-005", 8);
        stock.put("TOYS-001", 1);

        System.out.println(stock);


        System.out.println(stock.firstKey());
        System.out.println(stock.lastKey());
        System.out.println(stock.firstEntry());
        System.out.println(stock.lastEntry());


        System.out.println(stock.floorKey("ELEC-003")); // najwiekszy klucz <= ELEC-003
        System.out.println(stock.ceilingKey("ELEC-003")); // najmniejszy klucz >= ELEC-003
        System.out.println(stock.lowerKey("ELEC-005")); // scisle mniejszy od podanego
        System.out.println(stock.higherKey("ELEC-005")); // scisle wiekszy od podanego
        System.out.println(stock.headMap("ELEC-005")); // klucze mniejsze od podanego
        System.out.println(stock.tailMap("ELEC-005")); // od podanego w gore
        System.out.println(stock.subMap("ELEC-001" , "FOOD-002")); // od wlacznie do wylacznie

        System.out.println(stock.descendingMap());
        System.out.println(stock.pollFirstEntry());
        System.out.println(stock.pollLastEntry());



        int qty = hashMap.get("ELEC-001");
//        int missingKey = hashMap.get("NOT-FOUND");
        int safe = hashMap.getOrDefault("NOT-FOUND", 0);

        System.out.println(hashMap.size());
        hashMap.remove("FOOD-002");
        hashMap.remove("FOOD-002", 12);
        System.out.println(hashMap.containsKey("FOOD-002"));

        System.out.println(hashMap);

        hashMap.putIfAbsent("ELEC-001", 5);
        System.out.println(hashMap);
        hashMap.putIfAbsent("ELEC-002", 5);
        System.out.println(hashMap);

        hashMap.compute("ELEC-001", (k, v) -> v * 2);
        System.out.println(hashMap);

        hashMap.compute("NOWY", (k, v) -> v == null ? 1 : v);
        System.out.println(hashMap);

        hashMap.computeIfPresent("ELEC-001", (k, v) -> v - 2);
        hashMap.computeIfPresent("NOT-FOUND", (k, v) -> v - 2);
        System.out.println(hashMap);


        hashMap.computeIfAbsent("NOT_FOUND", k -> 0);
        hashMap.computeIfAbsent("ELEC-001", k -> 0);
        System.out.println(hashMap);

        hashMap.merge("ELEC-001", 3, Integer::sum);
        System.out.println(hashMap);

        hashMap.merge("ELEC-003", 3, Integer::sum);
        System.out.println(hashMap);

        hashMap.replaceAll((k, v) -> v + 100);
        System.out.println(hashMap);



        Map<AccountStatus, List<BankAccount>> byStatus = new HashMap<>();

        List<BankAccount> accounts = List.of(
                new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03)),
                new SavingsAccount("PL02", BigDecimal.valueOf(5000), BigDecimal.valueOf(0.03)),
                new CheckingAccount("PL03", BigDecimal.valueOf(1000), BigDecimal.valueOf(5.0)),
                new SavingsAccount("PL04", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.05))
        );


        for (BankAccount b : accounts) {
            byStatus.computeIfAbsent(b.getStatus(), k -> new ArrayList<>()).add(b);
        }

        System.out.println(byStatus);

        Map<AccountStatus, Integer> counts = new HashMap<>();

        for (BankAccount bankAccount : accounts) {
            counts.merge(bankAccount.getStatus(), 1, Integer::sum);
        }


        System.out.println(counts);




        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println("k: " + entry.getKey() + " v: " + entry.getValue());
        }

        hashMap.forEach((k, v) -> System.out.println("k: " + k + " v: " + v));


        for (int v : hashMap.values()) {
            System.out.println(v);
        }

        for (String k : hashMap.keySet()) {
            System.out.println(k);

            // tak nie robimy - dwa razy wiecej pracy
            // System.out.println(hashMap.get(k));
        }



        Queue<String> elements = new ArrayDeque<>();

        elements.offer("1");
        elements.offer("2");
        elements.offer("3");

        System.out.println(elements.peek());
        System.out.println(elements.poll());
        System.out.println(elements.poll());
        System.out.println(elements.size());
        System.out.println(elements.poll());
        System.out.println(elements.size());


        System.out.println(elements.add("4")); // offer
        System.out.println(elements.element()); // peek
        System.out.println(elements.remove("4")); // poll


        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("B"); // offerFirst
        deque.addLast("C"); // offerLast
        deque.addFirst("A"); // [A, B, C]
        System.out.println(deque);

        System.out.println(deque.peekFirst()); // A getFirst
        System.out.println(deque.peekLast()); // C getLast
        System.out.println(deque.pollFirst()); // A removeFirst
        System.out.println(deque.pollLast()); // C removeLast
        System.out.println(deque);


        // STOS - LIFO
        Deque<String> history = new ArrayDeque<>();
        history.push("1");  // addFirst
        history.push("2");
        history.push("3");

        System.out.println(history.pop()); // removeFirst
        System.out.println(history.peek()); // peekFirst


        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.addAll(List.of(30, 10, 20, 5));

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }



        PriorityQueue<BankAccount> priorityQueue = new PriorityQueue<>(Comparator.comparing(BankAccount::getAccountNumber));
        priorityQueue.offer(new SavingsAccount("3", new BigDecimal("1000"), new BigDecimal("2000")));
        priorityQueue.offer(new SavingsAccount("2", new BigDecimal("1000"), new BigDecimal("2000")));
        priorityQueue.offer(new SavingsAccount("1", new BigDecimal("1000"), new BigDecimal("2000")));



        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }


        List<Integer> nums = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9, 2, 6));
        Collections.sort(nums); // sortuje
        Collections.reverse(nums); // odwraca
        Collections.shuffle(nums); // tasuje
        System.out.println(nums);
        Collections.min(nums);
        Collections.max(nums);
        Collections.frequency(nums, 1); // ile razy wystepuje
        Collections.swap(nums, 0, 1);
        System.out.println(nums);

        List<String> empty = Collections.emptyList();
        Set<String> single = Collections.singleton("once");
        List<String> copies = Collections.nCopies(5, "x");
        System.out.println(copies);

        System.out.println(Collections.disjoint(Set.of("A", "B"), Set.of("C", "D")));

        List<String> original = new ArrayList<>(List.of("A", "B"));
        List<String> view = Collections.unmodifiableList(original);
        List<String> copied = List.copyOf(original);

        original.add("C");

        System.out.println(view);



        // wspolbieznosc, bezpieczne rozwiazania

        Map<String, Integer> concurrent = new ConcurrentHashMap<>();

        List<String> stringList = new CopyOnWriteArrayList<>();
        Set<String> setList = new CopyOnWriteArraySet<>();














    }
}
