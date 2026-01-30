package org.example.service;

import org.example.dao.CartDao;
import org.example.dao.CartItemDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @Mock
    private CartDao cartDao;

    @Mock
    private CartItemDao cartItemDao;

    @InjectMocks
    private CartService cartService;

    @Test
    void testAddToCart_success() {
        int buyerId = 1;
        int productId = 10;
        int qty = 2;
        double price = 50.0;
        int cartId = 5;

        when(cartDao.getOrCreateCart(buyerId)).thenReturn(cartId);

        cartService.addToCart(buyerId, productId, qty, price);

        verify(cartDao).getOrCreateCart(buyerId);
        verify(cartItemDao).addItem(cartId, productId, qty, price);
    }

    @Test
    void testAddToCart_newCart() {
        int buyerId = 2;
        int productId = 15;
        int qty = 1;
        double price = 100.0;
        int newCartId = 10;

        when(cartDao.getOrCreateCart(buyerId)).thenReturn(newCartId);

        cartService.addToCart(buyerId, productId, qty, price);

        verify(cartDao).getOrCreateCart(buyerId);
        verify(cartItemDao).addItem(newCartId, productId, qty, price);
    }

    @Test
    void testAddToCart_multipleItems() {
        int buyerId = 1;
        int cartId = 5;

        when(cartDao.getOrCreateCart(buyerId)).thenReturn(cartId);

        cartService.addToCart(buyerId, 10, 2, 50.0);
        cartService.addToCart(buyerId, 20, 1, 75.0);

        verify(cartDao, times(2)).getOrCreateCart(buyerId);
        verify(cartItemDao).addItem(cartId, 10, 2, 50.0);
        verify(cartItemDao).addItem(cartId, 20, 1, 75.0);
    }
}
