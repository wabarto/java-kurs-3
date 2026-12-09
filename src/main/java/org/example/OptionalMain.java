package org.example;

import java.util.Optional;

public class OptionalMain {
    public static void main(String[] args) {
        String a = null;
//        a.isBlank();

        Optional<String> b = Optional.of("Anna");
        Optional<String> c = Optional.ofNullable(a);
        Optional<String> d = Optional.empty();


        System.out.println(b.isPresent());
        System.out.println(c.isEmpty());

        System.out.println(c.orElse("123"));
        System.out.println(b.orElse("123"));

//        System.out.println(c.orElseThrow());
//        System.out.println(c.orElseThrow(() -> new RuntimeException()));


        System.out.println(b.orElse(expensiveCalculation()));
        c.orElseGet(() -> expensiveCalculation());


        b.ifPresent(value -> System.out.println(value));

        b.ifPresentOrElse(
                value -> System.out.println(value),
                () -> System.out.println("Nie ma takiej wartosci")
        );



        // isPresent() + get() - nie uzywamy, lepsze jest ifPresent()
        if (b.isPresent()) {
            String value = b.get();
            System.out.println(value);
        }

        // if (x != null) { .. }


        System.out.println(b.map(String::toUpperCase));


        System.out.println(c.map(String::toUpperCase));

        System.out.println(b.filter(val -> val.length() > 3));

        Optional<Customer> customer = Optional.of(new Customer());



//        Optional<String> description = customer.map(Customer::getDescription);

        Optional<String> description = customer.flatMap(Customer::getDescription);
        System.out.println(description);


        String city = customer.flatMap(Customer::getAddress)
                .flatMap(Address::getCity)
                .orElse("brak");



        // zle
        if (Optional.ofNullable(city).isPresent()) {

        }


        // dobrze
        if (city != null) {

        }







    }


    static String expensiveCalculation() {
        System.out.println("calculate");
        return "default";
    }
}
