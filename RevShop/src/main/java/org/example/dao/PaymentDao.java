package org.example.dao;

import org.example.config.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentDao {


    private static final Logger logger =
            LoggerFactory.getLogger(PaymentDao.class);

    public boolean savePayment(int orderId, double amount, String method, String ref) {

        String sql =
                "INSERT INTO payment(order_id, amount, method, status, transaction_ref) " +
                        "VALUES (?, ?, ?, ?, ?)";

        logger.info(
                "Attempting to save payment | orderId={}, amount={}, method={}, ref={}",
                orderId, amount, method, ref
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setDouble(2, amount);
            ps.setString(3, method);
            ps.setString(4, "SUCCESS");
            ps.setString(5, ref);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info(
                        "Payment saved successfully | orderId={}, ref={}",
                        orderId, ref
                );
                return true;
            } else {
                logger.warn(
                        "Payment insert returned 0 rows | orderId={}",
                        orderId
                );
            }

        } catch (Exception e) {
            logger.error(
                    "Error while saving payment | orderId={}, amount={}, method={}",
                    orderId,
                    amount,
                    method,
                    e
            );
        }
        return false;
    }
}
