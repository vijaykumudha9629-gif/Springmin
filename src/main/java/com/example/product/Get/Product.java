package com.example.product.Get;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatusCode;

public class Product {

    private Long productId;

    @NotBlank(message = "product name is Mandatory")
    private String ProductName;
    private String Category;

    @Min(value = 0,message = "Stock cannot be negative")
    private int Stock;

    @Positive(message = "price should be greater then zero")
    private double Price;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public int getStock() {
        return Stock;
    }

    public void setStock(int stock) {
        Stock = stock;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public Product(Long productId, String productName, String category,
                   int stock, double price) {
        this.productId = productId;
        ProductName = productName;
        Category = category;
        Stock = stock;
        Price = price;
    }

}
