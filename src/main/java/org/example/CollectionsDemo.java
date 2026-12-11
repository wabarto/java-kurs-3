package org.example;

import com.sun.source.tree.Tree;

import java.util.*;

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










    }
}
