package org.example;

import javax.swing.*;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringBufferInputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class LambdaDemo {
    public static void main(String[] args) {

        // (a, b) -> ...


        List<BankAccount> accounts = new ArrayList<>(List.of(
                new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03)),
                new SavingsAccount("PL02", BigDecimal.valueOf(5000), BigDecimal.valueOf(0.03)),
                new CheckingAccount("PL03", BigDecimal.valueOf(1000), BigDecimal.valueOf(5.0)),
                new SavingsAccount("PL04", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.05))
        ));





        accounts.sort((x, y) -> x.getBalance().compareTo(y.getBalance()));
        accounts.forEach(a -> System.out.println(a.getBalance()));

        accounts.sort((BankAccount x, BankAccount y) -> x.getBalance().compareTo(y.getBalance()));

        // () -> "stala"


        Predicate<BankAccount> valid = p -> {
            if (p.getBalance() == null) {
                return false;
            }

            if (p.getHistory() == null) {
                return false;
            }

            return true;
        };

        // zmienna musi byc final albo effectively final
        BigDecimal limit = new BigDecimal("1000");
        Predicate<BankAccount> expensive =  a -> a.getBalance().compareTo(limit) > 0;
//        limit = new BigDecimal("2000");


        // mozemy zmieniac obiekt
        List<String> example = new ArrayList<>();
        Consumer<BankAccount> b = a -> example.add(a.getAccountNumber());


        Product laptop = new Product("001", "Laptop", new BigDecimal("1000"), "123",  LocalDate.now(), 30);


        Function<Product, String> toName = p -> p.name();
        System.out.println(toName.apply(laptop));

        Predicate<Product> inStock = p -> p.stock() > 0;
        System.out.println(inStock.test(laptop));

        Consumer<Product> print = p -> System.out.println(p.name());
        print.accept(laptop);

        Supplier<String> id = () -> "1";
        System.out.println(id.get());


        BiFunction<BigDecimal, Integer, BigDecimal> total = (price, qty) -> price.multiply(BigDecimal.valueOf(qty));
        System.out.println(total.apply(new BigDecimal("19.99"), 3));

        BiPredicate<Product, Integer> canFulfill = (p, qty) -> p.stock() >= qty;
        System.out.println(canFulfill.test(laptop, 3));

        BiConsumer<String, Integer> printEntry = (sku, qty) -> System.out.println(sku + ": " + qty);
        printEntry.accept(laptop.sku(), laptop.stock());

        Function<String, String> upper1 = s -> s.toUpperCase();
        UnaryOperator<String> upper2 = s -> s.toUpperCase();


        BiFunction<String, String, String> concat1 = (price, qty) -> price + " " + qty;
        BinaryOperator<String> concat2 = (price, qty) -> price + " " + qty;


        Function<Integer, Integer> square = x -> x * x;

        IntUnaryOperator square1 = x -> x * x;

        ToIntFunction<Product> stockOf = Product::stock;
        System.out.println(stockOf.applyAsInt(laptop));

        IntPredicate isPositive = x -> x > 0;

        IntFunction<String> label = x -> "sztuk: " + x;
        System.out.println(label.apply(7));



        Consumer<String> print1 = System.out::println;


        // referencja do metody
        // 1. STATYCZNA
        Function<String, Integer> parse = Integer::parseInt;

        // 2. KONKRETNEGO OBIEKTU
        PrintStream out = System.out;
        Consumer<String> print2 = out::println;

        List<String> log = new ArrayList<>();
        Consumer<String> toLog = log::add;

        // 3. DOWOLNEGO OBIKETU DANEGO TYPU
        ToIntFunction<Product> stockOf1 = Product::stock;

        // 4. KONSTRUKTOR
        Supplier<List<Product>> newList = ArrayList::new;
        Function<String, BigDecimal> toMoney = BigDecimal::new;


        // x -> cos(x) albo x -> x.cos() to referencja a w kazdym innym przypadku lambda
        Function<Product, String> b1 = p -> p.name().toUpperCase();



        Function<Product, BigDecimal> price = Product::price;
        Function<BigDecimal, BigDecimal> withVat = p -> p.multiply(new BigDecimal("1.23"));
        Function<BigDecimal, String> format = p -> String.format("%.2f zł", p);

        Function<Product, String> priceLabel = price.andThen(withVat).andThen(format);
        System.out.println(priceLabel.apply(laptop));

        Function<BigDecimal, BigDecimal> minusTen = p -> p.subtract(new BigDecimal("10"));

        System.out.println(withVat.andThen(minusTen).apply(new BigDecimal("100"))); // 123 - 10 = 113

        System.out.println(withVat.compose(minusTen).apply(new BigDecimal("100"))); // (100-10) * 1.23 = 110.70


        // zwraca argument bez zmian
        Function<Product, Product> asIs = Function.identity();
        System.out.println(asIs.apply(laptop));

        Function<BigDecimal, BigDecimal> discount = 100 > 10 ? p -> p.multiply(new BigDecimal("0.8")) : Function.identity();


        Predicate<Product> inStock1 = p -> p.stock() > 0;
        Predicate<Product> cheap = p -> p.price().compareTo(new BigDecimal("100")) < 0;
        Predicate<Product> hasName = p -> p.name() != null;

        Predicate<Product> available = inStock1.and(hasName);
        Predicate<Product> outOfStock = inStock1.negate();
        Predicate<Product> anyIssue = inStock1.negate().or(hasName.negate());


        // not to to samo co negate ale mozna uzyc przy referencji
        Predicate<String> notEmpty = Predicate.not(String::isEmpty);

        Consumer<Product> log1 = p -> System.out.println(p.name());
        Consumer<Product> notify = p -> System.out.println(p.sku());

        Consumer<Product> onChange = log1.andThen(notify);
        onChange.accept(laptop);



        Function<String, String> read = path -> {
            try {
                return Files.readString(Path.of(path));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };


        ThrowingFunction<String, String> read2 = path -> Files.readString(Path.of(path));



    }
}
