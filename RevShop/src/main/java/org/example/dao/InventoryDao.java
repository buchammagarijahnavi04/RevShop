package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Inventory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InventoryDao {


    private static final Logger logger =
            LoggerFactory.getLogger(InventoryDao.class);

    public boolean updateStock(int productId, int quantity) {

        String sql =
                "UPDATE inventory " +
                        "SET stock_quantity = stock_quantity - ? " +
                        "WHERE product_id = ?";

        logger.info(
                "Attempting to update stock | productId={}, quantityToReduce={}",
                productId, quantity
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info(
                        "Stock updated successfully | productId={}, quantityReduced={}",
                        productId, quantity
                );
                return true;
            } else {
                logger.warn(
                        "Stock update affected 0 rows | productId={}",
                        productId
                );
            }

        } catch (Exception e) {
            logger.error(
                    "Error while updating stock | productId={}, quantity={}",
                    productId,
                    quantity,
                    e
            );
        }
        return false;
    }

    public Inventory getByProductId(int productId) {

        String sql = "SELECT * FROM inventory WHERE product_id=?";

        logger.info("Fetching inventory for productId={}", productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Inventory inv = new Inventory();
                inv.setInventoryId(rs.getInt("inventory_id"));
                inv.setProductId(rs.getInt("product_id"));
                inv.setStockQuantity(rs.getInt("stock_quantity"));
                inv.setThreshold(rs.getInt("threshold"));
                inv.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
                return inv;
            }

        } catch (Exception e) {
            logger.error("Error fetching inventory for productId={}", productId, e);
        }
        return null;
    }

    public boolean addInventory(int productId, int quantity, int threshold) {

        String sql = """
            INSERT INTO inventory(product_id, stock_quantity, threshold)
            VALUES (?, ?, ?)
        """;

        logger.info("Adding inventory | productId={}, qty={}, threshold={}",
                productId, quantity, threshold);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, quantity);
            ps.setInt(3, threshold);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Inventory added | productId={}", productId);
                return true;
            }

        } catch (Exception e) {
            logger.error("Error adding inventory | productId={}", productId, e);
        }
        return false;
    }

    public boolean setStock(int productId, int quantity) {

        String sql = "UPDATE inventory SET stock_quantity=? WHERE product_id=?";

        logger.info("Setting stock | productId={}, newQty={}", productId, quantity);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Stock updated | productId={}", productId);
                return true;
            }

        } catch (Exception e) {
            logger.error("Error setting stock | productId={}", productId, e);
        }
        return false;
    }

    public List<Inventory> getLowStockBySeller(int sellerId) {

        List<Inventory> lowStock = new ArrayList<>();
        String sql = """
            SELECT i.* FROM inventory i
            JOIN product p ON i.product_id = p.product_id
            WHERE p.seller_id=? AND i.stock_quantity <= i.threshold AND p.is_active=1
        """;

        logger.info("Fetching low stock items for sellerId={}", sellerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Inventory inv = new Inventory();
                inv.setInventoryId(rs.getInt("inventory_id"));
                inv.setProductId(rs.getInt("product_id"));
                inv.setStockQuantity(rs.getInt("stock_quantity"));
                inv.setThreshold(rs.getInt("threshold"));
                lowStock.add(inv);
            }

            logger.info("Low stock items for sellerId={} | count={}",
                    sellerId, lowStock.size());

        } catch (Exception e) {
            logger.error("Error fetching low stock for sellerId={}", sellerId, e);
        }
        return lowStock;
    }
}
