package org.example.controller;

import org.example.model.Favorite;
import org.example.service.FavoriteService;
import org.example.service.ProductService;
import org.example.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class FavoriteController {

    private static final Logger logger = LoggerFactory.getLogger(FavoriteController.class);

    private FavoriteService favoriteService = new FavoriteService();
    private ProductService productService = new ProductService();
    private Scanner sc = new Scanner(System.in);

    public void addToFavorites(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        if (favoriteService.addToFavorites(buyerId, productId)) {
            logger.info("Product added to favorites!");
        } else {
            logger.error("Failed to add to favorites. Product may already be in favorites.");
        }
    }

    public void removeFromFavorites(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        if (favoriteService.removeFromFavorites(buyerId, productId)) {
            logger.info("Product removed from favorites!");
        } else {
            logger.error("Failed to remove from favorites.");
        }
    }

    public void viewFavorites(int buyerId) {
        List<Favorite> favorites = favoriteService.getBuyerFavorites(buyerId);

        logger.info("--- Your Favorites ---");

        if (favorites.isEmpty()) {
            logger.info("No favorites yet.");
        } else {
            for (Favorite f : favorites) {
                Product p = productService.getProductById(f.getProductId());
                if (p != null) {
                    logger.info("Product ID: {} | Name: {} | Price: ₹{}",
                            p.getProductId(), p.getName(), p.getPrice());
                } else {
                    logger.info("Product ID: {} (Product no longer available)", f.getProductId());
                }
            }
        }
    }

    public void checkIfFavorite(int buyerId) {
        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        if (favoriteService.isProductFavorite(buyerId, productId)) {
            logger.info("This product is in your favorites!");
        } else {
            logger.info("This product is not in your favorites.");
        }
    }
}
