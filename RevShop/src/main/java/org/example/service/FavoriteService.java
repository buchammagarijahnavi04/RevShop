package org.example.service;

import org.example.dao.FavoriteDao;
import org.example.model.Favorite;

import java.util.List;

public class FavoriteService {

    private FavoriteDao favoriteDao;

    public FavoriteService() {
        this.favoriteDao = new FavoriteDao();
    }

    public FavoriteService(FavoriteDao favoriteDao) {
        this.favoriteDao = favoriteDao;
    }

    public boolean addToFavorites(int buyerId, int productId) {
        return favoriteDao.addFavorite(buyerId, productId);
    }

    public boolean removeFromFavorites(int buyerId, int productId) {
        return favoriteDao.removeFavorite(buyerId, productId);
    }

    public List<Favorite> getBuyerFavorites(int buyerId) {
        return favoriteDao.getFavoritesByBuyer(buyerId);
    }

    public boolean isProductFavorite(int buyerId, int productId) {
        return favoriteDao.isFavorite(buyerId, productId);
    }

    public int getProductFavoriteCount(int productId) {
        return favoriteDao.getFavoriteCount(productId);
    }
}
