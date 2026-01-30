package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Review;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ReviewDao {

    private static final Logger logger = LoggerFactory.getLogger(ReviewDao.class);

    public boolean addReview(Review review) {
        String sql = "INSERT INTO review(buyer_id, product_id, rating, comment) VALUES (?, ?, ?, ?)";

        logger.info("Adding review | buyerId={}, productId={}, rating={}",
                review.getBuyerId(), review.getProductId(), review.getRating());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getBuyerId());
            ps.setInt(2, review.getProductId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getComment());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Review added successfully | buyerId={}, productId={}",
                        review.getBuyerId(), review.getProductId());
                return true;
            }
        } catch (Exception e) {
            logger.error("Error adding review | buyerId={}, productId={}",
                    review.getBuyerId(), review.getProductId(), e);
        }
        return false;
    }

    public boolean updateReview(Review review) {
        String sql = "UPDATE review SET rating=?, comment=? WHERE buyer_id=? AND product_id=?";

        logger.info("Updating review | buyerId={}, productId={}",
                review.getBuyerId(), review.getProductId());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getRating());
            ps.setString(2, review.getComment());
            ps.setInt(3, review.getBuyerId());
            ps.setInt(4, review.getProductId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Review updated | buyerId={}, productId={}",
                        review.getBuyerId(), review.getProductId());
                return true;
            }
        } catch (Exception e) {
            logger.error("Error updating review | buyerId={}, productId={}",
                    review.getBuyerId(), review.getProductId(), e);
        }
        return false;
    }

    public boolean deleteReview(int buyerId, int productId) {
        String sql = "DELETE FROM review WHERE buyer_id=? AND product_id=?";

        logger.info("Deleting review | buyerId={}, productId={}", buyerId, productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Review deleted | buyerId={}, productId={}", buyerId, productId);
                return true;
            }
        } catch (Exception e) {
            logger.error("Error deleting review | buyerId={}, productId={}", buyerId, productId, e);
        }
        return false;
    }

    public List<Review> getReviewsByProduct(int productId) {
        List<Review> reviews = new ArrayList<>();
        String sql = "SELECT * FROM review WHERE product_id=? ORDER BY created_at DESC";

        logger.info("Fetching reviews for productId={}", productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Review r = new Review();
                r.setReviewId(rs.getInt("review_id"));
                r.setBuyerId(rs.getInt("buyer_id"));
                r.setProductId(rs.getInt("product_id"));
                r.setRating(rs.getInt("rating"));
                r.setComment(rs.getString("comment"));
                r.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                reviews.add(r);
            }
            logger.info("Reviews fetched for productId={} | count={}", productId, reviews.size());
        } catch (Exception e) {
            logger.error("Error fetching reviews for productId={}", productId, e);
        }
        return reviews;
    }

    public Review getReviewByBuyerAndProduct(int buyerId, int productId) {
        String sql = "SELECT * FROM review WHERE buyer_id=? AND product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Review r = new Review();
                r.setReviewId(rs.getInt("review_id"));
                r.setBuyerId(rs.getInt("buyer_id"));
                r.setProductId(rs.getInt("product_id"));
                r.setRating(rs.getInt("rating"));
                r.setComment(rs.getString("comment"));
                r.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                return r;
            }
        } catch (Exception e) {
            logger.error("Error fetching review | buyerId={}, productId={}", buyerId, productId, e);
        }
        return null;
    }

    public double getAverageRating(int productId) {
        String sql = "SELECT AVG(rating) as avg_rating FROM review WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("avg_rating");
            }
        } catch (Exception e) {
            logger.error("Error calculating average rating for productId={}", productId, e);
        }
        return 0.0;
    }
}
