package org.example.controller;

import org.example.dao.NotificationDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotificationController {


    private static final Logger logger =
            LoggerFactory.getLogger(NotificationController.class);

    private NotificationDao notificationDao = new NotificationDao();

    public void notifyBuyer(int buyerId, String message) {

        logger.info("Sending notification to buyerId={} | message='{}'",
                buyerId, message);

        notificationDao.notifyBuyer(buyerId, "INFO", message);

        logger.info("Notification sent successfully to buyerId={}", buyerId);
    }

    public void notifySeller(int sellerId, String message) {

        logger.info("Sending notification to sellerId={} | message='{}'",
                sellerId, message);

        notificationDao.notifySeller(sellerId, "INFO", message);

        logger.info("Notification sent successfully to sellerId={}", sellerId);
    }
}
