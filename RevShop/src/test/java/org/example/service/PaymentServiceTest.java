package org.example.service;

import org.example.dao.PaymentDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentDao paymentDao;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void testProcessPayment_success() {
        when(paymentDao.savePayment(eq(1), eq(100.0), eq("UPI"), anyString())).thenReturn(true);

        boolean result = paymentService.processPayment(1, 100.0);

        assertTrue(result);
        verify(paymentDao).savePayment(eq(1), eq(100.0), eq("UPI"), anyString());
    }

    @Test
    void testProcessPayment_failure() {
        when(paymentDao.savePayment(eq(1), eq(100.0), eq("UPI"), anyString())).thenReturn(false);

        boolean result = paymentService.processPayment(1, 100.0);

        assertFalse(result);
        verify(paymentDao).savePayment(eq(1), eq(100.0), eq("UPI"), anyString());
    }

    @Test
    void testProcessPayment_zeroAmount() {
        when(paymentDao.savePayment(eq(1), eq(0.0), eq("UPI"), anyString())).thenReturn(true);

        boolean result = paymentService.processPayment(1, 0.0);

        assertTrue(result);
        verify(paymentDao).savePayment(eq(1), eq(0.0), eq("UPI"), anyString());
    }
}
