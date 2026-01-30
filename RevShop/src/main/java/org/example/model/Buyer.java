package org.example.model;

import java.time.LocalDateTime;

public class Buyer {

    private int buyerId;
    private String email;
    private String passwordHash;
    private String phone;
    private String status;
    private LocalDateTime createdAt;

    public Buyer() {}

    public Buyer(int buyerId, String email, String passwordHash,
                 String phone, String status, LocalDateTime createdAt) {
        this.buyerId = buyerId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.phone = phone;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
