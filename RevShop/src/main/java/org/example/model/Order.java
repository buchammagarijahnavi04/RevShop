package org.example.model;


import java.time.LocalDateTime;

public class Order {

    private int orderId;
    private int buyerId;
    private int sellerId;
    private String status;
    private double totalAmount;
    private LocalDateTime placedAt;
    private LocalDateTime updatedAt;

    public Order() {}

    public Order(int orderId, int buyerId, int sellerId,
                 String status, double totalAmount,
                 LocalDateTime placedAt, LocalDateTime updatedAt) {
        this.orderId = orderId;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.status = status;
        this.totalAmount = totalAmount;
        this.placedAt = placedAt;
        this.updatedAt = updatedAt;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getPlacedAt() { return placedAt; }
    public void setPlacedAt(LocalDateTime placedAt) { this.placedAt = placedAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
