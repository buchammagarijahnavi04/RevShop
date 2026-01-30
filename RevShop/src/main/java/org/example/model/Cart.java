package org.example.model;


import java.time.LocalDateTime;

public class Cart {

    private int cartId;
    private int buyerId;
    private String status;
    private LocalDateTime updatedAt;

    public Cart() {}

    public Cart(int cartId, int buyerId, String status, LocalDateTime updatedAt) {
        this.cartId = cartId;
        this.buyerId = buyerId;
        this.status = status;
        this.updatedAt = updatedAt;
    }

    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

