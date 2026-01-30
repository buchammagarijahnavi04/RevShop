package org.example;

import org.example.controller.*;
import org.example.model.Buyer;
import org.example.model.CartItem;
import org.example.model.Seller;
import org.example.service.CartService;
import org.example.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    private static final CartService cartService = new CartService();
    private static final InventoryService inventoryService = new InventoryService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BuyerController buyerController = new BuyerController();
        SellerController sellerController = new SellerController();
        ProductController productController = new ProductController();
        CartController cartController = new CartController();
        OrderController orderController = new OrderController();
        PaymentController paymentController = new PaymentController();
        NotificationController notificationController = new NotificationController();
        InventoryController inventoryController = new InventoryController();
        ReviewController reviewController = new ReviewController();
        FavoriteController favoriteController = new FavoriteController();

        while (true) {
            logger.info("====== REVSHOP ======");
            logger.info("1. Buyer Register");
            logger.info("2. Buyer Login");
            logger.info("3. Seller Register");
            logger.info("4. Seller Login");
            logger.info("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> buyerController.register();

                case 2 -> {
                    Buyer buyer = buyerController.login();
                    if (buyer != null) {
                        buyerMenu(
                                sc,
                                buyer,
                                productController,
                                cartController,
                                orderController,
                                paymentController,
                                notificationController,
                                reviewController,
                                favoriteController
                        );
                    }
                }

                case 3 -> sellerController.register();

                case 4 -> {
                    Seller seller = sellerController.login();
                    if (seller != null) {
                        sellerMenu(
                                sc,
                                seller,
                                productController,
                                orderController,
                                inventoryController,
                                reviewController
                        );
                    }
                }

                case 5 -> {
                    logger.info("Thank you for using RevShop!");
                    System.exit(0);
                }

                default -> logger.warn("Invalid option. Please try again.");
            }
        }
    }


    private static void buyerMenu(
            Scanner sc,
            Buyer buyer,
            ProductController productController,
            CartController cartController,
            OrderController orderController,
            PaymentController paymentController,
            NotificationController notificationController,
            ReviewController reviewController,
            FavoriteController favoriteController
    ) {

        while (true) {
            logger.info("--- BUYER MENU ---");
            logger.info("1. View All Products");
            logger.info("2. View Products by Category");
            logger.info("3. View Product Details");
            logger.info("4. Add to Cart");
            logger.info("5. Remove from Cart");
            logger.info("6. View Cart & Place Order");
            logger.info("7. Make Payment");
            logger.info("8. View Order History");
            logger.info("9. Add Review");
            logger.info("10. View Product Reviews");
            logger.info("11. Add to Favorites");
            logger.info("12. Remove from Favorites");
            logger.info("13. View My Favorites");
            logger.info("14. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> productController.viewAllProducts();

                case 2 -> productController.viewByCategory();

                case 3 -> productController.viewProductDetails();

                case 4 -> cartController.addToCart(buyer.getBuyerId());

                case 5 -> cartController.removeFromCart(buyer.getBuyerId());

                case 6 -> {
                    cartController.viewCart(buyer.getBuyerId());
                    double total = cartService.calculateTotal(buyer.getBuyerId());

                    if (total <= 0) {
                        logger.warn("Cart is empty. Cannot place order.");
                        break;
                    }

                    logger.info("Place order for Rs.{}? (1=Yes, 0=No):", total);
                    if (sc.nextInt() == 1) {
                        int orderId = orderController.placeOrder(
                                buyer.getBuyerId(),
                                1, // simplified sellerId
                                total
                        );

                        if (orderId > 0) {
                            // Reduce inventory stock for each cart item
                            List<CartItem> cartItems = cartService.getCartItems(buyer.getBuyerId());
                            for (CartItem item : cartItems) {
                                inventoryService.updateStock(item.getProductId(), item.getQuantity());
                            }

                            // Clear cart after order
                            cartService.clearCart(buyer.getBuyerId());

                            notificationController.notifyBuyer(
                                    buyer.getBuyerId(),
                                    "Order placed successfully!"
                            );
                            notificationController.notifySeller(
                                    1,
                                    "New order received!"
                            );
                        }
                    }
                }

                case 7 -> {
                    logger.info("Enter Order ID:");
                    int orderId = sc.nextInt();

                    logger.info("Enter Amount:");
                    double amount = sc.nextDouble();

                    paymentController.makePayment(orderId, amount);
                }

                case 8 -> orderController.viewBuyerOrders(buyer.getBuyerId());

                case 9 -> reviewController.addReview(buyer.getBuyerId());

                case 10 -> reviewController.viewProductReviews();

                case 11 -> favoriteController.addToFavorites(buyer.getBuyerId());

                case 12 -> favoriteController.removeFromFavorites(buyer.getBuyerId());

                case 13 -> favoriteController.viewFavorites(buyer.getBuyerId());

                case 14 -> {
                    logger.info("Buyer logged out.");
                    return;
                }

                default -> logger.warn("Invalid option. Please try again.");
            }
        }
    }


    private static void sellerMenu(
            Scanner sc,
            Seller seller,
            ProductController productController,
            OrderController orderController,
            InventoryController inventoryController,
            ReviewController reviewController
    ) {

        while (true) {
            logger.info("--- SELLER MENU ---");
            logger.info("1. Add Product");
            logger.info("2. View My Products");
            logger.info("3. Update Product");
            logger.info("4. Delete Product");
            logger.info("5. Add/Update Inventory");
            logger.info("6. View Low Stock");
            logger.info("7. View Orders");
            logger.info("8. View Product Reviews");
            logger.info("9. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> productController.addProduct(seller.getSellerId());

                case 2 -> productController.viewSellerProducts(seller.getSellerId());

                case 3 -> productController.updateProduct(seller.getSellerId());

                case 4 -> productController.deleteProduct(seller.getSellerId());

                case 5 -> inventoryController.addOrUpdateInventory(seller.getSellerId());

                case 6 -> inventoryController.viewLowStock(seller.getSellerId());

                case 7 -> orderController.viewSellerOrders(seller.getSellerId());

                case 8 -> reviewController.viewProductReviews();

                case 9 -> {
                    logger.info("Seller logged out.");
                    return;
                }

                default -> logger.warn("Invalid option. Please try again.");
            }
        }
    }
}
