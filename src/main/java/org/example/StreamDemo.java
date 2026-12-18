package org.example;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        List<ProductStream> products = List.of(
                new ProductStream("001", "Laptop", "ELEKTRONIKA", new BigDecimal("1000"), 30, 0.03, List.of("1", "2")),
                new ProductStream("002", "Samsung", "TELEFONY", new BigDecimal("1299"), 30, 0.03, List.of("1", "2")),
                new ProductStream("003", "Monitor", "ELEKTRONIKA", new BigDecimal("1000"), 0, 0.03, List.of("1", "2")),
                new ProductStream("004", "Klawiatura", "AKCESORIA", new BigDecimal("50"), 0, 0.03, List.of("1", "2")),
                new ProductStream("005", "Myszka", "AKCESORIA", new BigDecimal("133"), 30, 0.03, List.of("1", "2"))
        );


        List<String> names = products.stream()
                .filter(p -> {
                    System.out.println("filter");
                    return p.stock() > 0;
                })
                .map(p -> {
                    System.out.println("map");
                    return p.name();
                })
                .toList();



        // z tablicy
        String[] codes = {"001", "002"};
        Arrays.stream(codes).forEach(System.out::println);

        // z konkretnych wartosci
        Stream.of("ELEKTRONIKA", "AKCESORIA").forEach(System.out::println);

        // zakres liczb
        IntStream.range(1, 5).forEach(System.out::println);
        IntStream.rangeClosed(1, 5).forEach(System.out::println);


        // ciagi
        Stream.iterate(1, n -> n * 2)
                .limit(8)
                .forEach(n -> System.out.println(" " + n));

        Stream.generate(Math::random)
                .limit(3)
                .forEach(System.out::println);




        // filter - Predicate - decyduje kto zostaje
        products.stream()
                .filter(p -> p.rating() >= 3.0)
                .forEach(System.out::println);


        // map - Function zamienia element na cos innego
        products.stream()
                .map(ProductStream::name)
                .forEach(System.out::println);


        // distinct - usuwa duplikaty porownujac przez equals
        products.stream()
                .map(ProductStream::category)
                .distinct()
                .forEach(System.out::println);


        // sorted
        products.stream()
                .map(ProductStream::name)
                .sorted()
                .forEach(System.out::println);


        products.stream()
                .sorted(Comparator.comparing(ProductStream::price))
                .forEach(System.out::println);

        // limit
        products.stream()
                .limit(3)
                .forEach(System.out::println);

        // skip
        products.stream()
                .skip(3)
                .forEach(System.out::println);

        // flatMap
        Stream<List<String>> bad = products.stream()
                .map(ProductStream::elements);

        List<String> all = products.stream()
                .flatMap(p -> p.elements().stream())
                .map(String::toUpperCase)
                .toList();

        System.out.println(all);


        // peek
        List<String> value = products.stream()
                .peek(p -> System.out.println(p.sku()))
                .filter(p -> p.stock() > 20)
                .peek(p -> System.out.println(p.sku()))
                .map(ProductStream::name)
                .peek(System.out::println)
                .toList();



        // operacje konczace
        // forEach
        products.stream()
                .forEach(System.out::println);


        // toList - zwraca liste NIEMODYFIKOWALNA
        List<String> names1 = products.stream()
                .map(ProductStream::name)
                .toList();
        List<String> names2 = products.stream()
                .map(ProductStream::name)
                .collect(Collectors.toList());

        names2.add("something");
//        names1.add("something");

        // count - zlicza ile elementow przeszlo przez strumien
        long available = products.stream()
                .filter(p -> p.stock() > 0)
                .count();


        Optional<ProductStream> mostExpensive = products.stream()
                .max(Comparator.comparing(ProductStream::price));

        Optional<ProductStream> cheapest = products.stream()
                .min(Comparator.comparing(ProductStream::price));


        // findFirst - zawsze ten sam wynik
        products.stream()
                .filter(p -> p.category().equals("AKCESORIA"))
                .findFirst()
                .ifPresent(p -> System.out.println(p.name()));


        // findAny - przy zwyklym strumieniu tez pierwszy, ale bez gwarancji, przy rownoleglym dowolny pasujacy
        products.parallelStream()
                .filter(p -> p.category().equals("AKCESORIA"))
                .findAny()
                .ifPresent(p -> System.out.println(p.name()));

        // czy choc jeden spelnia warunek
        boolean a = products.stream()
                .anyMatch(p -> p.stock() == 0);

        // czy wszystkie spelniaja warunek
        boolean b = products.stream()
                .allMatch(p -> p.rating() > 0);

        // czy zaden nie spelnia warunku
        boolean c = products.stream()
                .noneMatch(p -> p.price().signum() == 0);


        // suma wartosci - wartosc poczatkowa = 0
        BigDecimal stockValue = products.stream()
                .map(p -> p.price().multiply(BigDecimal.valueOf(p.stock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Optional<BigDecimal> highestPrice = products.stream()
                .map(ProductStream::price)
                .reduce(BigDecimal::add);


        // Collectors

        List<String> modifiable = products.stream()
                .map(ProductStream::name)
                .collect(Collectors.toList());
        modifiable.add("123");

        List<String> unmodifiable = products.stream()
                .map(ProductStream::name)
                .collect(Collectors.toUnmodifiableList());


        Set<String> categories = products.stream()
                .map(ProductStream::category)
                .collect(Collectors.toSet());

        TreeSet<String> sortedCategories = products.stream()
                .map(ProductStream::category)
                .collect(Collectors.toCollection(TreeSet::new));

        LinkedList<String> linkedList = products.stream()
                .map(ProductStream::name)
                .collect(Collectors.toCollection(LinkedList::new));


        String list = products.stream()
                .filter(p -> p.stock() == 0)
                .map(ProductStream::name)
                .collect(Collectors.joining(", "));
        System.out.println(list);

        String list1 = products.stream()
                .filter(p -> p.stock() == 0)
                .map(ProductStream::name)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println(list1);


        Map<String, String> byCode1 = products.stream()
                .collect(Collectors.toMap(ProductStream::sku, ProductStream::name));

        // trzeci argument mowi co zrobic przy konflikcie
        Map<String, String> byCode = products.stream()
                .collect(Collectors.toMap(ProductStream::sku, ProductStream::name, (first, second) -> first + " " + second));
        System.out.println(byCode);


        long count = products.stream()
                .collect(Collectors.counting());

        double sumPrice = products.stream()
                .collect(Collectors.summingDouble(p -> p.rating()));

        double average = products.stream()
                .collect(Collectors.averagingDouble(ProductStream::rating));

        DoubleSummaryStatistics stats = products.stream()
                .collect(Collectors.summarizingDouble(ProductStream::rating));

        System.out.println(stats.getCount());
        System.out.println(stats.getMin());
        System.out.println(stats.getMax());
        System.out.println(stats.getSum());
        System.out.println(stats.getAverage());


        Map<String, List<ProductStream>> byCategory1 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category));
        System.out.println(byCategory1);


        Map<String, Long> count1 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.counting()));

        System.out.println(count1);

        Map<String, Double> averageRating = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.averagingDouble(ProductStream::rating)));
        System.out.println(averageRating);

        Map<String, List<String>> names3 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.mapping(ProductStream::name, Collectors.toList())));
        System.out.println(names3);

        Map<String, Optional<ProductStream>> mostExpensive1 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.maxBy(Comparator.comparing(ProductStream::price))));

        System.out.println(mostExpensive1);

        Map<String, Optional<ProductStream>> cheapest1 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.minBy(Comparator.comparing(ProductStream::price))));
        System.out.println(cheapest1);

        Map<String, String> names4 = products.stream()
                .collect(Collectors.groupingBy(ProductStream::category, Collectors.mapping(ProductStream::name, Collectors.joining(", "))));
        System.out.println(names4);

        Map<String, BigDecimal> valueByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        ProductStream::category,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                p -> p.price().multiply(BigDecimal.valueOf(p.stock())),
                                BigDecimal::add
                        )));

        System.out.println(valueByCategory);


        // trzeci wariant pozwala wskazac wlasna implementacje
        TreeMap<String, Long> sorted = products.stream()
                .collect(Collectors.groupingBy(
                        ProductStream::category,
                        TreeMap::new,
                        Collectors.counting()
                ));

        System.out.println(sorted);


        Map<String, Map<Boolean, List<String>>> grouped = products.stream()
                .collect(Collectors.groupingBy(
                        ProductStream::category,
                        Collectors.groupingBy(
                                p -> p.stock() > 0,
                                Collectors.mapping(ProductStream::name, Collectors.toList())
                        )
                ));

        System.out.println(grouped);


        // dzieli dokladnie na dwie grupy wedlug warunku
        Map<Boolean, List<ProductStream>> split = products.stream()
                .collect(Collectors.partitioningBy(p -> p.price().compareTo(new BigDecimal("1000")) > 0));
        System.out.println(split);


        int sumStock = products.stream()
                .mapToInt(ProductStream::stock)
                .sum();

        Stream<Integer> f = products.stream()
                .map(ProductStream::stock);

        IntStream g = products.stream()
                .mapToInt(ProductStream::stock);


        products.stream()
                .mapToInt(ProductStream::stock)
                .average()
                .ifPresent(System.out::println);

        products.stream()
                .mapToInt(ProductStream::stock)
                .max()
                .ifPresent(System.out::println);

        IntSummaryStatistics statistics = products.stream()
                .mapToInt(ProductStream::stock)
                .summaryStatistics();


        System.out.println(statistics.getMin());
        System.out.println(statistics.getMax());
        System.out.println(statistics.getSum());
        System.out.println(statistics.getCount());
        System.out.println(statistics.getAverage());


        List<Integer> integerList = products.stream()
                .mapToInt(ProductStream::stock)
                .boxed()
                .toList();

        IntStream.rangeClosed(1, 3)
                .mapToObj(i -> "strona" + i)
                .forEach(System.out::println);



        // stream jest jednorazowy
        Stream<ProductStream> stream = products.stream();

        stream.count();

//        List<ProductStream> list2 = stream.toList();



        List<Integer> big = IntStream.rangeClosed(1, 20_000_000)
                .boxed()
                .toList();

        long start = System.nanoTime();
        long sum1 = big.stream()
                .mapToLong(Integer::longValue)
                .sum();

        System.out.println(System.nanoTime() - start);

        start = System.nanoTime();
        long sum2 = big.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        System.out.println(System.nanoTime() - start);
















    }
}
