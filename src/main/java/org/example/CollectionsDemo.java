package org.example;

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





    }
}
