package org.example.controller;

import org.example.dao.BuyerDao;
import org.example.model.Buyer;
import org.example.util.PasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class BuyerController {

    private static final Logger logger =
            LoggerFactory.getLogger(BuyerController.class);

    private BuyerDao buyerDao = new BuyerDao();
    private Scanner sc = new Scanner(System.in);


    public Buyer login() {

        logger.info("Enter Email:");
        String email = sc.next();

        logger.info("Enter Password:");
        String password = sc.next();
        String passwordHash = PasswordUtil.hashPassword(password);

        Buyer buyer = buyerDao.login(email, passwordHash);

        if (buyer != null) {
            logger.info("Buyer login successful");
            return buyer;
        } else {
            logger.warn("Invalid buyer credentials");
            return null;
        }
    }


    public void register() {

        Buyer buyer = new Buyer();

        logger.info("Enter Email:");
        buyer.setEmail(sc.next());

        logger.info("Enter Password:");
        String password = sc.next();
        buyer.setPasswordHash(PasswordUtil.hashPassword(password));

        logger.info("Enter Phone:");
        buyer.setPhone(sc.next());

        buyer.setStatus("ACTIVE");

        if (buyerDao.register(buyer)) {
            logger.info("Buyer registered successfully");
        } else {
            logger.error("Buyer registration failed");
        }
    }
}
