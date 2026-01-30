package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Favorite;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDao {

    private static final Logger logger = LoggerFactory.getLogger(FavoriteDao.class);

    public boolean addFavorite(int buyerId, int productId) {
        String sql = "INSERT INTO favorite(buyer_id, product_id) VALUES (?, ?)";

        logger.info("Adding favorite | buyerId={}, productId={}", buyerId, productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Favorite added | buyerId={}, productId={}", buyerId, productId);
                return true;
            }
        } catch (Exception e) {
            logger.error("Error adding favorite | buyerId={}, productId={}", buyerId, productId, e);
        }
        return false;
    }

    public boolean removeFavorite(int buyerId, int productId) {
        String sql = "DELETE FROM favorite WHERE buyer_id=? AND product_id=?";

        logger.info("Removing favorite | buyerId={}, productId={}", buyerId, productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                logger.info("Favorite removed | buyerId={}, productId={}", buyerId, productId);
                return true;
            }
        } catch (Exception e) {
            logger.error("Error removing favorite | buyerId={}, productId={}", buyerId, productId, e);
        }
        return false;
    }

    public List<Favorite> getFavoritesByBuyer(int buyerId) {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT * FROM favorite WHERE buyer_id=? ORDER BY created_at DESC";

        logger.info("Fetching favorites for buyerId={}", buyerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Favorite f = new Favorite();
                f.setFavoriteId(rs.getInt("favorite_id"));
                f.setBuyerId(rs.getInt("buyer_id"));
                f.setProductId(rs.getInt("product_id"));
                f.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                favorites.add(f);
            }
            logger.info("Favorites fetched for buyerId={} | count={}", buyerId, favorites.size());
        } catch (Exception e) {
            logger.error("Error fetching favorites for buyerId={}", buyerId, e);
        }
        return favorites;
    }

    public boolean isFavorite(int buyerId, int productId) {
        String sql = "SELECT 1 FROM favorite WHERE buyer_id=? AND product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);
            ResultSet rs = ps.executeQuery();

            return rs.next();
        } catch (Exception e) {
            logger.error("Error checking favorite | buyerId={}, productId={}", buyerId, productId, e);
        }
        return false;
    }

    public int getFavoriteCount(int productId) {
        String sql = "SELECT COUNT(*) as count FROM favorite WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (Exception e) {
            logger.error("Error counting favorites for productId={}", productId, e);
        }
        return 0;
    }
}
