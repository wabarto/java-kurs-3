package org.example;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        List<ProductStream> products = List.of(
                new ProductStream("001", "Laptop", "ELEKTRONIKA", new BigDecimal("1000"), 30, 0.03, List.of("1", "2")),
                new ProductStream("001", "Samsung", "TELEFONY", new BigDecimal("1299"), 30, 0.03, List.of("1", "2")),
                new ProductStream("001", "Monitor", "ELEKTRONIKA", new BigDecimal("1000"), 0, 0.03, List.of("1", "2")),
                new ProductStream("001", "Klawiatura", "AKCESORIA", new BigDecimal("50"), 0, 0.03, List.of("1", "2")),
                new ProductStream("001", "Myszka", "AKCESORIA", new BigDecimal("133"), 30, 0.03, List.of("1", "2"))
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




    }
}
