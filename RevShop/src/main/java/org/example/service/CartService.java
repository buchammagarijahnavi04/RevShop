package org.example.service;

import org.example.dao.CartDao;
import org.example.dao.CartItemDao;
import org.example.model.CartItem;
import org.example.config.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.List;

public class CartService {

    private static final Logger logger =
            LoggerFactory.getLogger(CartService.class);

    private CartDao cartDao;
    private CartItemDao cartItemDao;

    public CartService() {
        this.cartDao = new CartDao();
        this.cartItemDao = new CartItemDao();
    }

    public CartService(CartDao cartDao, CartItemDao cartItemDao) {
        this.cartDao = cartDao;
        this.cartItemDao = cartItemDao;
    }

    public void addToCart(int buyerId, int productId, int qty, double price) {
        int cartId = cartDao.getOrCreateCart(buyerId);
        cartItemDao.addItem(cartId, productId, qty, price);
    }

    public double calculateTotal(int buyerId) {

        int cartId = cartDao.getOrCreateCart(buyerId);
        String sql = "SELECT SUM(quantity * unit_price) FROM cart_item WHERE cart_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getDouble(1);

        } catch (Exception e) {
            logger.error("Error calculating cart total", e);
        }
        return 0;
    }

    public void viewCart(int buyerId) {

        int cartId = cartDao.getOrCreateCart(buyerId);

        String sql = """
                SELECT p.name, c.quantity, c.unit_price,
                       (c.quantity * c.unit_price) AS total
                FROM cart_item c
                JOIN product p ON c.product_id = p.product_id
                WHERE c.cart_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            logger.info("------ YOUR CART ------");

            while (rs.next()) {
                logger.info("{} | Qty:{} | {}",
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getDouble("total"));
            }

            logger.info("Cart Total = {}", calculateTotal(buyerId));

        } catch (Exception e) {
            logger.error("Error viewing cart", e);
        }
    }

    public List<CartItem> getCartItems(int buyerId) {
        int cartId = cartDao.getOrCreateCart(buyerId);
        return cartItemDao.getCartItems(cartId);
    }

    public void clearCart(int buyerId) {
        int cartId = cartDao.getOrCreateCart(buyerId);
        cartItemDao.clearCart(cartId);
    }
}
