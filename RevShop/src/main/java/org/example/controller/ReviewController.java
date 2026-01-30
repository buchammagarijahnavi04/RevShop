package org.example.controller;

import org.example.model.Review;
import org.example.service.ReviewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class ReviewController {

    private static final Logger logger = LoggerFactory.getLogger(ReviewController.class);

    private ReviewService reviewService = new ReviewService();
    private Scanner sc = new Scanner(System.in);

    public void addReview(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        logger.info("Enter Rating (1-5):");
        int rating = sc.nextInt();
        sc.nextLine();

        logger.info("Enter Comment:");
        String comment = sc.nextLine();

        if (rating < 1 || rating > 5) {
            logger.error("Rating must be between 1 and 5!");
            return;
        }

        if (reviewService.addReview(buyerId, productId, rating, comment)) {
            logger.info("Review added successfully!");
        } else {
            logger.error("Failed to add review. You may have already reviewed this product.");
        }
    }

    public void updateReview(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        logger.info("Enter New Rating (1-5):");
        int rating = sc.nextInt();
        sc.nextLine();

        logger.info("Enter New Comment:");
        String comment = sc.nextLine();

        if (rating < 1 || rating > 5) {
            logger.error("Rating must be between 1 and 5!");
            return;
        }

        if (reviewService.updateReview(buyerId, productId, rating, comment)) {
            logger.info("Review updated successfully!");
        } else {
            logger.error("Failed to update review.");
        }
    }

    public void deleteReview(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        if (reviewService.deleteReview(buyerId, productId)) {
            logger.info("Review deleted successfully!");
        } else {
            logger.error("Failed to delete review.");
        }
    }

    public void viewProductReviews() {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        List<Review> reviews = reviewService.getProductReviews(productId);
        double avgRating = reviewService.getProductAverageRating(productId);

        logger.info("--- Product Reviews ---");
        logger.info("Average Rating: {}", String.format("%.1f", avgRating));

        if (reviews.isEmpty()) {
            logger.info("No reviews for this product.");
        } else {
            for (Review r : reviews) {
                logger.info("Rating: {} | Comment: {}", r.getRating(), r.getComment());
            }
        }
    }

    public void viewMyReview(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        Review review = reviewService.getBuyerReview(buyerId, productId);

        if (review != null) {
            logger.info("Your Review - Rating: {} | Comment: {}", review.getRating(), review.getComment());
        } else {
            logger.info("You haven't reviewed this product yet.");
        }
    }
}
