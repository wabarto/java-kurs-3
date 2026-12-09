package org.example;

import java.util.Optional;

public class Address {
    private String street;
    private String city;

    public Optional<String> getCity() {
        return Optional.ofNullable(city);
    }
}
