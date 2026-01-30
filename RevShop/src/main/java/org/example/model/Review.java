package org.example.model;

import java.time.LocalDateTime;

public class Review {

    private int reviewId;
    private int buyerId;
    private int productId;
    private int rating;
    private String comment;
    private LocalDateTime createdAt;

    public Review() {}

    public Review(int reviewId, int buyerId, int productId,
                  int rating, String comment, LocalDateTime createdAt) {
        this.reviewId = reviewId;
        this.buyerId = buyerId;
        this.productId = productId;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
