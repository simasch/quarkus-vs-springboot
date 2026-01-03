package ch.martinelli.performance.springboot.model;

public record OrderItem(Long id, int quantity, Product product) {
}