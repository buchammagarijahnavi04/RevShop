package org.example.service;

import org.example.dao.SellerDao;
import org.example.model.Seller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SellerServiceTest {

    @Mock
    private SellerDao sellerDao;

    @InjectMocks
    private SellerService sellerService;

    @Test
    void testRegisterSeller_success() {
        Seller seller = new Seller();
        seller.setEmail("seller@test.com");
        seller.setPasswordHash("password123");
        seller.setBusinessName("Test Shop");
        seller.setPhone("9876543210");

        when(sellerDao.register(seller)).thenReturn(true);

        boolean result = sellerService.registerSeller(seller);

        assertTrue(result);
        assertEquals("ACTIVE", seller.getStatus());
        verify(sellerDao).register(seller);
    }

    @Test
    void testRegisterSeller_failure() {
        Seller seller = new Seller();
        seller.setEmail("seller@test.com");

        when(sellerDao.register(seller)).thenReturn(false);

        boolean result = sellerService.registerSeller(seller);

        assertFalse(result);
        assertEquals("ACTIVE", seller.getStatus());
        verify(sellerDao).register(seller);
    }

    @Test
    void testLoginSeller_validCredentials() {
        Seller expectedSeller = new Seller();
        expectedSeller.setEmail("seller@test.com");
        expectedSeller.setStatus("ACTIVE");

        when(sellerDao.login("seller@test.com", "password123")).thenReturn(expectedSeller);

        Seller result = sellerService.loginSeller("seller@test.com", "password123");

        assertNotNull(result);
        assertEquals("seller@test.com", result.getEmail());
        verify(sellerDao).login("seller@test.com", "password123");
    }

    @Test
    void testLoginSeller_invalidCredentials() {
        when(sellerDao.login("invalid@email.com", "wrongpass")).thenReturn(null);

        Seller result = sellerService.loginSeller("invalid@email.com", "wrongpass");

        assertNull(result);
        verify(sellerDao).login("invalid@email.com", "wrongpass");
    }
}
