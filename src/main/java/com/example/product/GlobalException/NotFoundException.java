package com.example.product.GlobalException;

public class NotFoundException extends RuntimeException{
    public NotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
