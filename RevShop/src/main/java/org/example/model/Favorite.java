package org.example.model;

import java.time.LocalDateTime;

public class Favorite {

    private int favoriteId;
    private int buyerId;
    private int productId;
    private LocalDateTime createdAt;

    public Favorite() {}

    public Favorite(int favoriteId, int buyerId, int productId, LocalDateTime createdAt) {
        this.favoriteId = favoriteId;
        this.buyerId = buyerId;
        this.productId = productId;
        this.createdAt = createdAt;
    }

    public int getFavoriteId() { return favoriteId; }
    public void setFavoriteId(int favoriteId) { this.favoriteId = favoriteId; }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
