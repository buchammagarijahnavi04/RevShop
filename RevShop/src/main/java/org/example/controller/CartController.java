package org.example.controller;

import org.example.dao.CartDao;
import org.example.dao.CartItemDao;
import org.example.model.Product;
import org.example.service.CartService;
import org.example.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class CartController {

    private static final Logger logger =
            LoggerFactory.getLogger(CartController.class);

    private CartService cartService = new CartService();
    private ProductService productService = new ProductService();
    private CartDao cartDao = new CartDao();
    private CartItemDao cartItemDao = new CartItemDao();
    private Scanner sc = new Scanner(System.in);

    public void addToCart(int buyerId) {

        logger.info("Available Products:");

        List<Product> products = productService.getAllProducts();
        for (Product p : products) {
            logger.info("{} | {} | ₹{}",
                    p.getProductId(),
                    p.getName(),
                    p.getPrice());
        }

        logger.info("Enter Product ID:");
        int productId = sc.nextInt();

        logger.info("Enter Quantity:");
        int qty = sc.nextInt();

        Product product = productService.getProductById(productId);

        if (product == null) {
            logger.error("Invalid product selected!");
            return;
        }

        cartService.addToCart(
                buyerId,
                productId,
                qty,
                product.getPrice()
        );

        logger.info("Product added to cart successfully!");
    }

    public void viewCart(int buyerId) {
        cartService.viewCart(buyerId);
    }

    public void removeFromCart(int buyerId) {
        viewCart(buyerId);

        logger.info("Enter Product ID to remove:");
        int productId = sc.nextInt();

        int cartId = cartDao.getOrCreateCart(buyerId);

        if (cartItemDao.removeItem(cartId, productId)) {
            logger.info("Product removed from cart!");
        } else {
            logger.error("Failed to remove product from cart.");
        }
    }
}
