package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {


    private static final Logger logger =
            LoggerFactory.getLogger(ProductDao.class);


    public int addProduct(Product product) {

        String sql = """
            INSERT INTO product
            (seller_id, category_id, name, description, price, mrp, is_active)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        logger.info(
                "Attempting to insert product | sellerId={}, categoryId={}, name={}",
                product.getSellerId(),
                product.getCategoryId(),
                product.getName()
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, product.getSellerId());
            ps.setInt(2, product.getCategoryId());
            ps.setString(3, product.getName());
            ps.setString(4, product.getDescription());
            ps.setDouble(5, product.getPrice());
            ps.setDouble(6, product.getMrp());
            ps.setInt(7, product.isActive() ? 1 : 0);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int productId = rs.getInt(1);
                    logger.info(
                            "Product inserted successfully | productId={}, sellerId={}, productName={}",
                            productId, product.getSellerId(), product.getName()
                    );
                    return productId;
                }
            }
            logger.warn(
                    "Product insert returned 0 rows | sellerId={}, productName={}",
                    product.getSellerId(),
                    product.getName()
            );

        } catch (Exception e) {
            logger.error(
                    "Error while inserting product | sellerId={}, categoryId={}, name={}",
                    product.getSellerId(),
                    product.getCategoryId(),
                    product.getName(),
                    e
            );
        }
        return -1;
    }


    public List<Product> getAllActiveProducts() {

        List<Product> products = new ArrayList<>();
        String sql = """
            SELECT p.product_id, p.name, p.price, c.name AS category_name,
                   COALESCE(i.stock_quantity, 0) AS stock
            FROM product p
            LEFT JOIN category c ON p.category_id = c.category_id
            LEFT JOIN inventory i ON p.product_id = i.product_id
            WHERE p.is_active = 1
        """;

        logger.info("Fetching all active products");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setCategoryName(rs.getString("category_name"));
                p.setStock(rs.getInt("stock"));
                products.add(p);
            }

            logger.info("Total active products fetched = {}", products.size());

        } catch (Exception e) {
            logger.error("Error while fetching active products", e);
        }
        return products;
    }


    public Product getProductById(int productId) {

        String sql = """
            SELECT p.*, c.name AS category_name, COALESCE(i.stock_quantity, 0) AS stock
            FROM product p
            LEFT JOIN category c ON p.category_id = c.category_id
            LEFT JOIN inventory i ON p.product_id = i.product_id
            WHERE p.product_id=? AND p.is_active=1
        """;

        logger.info("Fetching product by productId={}", productId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setSellerId(rs.getInt("seller_id"));
                p.setCategoryId(rs.getInt("category_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                p.setMrp(rs.getDouble("mrp"));
                p.setActive(rs.getBoolean("is_active"));
                p.setCategoryName(rs.getString("category_name"));
                p.setStock(rs.getInt("stock"));

                logger.info("Product found | productId={}, name={}",
                        productId, p.getName());

                return p;
            } else {
                logger.warn("No active product found for productId={}", productId);
            }

        } catch (Exception e) {
            logger.error("Error fetching product | productId={}", productId, e);
        }
        return null;
    }


    public List<Product> getProductsByCategory(int categoryId) {

        List<Product> products = new ArrayList<>();
        String sql = """
            SELECT p.*, c.name AS category_name, COALESCE(i.stock_quantity, 0) AS stock
            FROM product p
            LEFT JOIN category c ON p.category_id = c.category_id
            LEFT JOIN inventory i ON p.product_id = i.product_id
            WHERE p.category_id=? AND p.is_active=1
        """;

        logger.info("Fetching products by categoryId={}", categoryId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setSellerId(rs.getInt("seller_id"));
                p.setCategoryId(rs.getInt("category_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                p.setMrp(rs.getDouble("mrp"));
                p.setActive(rs.getBoolean("is_active"));
                p.setCategoryName(rs.getString("category_name"));
                p.setStock(rs.getInt("stock"));
                products.add(p);
            }

            logger.info("Products fetched for categoryId={} | count={}",
                    categoryId, products.size());

        } catch (Exception e) {
            logger.error("Error fetching products by category | categoryId={}",
                    categoryId, e);
        }
        return products;
    }


    public List<Product> getProductsBySeller(int sellerId) {

        List<Product> products = new ArrayList<>();
        String sql = """
            SELECT p.*, c.name AS category_name, COALESCE(i.stock_quantity, 0) AS stock
            FROM product p
            LEFT JOIN category c ON p.category_id = c.category_id
            LEFT JOIN inventory i ON p.product_id = i.product_id
            WHERE p.seller_id=? AND p.is_active=1
        """;

        logger.info("Fetching products by sellerId={}", sellerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setSellerId(rs.getInt("seller_id"));
                p.setCategoryId(rs.getInt("category_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                p.setMrp(rs.getDouble("mrp"));
                p.setActive(rs.getBoolean("is_active"));
                p.setCategoryName(rs.getString("category_name"));
                p.setStock(rs.getInt("stock"));
                products.add(p);
            }

            logger.info("Products fetched for sellerId={} | count={}",
                    sellerId, products.size());

        } catch (Exception e) {
            logger.error("Error fetching products by seller | sellerId={}",
                    sellerId, e);
        }
        return products;
    }

    public boolean updateProduct(Product p) {

        String sql = """
            UPDATE product
            SET name=?, description=?, price=?, mrp=?
            WHERE product_id=? AND seller_id=?
        """;

        logger.info("Updating product | productId={}, sellerId={}",
                p.getProductId(), p.getSellerId());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrice());
            ps.setDouble(4, p.getMrp());
            ps.setInt(5, p.getProductId());
            ps.setInt(6, p.getSellerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Product updated successfully | productId={}",
                        p.getProductId());
                return true;
            } else {
                logger.warn("Product update affected 0 rows | productId={}",
                        p.getProductId());
            }

        } catch (Exception e) {
            logger.error("Error updating product | productId={}",
                    p.getProductId(), e);
        }
        return false;
    }

    public boolean deleteProduct(int productId, int sellerId) {

        String sql = "UPDATE product SET is_active=0 WHERE product_id=? AND seller_id=?";

        logger.info("Deleting product (soft) | productId={}, sellerId={}",
                productId, sellerId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, sellerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Product deleted successfully | productId={}", productId);
                return true;
            } else {
                logger.warn("Product delete affected 0 rows | productId={}", productId);
            }

        } catch (Exception e) {
            logger.error("Error deleting product | productId={}", productId, e);
        }
        return false;
    }
}
