package org.example.controller;

import org.example.dao.PaymentDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class PaymentController {


    private static final Logger logger =
            LoggerFactory.getLogger(PaymentController.class);

    private PaymentDao paymentDao = new PaymentDao();

    public void makePayment(int orderId, double amount) {

        logger.info("Initiating payment | orderId={}, amount={}", orderId, amount);

        String ref = UUID.randomUUID().toString();
        logger.info("Generated transaction reference: {}", ref);

        boolean success = paymentDao.savePayment(orderId, amount, "UPI", ref);
        if (orderId <= 0) {
            logger.error("Invalid order. Payment blocked.");
            return;
        }

        if (success) {
            logger.info("Payment successful | orderId={}, ref={}", orderId, ref);
        } else {
            logger.error("Payment failed | orderId={}, ref={}", orderId, ref);
        }
    }
}
