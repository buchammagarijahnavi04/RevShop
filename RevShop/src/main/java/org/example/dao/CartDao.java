package org.example.dao;

import org.example.config.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CartDao {

    private static final Logger logger =
            LoggerFactory.getLogger(CartDao.class);

    public int getOrCreateCart(int buyerId) {

        logger.debug("DAO: getOrCreateCart | buyerId={}", buyerId);

        try (Connection con = DBConnection.getConnection()) {


            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT cart_id FROM cart WHERE buyer_id=?"
                    );
            ps.setInt(1, buyerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("cart_id");
            }


            ps = con.prepareStatement("SELECT buyer_id FROM buyer WHERE buyer_id=?");
            ps.setInt(1, buyerId);
            rs = ps.executeQuery();
            if (!rs.next()) {
                logger.debug("DAO: Buyer does not exist | buyerId={}", buyerId);
                return -1;  // Buyer doesn't exist, can't create cart
            }

            ps = con.prepareStatement(
                    "INSERT INTO cart(buyer_id) VALUES (?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setInt(1, buyerId);
            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            logger.error(
                    "DAO: Error in getOrCreateCart | buyerId={}",
                    buyerId,
                    e
            );
        }
        return -1;
    }
}
