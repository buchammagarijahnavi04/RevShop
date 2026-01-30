package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Category;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {


    private static final Logger logger =
            LoggerFactory.getLogger(CategoryDao.class);

    public boolean addCategory(Category category) {

        String sql =
                "INSERT INTO category(name, description) VALUES (?, ?)";

        logger.info("Attempting to add category | name={}",
                category.getName());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                logger.info("Category added successfully | name={}",
                        category.getName());
                return true;
            } else {
                logger.warn("Category insert returned 0 rows | name={}",
                        category.getName());
            }

        } catch (Exception e) {
            logger.error(
                    "Error while adding category | name={}",
                    category.getName(),
                    e
            );
        }
        return false;
    }

    public List<Category> getAllCategories() {

        List<Category> categories = new ArrayList<>();
        String sql = "SELECT category_id, name, description FROM category";

        logger.info("Fetching all categories");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category c = new Category();
                c.setCategoryId(rs.getInt("category_id"));
                c.setName(rs.getString("name"));
                c.setDescription(rs.getString("description"));
                categories.add(c);
            }

            logger.info("Total categories fetched = {}", categories.size());

        } catch (Exception e) {
            logger.error("Error fetching categories", e);
        }
        return categories;
    }
}
