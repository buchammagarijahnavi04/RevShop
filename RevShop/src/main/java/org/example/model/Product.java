package org.example.model;

import java.time.LocalDateTime;

public class Product {

    private int productId;
    private int sellerId;
    private int categoryId;
    private String name;
    private String description;
    private double price;
    private double mrp;
    private boolean isActive;
    private LocalDateTime createdAt;

    private String categoryName;
    private int stock;

    public Product() {}

    public Product(int productId, int sellerId, int categoryId,
                   String name, String description,
                   double price, double mrp,
                   boolean isActive, LocalDateTime createdAt) {
        this.productId = productId;
        this.sellerId = sellerId;
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.mrp = mrp;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getMrp() { return mrp; }
    public void setMrp(double mrp) { this.mrp = mrp; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}

