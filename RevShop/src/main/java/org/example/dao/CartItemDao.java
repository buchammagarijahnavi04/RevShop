package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.CartItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartItemDao {


    private static final Logger logger =
            LoggerFactory.getLogger(CartItemDao.class);

    public boolean addItem(int cartId, int productId, int qty, double price) {

        String updateSql =
                "UPDATE cart_item SET quantity = quantity + ? WHERE cart_id=? AND product_id=?";
        String insertSql =
                "INSERT INTO cart_item(cart_id,product_id,quantity,unit_price) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {


            PreparedStatement ps = con.prepareStatement(updateSql);
            ps.setInt(1, qty);
            ps.setInt(2, cartId);
            ps.setInt(3, productId);

            int updated = ps.executeUpdate();

            if (updated > 0) {
                return true;
            }


            ps = con.prepareStatement(insertSql);
            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.setDouble(4, price);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error while adding cart item | cartId={}, productId={}",
                    cartId, productId, e);
        }
        return false;
    }

    public boolean removeItem(int cartId, int productId) {

        String sql = "DELETE FROM cart_item WHERE cart_id=? AND product_id=?";

        logger.info("Removing cart item | cartId={}, productId={}", cartId, productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Cart item removed | cartId={}, productId={}",
                        cartId, productId);
                return true;
            } else {
                logger.warn("Cart item not found | cartId={}, productId={}",
                        cartId, productId);
            }

        } catch (Exception e) {
            logger.error("Error removing cart item | cartId={}, productId={}",
                    cartId, productId, e);
        }
        return false;
    }

    public List<CartItem> getCartItems(int cartId) {
        List<CartItem> items = new ArrayList<>();
        String sql = "SELECT * FROM cart_item WHERE cart_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CartItem item = new CartItem();
                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));
                items.add(item);
            }
        } catch (Exception e) {
            logger.error("Error fetching cart items | cartId={}", cartId, e);
        }
        return items;
    }

    public boolean clearCart(int cartId) {
        String sql = "DELETE FROM cart_item WHERE cart_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.executeUpdate();
            logger.info("Cart cleared | cartId={}", cartId);
            return true;
        } catch (Exception e) {
            logger.error("Error clearing cart | cartId={}", cartId, e);
        }
        return false;
    }
}
