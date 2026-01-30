package org.example.service;

import org.example.dao.InventoryDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {

    @Mock
    private InventoryDao inventoryDao;

    @InjectMocks
    private InventoryService inventoryService;

    @Test
    void testUpdateStock_success() {
        when(inventoryDao.updateStock(1, 50)).thenReturn(true);

        boolean result = inventoryService.updateStock(1, 50);

        assertTrue(result);
        verify(inventoryDao).updateStock(1, 50);
    }

    @Test
    void testUpdateStock_failure() {
        when(inventoryDao.updateStock(999, 10)).thenReturn(false);

        boolean result = inventoryService.updateStock(999, 10);

        assertFalse(result);
        verify(inventoryDao).updateStock(999, 10);
    }

    @Test
    void testUpdateStock_zeroQuantity() {
        when(inventoryDao.updateStock(1, 0)).thenReturn(true);

        boolean result = inventoryService.updateStock(1, 0);

        assertTrue(result);
        verify(inventoryDao).updateStock(1, 0);
    }

    @Test
    void testUpdateStock_negativeQuantity() {
        when(inventoryDao.updateStock(1, -5)).thenReturn(true);

        boolean result = inventoryService.updateStock(1, -5);

        assertTrue(result);
        verify(inventoryDao).updateStock(1, -5);
    }
}
