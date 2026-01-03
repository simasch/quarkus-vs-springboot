package ch.martinelli.performance.quarkus.model;

public record OrderItem(Long id, int quantity, Product product) {
}