package org.example.model;


import java.time.LocalDateTime;

public class Inventory {

    private int inventoryId;
    private int productId;
    private int stockQuantity;
    private int threshold;
    private LocalDateTime updatedAt;

    public Inventory() {}

    public Inventory(int inventoryId, int productId,
                     int stockQuantity, int threshold,
                     LocalDateTime updatedAt) {
        this.inventoryId = inventoryId;
        this.productId = productId;
        this.stockQuantity = stockQuantity;
        this.threshold = threshold;
        this.updatedAt = updatedAt;
    }

    public int getInventoryId() { return inventoryId; }
    public void setInventoryId(int inventoryId) { this.inventoryId = inventoryId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public int getThreshold() { return threshold; }
    public void setThreshold(int threshold) { this.threshold = threshold; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

