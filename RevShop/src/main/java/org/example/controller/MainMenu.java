package org.example.controller;

import org.example.model.Buyer;
import org.example.model.Seller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class MainMenu {

    private static final Logger logger =
            LoggerFactory.getLogger(MainMenu.class);

    public void start() {

        Scanner sc = new Scanner(System.in);
        BuyerController buyerController = new BuyerController();
        SellerController sellerController = new SellerController();

        while (true) {

            logger.info("1. Buyer Register");
            logger.info("2. Buyer Login");
            logger.info("3. Seller Register");
            logger.info("4. Seller Login");
            logger.info("5. Exit");
            logger.info("Enter your choice:");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    logger.info("Buyer Register selected");
                    buyerController.register();
                    break;

                case 2:
                    logger.info("Buyer Login selected");
                    Buyer buyer = buyerController.login();
                    if (buyer != null) {
                        logger.info("Buyer Dashboard loaded (buyerId={})",
                                buyer.getBuyerId());
                    }
                    break;

                case 3:
                    logger.info("Seller Register selected");
                    sellerController.register();
                    break;

                case 4:
                    logger.info("Seller Login selected");
                    Seller seller = sellerController.login();
                    if (seller != null) {
                        logger.info("Seller Dashboard loaded (sellerId={})",
                                seller.getSellerId());
                    }
                    break;

                case 5:
                    logger.info("Application exited by user");
                    System.exit(0);
                    break;

                default:
                    logger.warn("Invalid menu choice entered: {}", choice);
            }
        }
    }
}
