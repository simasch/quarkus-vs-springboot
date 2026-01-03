package ch.martinelli.performance.springboot.model;

public record Customer(Long id, String firstName, String lastName, String street, String postalCode, String city) {
}
