package org.example;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.Optional;

@Getter
@NoArgsConstructor(force = true)
@AllArgsConstructor
//@RequiredArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
//@Data // - @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor
//@Value // - @Getter, @ToString, @EqualsAndHashCode, @AllArgsConstructor , wszystkie pola final, klasa final
@SuperBuilder
public class Customer extends Person {

    @Setter
    @ToString.Exclude
    @NonNull
    private Optional<String> pesel;

    @Getter(AccessLevel.PROTECTED)
    @With
    private String name;


    @Builder.Default
    private boolean active = true;

    @Singular
    private List<String> tags;


    @Getter
    private final Address residenceAddress;
    @ToString.Exclude
    private final Address mailingAddress;

//    public Customer(String name, String pesel, Address residenceAddress, Address mailingAddress) {
//        this.residenceAddress = residenceAddress;
//        this.mailingAddress = mailingAddress;
//    }


    public Optional<String> getDescription() {
        return Optional.of("description");
    }


    public Optional<Address> getAddress() {
        return Optional.ofNullable(mailingAddress);
    }

}
