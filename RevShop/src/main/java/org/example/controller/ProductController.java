package org.example.controller;

import org.example.model.Category;
import org.example.model.Product;
import org.example.dao.CategoryDao;
import org.example.dao.InventoryDao;
import org.example.dao.ProductDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class ProductController {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductController.class);

    private ProductDao productDao = new ProductDao();
    private CategoryDao categoryDao = new CategoryDao();
    private InventoryDao inventoryDao = new InventoryDao();
    private Scanner sc = new Scanner(System.in);

    public void addProduct(int sellerId) {

        logger.info("Starting product creation for sellerId={}", sellerId);


        logger.info("--- AVAILABLE CATEGORIES ---");
        List<Category> categories = categoryDao.getAllCategories();
        if (categories.isEmpty()) {
            logger.warn("No categories available. Please contact admin.");
            return;
        }
        for (Category c : categories) {
            logger.info("ID:{} | {}", c.getCategoryId(), c.getName());
        }

        Product p = new Product();
        p.setSellerId(sellerId);

        logger.info("Enter Category ID:");
        p.setCategoryId(sc.nextInt());

        logger.info("Enter Product Name:");
        sc.nextLine(); // consume leftover newline
        p.setName(sc.nextLine());

        logger.info("Enter Description:");
        p.setDescription(sc.nextLine());

        logger.info("Enter Price:");
        p.setPrice(sc.nextDouble());

        logger.info("Enter MRP:");
        p.setMrp(sc.nextDouble());

        logger.info("Enter Stock Quantity:");
        int stockQty = sc.nextInt();

        logger.info("Enter Low Stock Threshold:");
        int threshold = sc.nextInt();

        p.setActive(true);

        logger.info(
                "Attempting to save product | sellerId={}, categoryId={}, name={}",
                sellerId, p.getCategoryId(), p.getName()
        );

        int productId = productDao.addProduct(p);
        if (productId > 0) {
            // Add inventory for the new product
            inventoryDao.addInventory(productId, stockQty, threshold);
            logger.info(
                    "Product added successfully | productId={}, productName={}, stock={}",
                    productId, p.getName(), stockQty
            );
        } else {
            logger.error(
                    "Failed to add product | sellerId={}, categoryId={}",
                    sellerId, p.getCategoryId()
            );
        }
    }

    // ================= VIEW ALL PRODUCTS =================
    public void viewAllProducts() {
        logger.info("--- ALL PRODUCTS ---");

        List<Product> products = productDao.getAllActiveProducts();

        if (products.isEmpty()) {
            logger.info("No products available.");
            return;
        }

        for (Product p : products) {
            logger.info("ID:{} | {} | Category: {} | Price: Rs.{} | Stock: {}",
                    p.getProductId(), p.getName(), p.getCategoryName(),
                    p.getPrice(), p.getStock());
        }
    }

    // ================= VIEW BY CATEGORY =================
    public void viewByCategory() {
        logger.info("--- CATEGORIES ---");

        List<Category> categories = categoryDao.getAllCategories();

        if (categories.isEmpty()) {
            logger.info("No categories available.");
            return;
        }

        for (Category c : categories) {
            logger.info("ID:{} | {}", c.getCategoryId(), c.getName());
        }

        logger.info("Enter Category ID:");
        int categoryId = sc.nextInt();

        List<Product> products = productDao.getProductsByCategory(categoryId);

        if (products.isEmpty()) {
            logger.info("No products in this category.");
            return;
        }

        logger.info("--- PRODUCTS IN CATEGORY ---");
        for (Product p : products) {
            logger.info("ID:{} | {} | Price: Rs.{} | Stock: {}",
                    p.getProductId(), p.getName(), p.getPrice(), p.getStock());
        }
    }


    public void viewProductDetails() {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        Product p = productDao.getProductById(productId);

        if (p == null) {
            logger.warn("Product not found | productId={}", productId);
            return;
        }

        logger.info("--- PRODUCT DETAILS ---");
        logger.info("Name: {}", p.getName());
        logger.info("Category: {}", p.getCategoryName());
        logger.info("Description: {}", p.getDescription());
        logger.info("Price: Rs.{}", p.getPrice());
        logger.info("MRP: Rs.{}", p.getMrp());
        logger.info("Stock Available: {}", p.getStock());
    }


    public void viewSellerProducts(int sellerId) {
        logger.info("--- YOUR PRODUCTS ---");

        List<Product> products = productDao.getProductsBySeller(sellerId);

        if (products.isEmpty()) {
            logger.info("You have no products.");
            return;
        }

        for (Product p : products) {
            logger.info("ID:{} | {} | Category: {} | Price: Rs.{} | MRP: Rs.{} | Stock: {}",
                    p.getProductId(), p.getName(), p.getCategoryName(),
                    p.getPrice(), p.getMrp(), p.getStock());
        }
    }


    public void updateProduct(int sellerId) {
        viewSellerProducts(sellerId);

        logger.info("Enter Product ID to update:");
        int productId = sc.nextInt();

        Product p = productDao.getProductById(productId);
        if (p == null || p.getSellerId() != sellerId) {
            logger.warn("Product not found or does not belong to you.");
            return;
        }

        p.setProductId(productId);
        p.setSellerId(sellerId);

        logger.info("Enter new Name (current: {}):", p.getName());
        sc.nextLine();
        String name = sc.nextLine();
        if (!name.isBlank()) p.setName(name);

        logger.info("Enter new Description:");
        String desc = sc.nextLine();
        if (!desc.isBlank()) p.setDescription(desc);

        logger.info("Enter new Price (current: {}):", p.getPrice());
        String priceStr = sc.nextLine();
        if (!priceStr.isBlank()) p.setPrice(Double.parseDouble(priceStr));

        logger.info("Enter new MRP (current: {}):", p.getMrp());
        String mrpStr = sc.nextLine();
        if (!mrpStr.isBlank()) p.setMrp(Double.parseDouble(mrpStr));

        if (productDao.updateProduct(p)) {
            logger.info("Product updated successfully!");
        } else {
            logger.error("Failed to update product.");
        }
    }


    public void deleteProduct(int sellerId) {
        viewSellerProducts(sellerId);

        logger.info("Enter Product ID to delete:");
        int productId = sc.nextInt();

        if (productDao.deleteProduct(productId, sellerId)) {
            logger.info("Product deleted successfully!");
        } else {
            logger.error("Failed to delete product.");
        }
    }
}
