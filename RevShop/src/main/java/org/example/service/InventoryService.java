package org.example.service;

import org.example.dao.InventoryDao;

public class InventoryService {

    private InventoryDao inventoryDao;

    public InventoryService() {
        this.inventoryDao = new InventoryDao();
    }

    public InventoryService(InventoryDao inventoryDao) {
        this.inventoryDao = inventoryDao;
    }

    public boolean updateStock(int productId, int quantity) {
        return inventoryDao.updateStock(productId, quantity);
    }
}
