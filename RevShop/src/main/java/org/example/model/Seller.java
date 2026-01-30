package org.example.model;

import java.time.LocalDateTime;

public class Seller {

    private int sellerId;
    private String email;
    private String passwordHash;
    private String businessName;
    private String phone;
    private String status;
    private LocalDateTime createdAt;

    public Seller() {}

    public Seller(int sellerId, String email, String passwordHash,
                  String businessName, String phone,
                  String status, LocalDateTime createdAt) {
        this.sellerId = sellerId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.businessName = businessName;
        this.phone = phone;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

