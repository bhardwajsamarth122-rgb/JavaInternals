
package optional;

import java.util.Optional;
import java.util.stream.Stream;

public class OptionalUsage {
    public static void main(String[] args) {
        User user = new User(
                "Samarth Bhardwaj",
                23,
                new Address(
                        "Meerut",
                        "Pragati Nagar Meerut",
                        null
                )
        );

        Address samarthAddress = user.getAddress().orElse(new Address(null, null, null));
        Address samarthAddress2 = user.getAddress().orElseThrow(() -> new RuntimeException("Address not found"));
        Address samarthAddress3 = user.getAddress().orElseGet(() -> new Address(null, null, null));

        user.getAddress()
                .filter(
                        a ->
                                !a.getCity().orElse("").equalsIgnoreCase("ghaziabad"))
                .map(Address::getCity)
                .ifPresent(System.out::println);
    }
}

class User {
    private String name;
    private int age;
    private Address address;

    public User(String name, int age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }
}

class Address {
    private String city;
    private String street;
    private Integer postalCode;

    public Optional<String> getCity() {
        return Optional.ofNullable(city); // changed
    }

    public Optional<String> getStreet() {
        return Optional.ofNullable(street); // changed
    }

    public Optional<Integer> getPostalCode() {
        return Optional.ofNullable(postalCode);
    }

    public Address(String city, String street, Integer postalCode) {
        this.city = city;
        this.street = street;
        this.postalCode = postalCode;
    }
}
