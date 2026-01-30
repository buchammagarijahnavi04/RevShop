package org.example.service;

import org.example.dao.ReviewDao;
import org.example.model.Review;

import java.util.List;

public class ReviewService {

    private ReviewDao reviewDao;

    public ReviewService() {
        this.reviewDao = new ReviewDao();
    }

    public ReviewService(ReviewDao reviewDao) {
        this.reviewDao = reviewDao;
    }

    public boolean addReview(int buyerId, int productId, int rating, String comment) {
        Review review = new Review();
        review.setBuyerId(buyerId);
        review.setProductId(productId);
        review.setRating(rating);
        review.setComment(comment);
        return reviewDao.addReview(review);
    }

    public boolean updateReview(int buyerId, int productId, int rating, String comment) {
        Review review = new Review();
        review.setBuyerId(buyerId);
        review.setProductId(productId);
        review.setRating(rating);
        review.setComment(comment);
        return reviewDao.updateReview(review);
    }

    public boolean deleteReview(int buyerId, int productId) {
        return reviewDao.deleteReview(buyerId, productId);
    }

    public List<Review> getProductReviews(int productId) {
        return reviewDao.getReviewsByProduct(productId);
    }

    public Review getBuyerReview(int buyerId, int productId) {
        return reviewDao.getReviewByBuyerAndProduct(buyerId, productId);
    }

    public double getProductAverageRating(int productId) {
        return reviewDao.getAverageRating(productId);
    }
}
