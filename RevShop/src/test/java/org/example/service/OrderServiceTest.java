package org.example.service;

import org.example.dao.OrderDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderDao orderDao;

    @InjectMocks
    private OrderService orderService;

    @Test
    void testPlaceOrder_success() {
        when(orderDao.createOrder(1, 2, 100.0)).thenReturn(1);

        int orderId = orderService.placeOrder(1, 2, 100.0);

        assertEquals(1, orderId);
        verify(orderDao).createOrder(1, 2, 100.0);
    }

    @Test
    void testPlaceOrder_failure() {
        when(orderDao.createOrder(1, 2, 100.0)).thenReturn(-1);

        int orderId = orderService.placeOrder(1, 2, 100.0);

        assertEquals(-1, orderId);
        verify(orderDao).createOrder(1, 2, 100.0);
    }

    @Test
    void testPlaceOrder_withZeroAmount() {
        when(orderDao.createOrder(1, 2, 0.0)).thenReturn(2);

        int orderId = orderService.placeOrder(1, 2, 0.0);

        assertEquals(2, orderId);
        verify(orderDao).createOrder(1, 2, 0.0);
    }
}
