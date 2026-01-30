package org.example.service;

import org.example.dao.BuyerDao;
import org.example.model.Buyer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BuyerServiceTest {

    @Mock
    private BuyerDao buyerDao;

    @InjectMocks
    private BuyerService buyerService;

    @Test
    void testRegisterBuyer_success() {
        Buyer buyer = new Buyer();
        buyer.setEmail("test@test.com");
        buyer.setPasswordHash("password123");
        buyer.setPhone("9876543210");

        when(buyerDao.register(any(Buyer.class))).thenReturn(true);

        buyerService.registerBuyer(buyer);

        verify(buyerDao, times(1)).register(any(Buyer.class));
    }

    @Test
    void testRegisterBuyer_failure() {
        Buyer buyer = new Buyer();
        buyer.setEmail("test@test.com");

        when(buyerDao.register(any(Buyer.class))).thenReturn(false);

        buyerService.registerBuyer(buyer);

        verify(buyerDao, times(1)).register(any(Buyer.class));
    }

    @Test
    void testLoginBuyer_validCredentials() {
        Buyer expectedBuyer = new Buyer();
        expectedBuyer.setEmail("test@test.com");
        expectedBuyer.setStatus("ACTIVE");

        when(buyerDao.login(anyString(), anyString())).thenReturn(expectedBuyer);

        buyerService.loginBuyer("test@test.com", "password123");

        verify(buyerDao, times(1)).login(eq("test@test.com"), eq("password123"));
    }

    @Test
    void testLoginBuyer_invalidCredentials() {
        when(buyerDao.login(anyString(), anyString())).thenReturn(null);

        buyerService.loginBuyer("invalid@email.com", "wrongpass");

        verify(buyerDao, times(1)).login(eq("invalid@email.com"), eq("wrongpass"));
    }
}
