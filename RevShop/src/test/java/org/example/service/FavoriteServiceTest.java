package org.example.service;

import org.example.dao.FavoriteDao;
import org.example.model.Favorite;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FavoriteServiceTest {

    @Mock
    private FavoriteDao favoriteDao;

    @InjectMocks
    private FavoriteService favoriteService;

    @Test
    void testAddToFavorites_success() {
        when(favoriteDao.addFavorite(anyInt(), anyInt())).thenReturn(true);

        favoriteService.addToFavorites(1, 10);

        verify(favoriteDao, times(1)).addFavorite(eq(1), eq(10));
    }

    @Test
    void testAddToFavorites_failure() {
        when(favoriteDao.addFavorite(anyInt(), anyInt())).thenReturn(false);

        favoriteService.addToFavorites(1, 10);

        verify(favoriteDao, times(1)).addFavorite(eq(1), eq(10));
    }

    @Test
    void testRemoveFromFavorites_success() {
        when(favoriteDao.removeFavorite(anyInt(), anyInt())).thenReturn(true);

        favoriteService.removeFromFavorites(1, 10);

        verify(favoriteDao, times(1)).removeFavorite(eq(1), eq(10));
    }

    @Test
    void testRemoveFromFavorites_failure() {
        when(favoriteDao.removeFavorite(anyInt(), anyInt())).thenReturn(false);

        favoriteService.removeFromFavorites(1, 10);

        verify(favoriteDao, times(1)).removeFavorite(eq(1), eq(10));
    }

    @Test
    void testGetBuyerFavorites_returnsFavorites() {
        Favorite fav1 = new Favorite();
        fav1.setProductId(10);
        Favorite fav2 = new Favorite();
        fav2.setProductId(20);

        when(favoriteDao.getFavoritesByBuyer(anyInt())).thenReturn(Arrays.asList(fav1, fav2));

        favoriteService.getBuyerFavorites(1);

        verify(favoriteDao, times(1)).getFavoritesByBuyer(eq(1));
    }

    @Test
    void testGetBuyerFavorites_emptyList() {
        when(favoriteDao.getFavoritesByBuyer(anyInt())).thenReturn(Collections.emptyList());

        favoriteService.getBuyerFavorites(999);

        verify(favoriteDao, times(1)).getFavoritesByBuyer(eq(999));
    }

    @Test
    void testIsProductFavorite_true() {
        when(favoriteDao.isFavorite(anyInt(), anyInt())).thenReturn(true);

        favoriteService.isProductFavorite(1, 10);

        verify(favoriteDao, times(1)).isFavorite(eq(1), eq(10));
    }

    @Test
    void testIsProductFavorite_false() {
        when(favoriteDao.isFavorite(anyInt(), anyInt())).thenReturn(false);

        favoriteService.isProductFavorite(1, 999);

        verify(favoriteDao, times(1)).isFavorite(eq(1), eq(999));
    }

    @Test
    void testGetProductFavoriteCount() {
        when(favoriteDao.getFavoriteCount(anyInt())).thenReturn(25);

        favoriteService.getProductFavoriteCount(10);

        verify(favoriteDao, times(1)).getFavoriteCount(eq(10));
    }
}
