package org.example.model;

import java.time.LocalDateTime;

public class Notification {

    private int notificationId;
    private Integer buyerId;
    private Integer sellerId;
    private String type;
    private String message;
    private boolean isRead;
    private LocalDateTime createdAt;


    public Notification() {}


    public Notification(int notificationId, Integer buyerId, Integer sellerId,
                        String type, String message,
                        boolean isRead, LocalDateTime createdAt) {
        this.notificationId = notificationId;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.type = type;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public Integer getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(Integer buyerId) {
        this.buyerId = buyerId;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean isRead) {
        this.isRead = isRead;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

