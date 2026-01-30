package org.example.dao;

import org.example.config.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderItemDao {


    private static final Logger logger =
            LoggerFactory.getLogger(OrderItemDao.class);

    public boolean addOrderItem(int orderId, int productId, int qty, double price) {

        String sql =
                "INSERT INTO order_item " +
                        "(order_id, product_id, quantity, unit_price, line_total) " +
                        "VALUES (?, ?, ?, ?, ?)";

        double lineTotal = qty * price;

        logger.info(
                "Attempting to add order item | orderId={}, productId={}, qty={}, price={}, lineTotal={}",
                orderId, productId, qty, price, lineTotal
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.setDouble(4, price);        // ✅ FIXED
            ps.setDouble(5, lineTotal);    // ✅ FIXED

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info(
                        "Order item added successfully | orderId={}, productId={}",
                        orderId, productId
                );
                return true;
            } else {
                logger.warn(
                        "Order item insert returned 0 rows | orderId={}, productId={}",
                        orderId, productId
                );
            }

        } catch (Exception e) {
            logger.error(
                    "Error while adding order item | orderId={}, productId={}",
                    orderId,
                    productId,
                    e
            );
        }
        return false;
    }
}
