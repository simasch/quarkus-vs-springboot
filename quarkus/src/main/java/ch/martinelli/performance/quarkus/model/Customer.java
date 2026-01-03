package ch.martinelli.performance.quarkus.model;

public record Customer(Long id, String firstName, String lastName, String street, String postalCode, String city) {
}
