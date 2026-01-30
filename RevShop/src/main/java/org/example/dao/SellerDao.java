package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Seller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SellerDao {

    private static final Logger logger =
            LoggerFactory.getLogger(SellerDao.class);


    public boolean register(Seller seller) {

        String sql =
                "INSERT INTO seller(email,password_hash,business_name,phone,status) " +
                        "VALUES (?,?,?,?,?)";

        logger.debug("DAO: Registering seller | email={}", seller.getEmail());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, seller.getEmail());
            ps.setString(2, seller.getPasswordHash());
            ps.setString(3, seller.getBusinessName());
            ps.setString(4, seller.getPhone());
            ps.setString(5, seller.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error(
                    "DAO: Error while registering seller | email={}",
                    seller.getEmail(),
                    e
            );
        }
        return false;
    }


    public Seller login(String email, String passwordHash) {

        String sql =
                "SELECT * FROM seller WHERE email=? AND password_hash=? AND status='ACTIVE'";

        logger.debug("DAO: Executing seller login query | email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Seller s = new Seller();
                s.setSellerId(rs.getInt("seller_id"));
                s.setEmail(rs.getString("email"));
                s.setBusinessName(rs.getString("business_name"));
                s.setStatus(rs.getString("status"));
                return s;
            }

        } catch (Exception e) {
            logger.error(
                    "DAO: Error during seller login | email={}",
                    email,
                    e
            );
        }
        return null;
    }
}
