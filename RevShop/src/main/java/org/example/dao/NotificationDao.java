package org.example.dao;

import org.example.config.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class NotificationDao {


    private static final Logger logger =
            LoggerFactory.getLogger(NotificationDao.class);

    public void notifyBuyer(int buyerId, String type, String msg) {
        logger.info(
                "Attempting to notify buyer | buyerId={}, type={}, message={}",
                buyerId, type, msg
        );
        insert(buyerId, null, type, msg);
    }

    public void notifySeller(int sellerId, String type, String msg) {
        logger.info(
                "Attempting to notify seller | sellerId={}, type={}, message={}",
                sellerId, type, msg
        );
        insert(null, sellerId, type, msg);
    }

    private void insert(Integer buyerId, Integer sellerId, String type, String msg) {

        String sql =
                "INSERT INTO notification(buyer_id, seller_id, type, message) " +
                        "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, buyerId);
            ps.setObject(2, sellerId);
            ps.setString(3, type);
            ps.setString(4, msg);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info(
                        "Notification inserted successfully | buyerId={}, sellerId={}, type={}",
                        buyerId, sellerId, type
                );
            } else {
                logger.warn(
                        "Notification insert returned 0 rows | buyerId={}, sellerId={}",
                        buyerId, sellerId
                );
            }

        } catch (Exception e) {
            logger.error(
                    "Error while inserting notification | buyerId={}, sellerId={}, type={}",
                    buyerId,
                    sellerId,
                    type,
                    e
            );
        }
    }
}
