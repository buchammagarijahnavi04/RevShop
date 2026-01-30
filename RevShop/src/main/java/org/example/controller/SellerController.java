package org.example.controller;

import org.example.dao.SellerDao;
import org.example.model.Seller;
import org.example.util.PasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class SellerController {

    private static final Logger logger =
            LoggerFactory.getLogger(SellerController.class);

    private SellerDao sellerDao = new SellerDao();
    private Scanner sc = new Scanner(System.in);

    public Seller login() {
        logger.info("Enter Email:");
        String email = sc.next();

        logger.info("Enter Password:");
        String password = sc.next();
        String passwordHash = PasswordUtil.hashPassword(password);

        Seller seller = sellerDao.login(email, passwordHash);

        if (seller != null) {
            logger.info("Seller login successful | sellerId={}", seller.getSellerId());
        } else {
            logger.warn("Invalid seller credentials for email={}", email);
        }
        return seller;
    }

    public void register() {
        Seller seller = new Seller();

        logger.info("Enter Email:");
        seller.setEmail(sc.next());

        logger.info("Enter Password:");
        String password = sc.next();
        seller.setPasswordHash(PasswordUtil.hashPassword(password));

        logger.info("Enter Business Name:");
        seller.setBusinessName(sc.next());

        logger.info("Enter Phone:");
        seller.setPhone(sc.next());

        seller.setStatus("ACTIVE");

        if (sellerDao.register(seller)) {
            logger.info("Seller registered successfully | email={}", seller.getEmail());
        } else {
            logger.error("Seller registration failed | email={}", seller.getEmail());
        }
    }
}

