package org.example.controller;

import org.example.dao.InventoryDao;
import org.example.dao.ProductDao;
import org.example.model.Inventory;
import org.example.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class InventoryController {

    private static final Logger logger =
            LoggerFactory.getLogger(InventoryController.class);

    private InventoryDao inventoryDao = new InventoryDao();
    private ProductDao productDao = new ProductDao();
    private Scanner sc = new Scanner(System.in);

    public void addOrUpdateInventory(int sellerId) {
        logger.info("--- ADD/UPDATE INVENTORY ---");

        List<Product> products = productDao.getProductsBySeller(sellerId);

        if (products.isEmpty()) {
            logger.info("You have no products. Add a product first.");
            return;
        }

        for (Product p : products) {
            Inventory inv = inventoryDao.getByProductId(p.getProductId());
            int stock = (inv != null) ? inv.getStockQuantity() : 0;
            logger.info("ID:{} | {} | Current Stock: {}", p.getProductId(), p.getName(), stock);
        }

        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        Inventory existing = inventoryDao.getByProductId(productId);

        logger.info("Enter Stock Quantity:");
        int quantity = sc.nextInt();

        logger.info("Enter Low Stock Threshold:");
        int threshold = sc.nextInt();

        boolean success;
        if (existing == null) {
            success = inventoryDao.addInventory(productId, quantity, threshold);
        } else {
            success = inventoryDao.setStock(productId, quantity);
        }

        if (success) {
            logger.info("Inventory updated successfully!");
        } else {
            logger.error("Failed to update inventory.");
        }
    }

    public void viewLowStock(int sellerId) {
        logger.info("--- LOW STOCK ALERT ---");

        List<Inventory> lowStock = inventoryDao.getLowStockBySeller(sellerId);

        if (lowStock.isEmpty()) {
            logger.info("No low stock items.");
            return;
        }

        for (Inventory inv : lowStock) {
            Product p = productDao.getProductById(inv.getProductId());
            String name = (p != null) ? p.getName() : "Unknown";
            logger.info("Product: {} | Stock: {} | Threshold: {}",
                    name, inv.getStockQuantity(), inv.getThreshold());
        }
    }
}
