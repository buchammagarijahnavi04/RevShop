package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Buyer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BuyerDao {

    private static final Logger logger =
            LoggerFactory.getLogger(BuyerDao.class);

    public boolean register(Buyer buyer) {
        String sql =
                "INSERT INTO buyer(email,password_hash,phone,status) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, buyer.getEmail());
            ps.setString(2, buyer.getPasswordHash());
            ps.setString(3, buyer.getPhone());
            ps.setString(4, buyer.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("DAO: Error registering buyer | email={}",
                    buyer.getEmail(), e);
        }
        return false;
    }


    public Buyer login(String email, String passwordHash) {

        String sql =
                "SELECT * FROM buyer WHERE email=? AND password_hash=?";

        logger.debug("DAO: Executing buyer login query | email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Buyer b = new Buyer();
                b.setBuyerId(rs.getInt("buyer_id"));
                b.setEmail(rs.getString("email"));
                b.setPhone(rs.getString("phone"));
                b.setStatus(rs.getString("status"));
                return b;
            }

        } catch (Exception e) {
            logger.error("DAO: Error during buyer login | email={}", email, e);
        }
        return null;
    }
}
