package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {


    private static final Logger logger =
            LoggerFactory.getLogger(OrderDao.class);

    public int createOrder(int buyerId, int sellerId, double total) {

        String sql =
                "INSERT INTO orders(buyer_id, seller_id, total_amount, status) " +
                        "VALUES (?, ?, ?, ?)";

        logger.info(
                "Attempting to create order | buyerId={}, sellerId={}, total={}",
                buyerId, sellerId, total
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, sellerId);
            ps.setDouble(3, total);
            ps.setString(4, "PLACED");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int orderId = rs.getInt(1);
                    logger.info(
                            "Order created successfully | orderId={}, buyerId={}",
                            orderId, buyerId
                    );
                    return orderId;
                } else {
                    logger.warn(
                            "Order inserted but no generated key returned | buyerId={}, sellerId={}",
                            buyerId, sellerId
                    );
                }
            } else {
                logger.warn(
                        "Order insert returned 0 rows | buyerId={}, sellerId={}",
                        buyerId, sellerId
                );
            }

        } catch (Exception e) {
            logger.error(
                    "Error while creating order | buyerId={}, sellerId={}, total={}",
                    buyerId,
                    sellerId,
                    total,
                    e
            );
        }
        return -1;
    }

    public List<Order> getOrdersByBuyer(int buyerId) {

        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE buyer_id=? ORDER BY placed_at DESC";

        logger.info("Fetching orders for buyerId={}", buyerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setBuyerId(rs.getInt("buyer_id"));
                o.setSellerId(rs.getInt("seller_id"));
                o.setStatus(rs.getString("status"));
                o.setTotalAmount(rs.getDouble("total_amount"));
                o.setPlacedAt(rs.getTimestamp("placed_at").toLocalDateTime());
                orders.add(o);
            }

            logger.info("Orders fetched for buyerId={} | count={}", buyerId, orders.size());

        } catch (Exception e) {
            logger.error("Error fetching orders for buyerId={}", buyerId, e);
        }
        return orders;
    }

    public List<Order> getOrdersBySeller(int sellerId) {

        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE seller_id=? ORDER BY placed_at DESC";

        logger.info("Fetching orders for sellerId={}", sellerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setBuyerId(rs.getInt("buyer_id"));
                o.setSellerId(rs.getInt("seller_id"));
                o.setStatus(rs.getString("status"));
                o.setTotalAmount(rs.getDouble("total_amount"));
                o.setPlacedAt(rs.getTimestamp("placed_at").toLocalDateTime());
                orders.add(o);
            }

            logger.info("Orders fetched for sellerId={} | count={}", sellerId, orders.size());

        } catch (Exception e) {
            logger.error("Error fetching orders for sellerId={}", sellerId, e);
        }
        return orders;
    }
}
