package org.example.service;

import org.example.dao.NotificationDao;

public class NotificationService {

    private NotificationDao notificationDao;

    public NotificationService() {
        this.notificationDao = new NotificationDao();
    }

    public NotificationService(NotificationDao notificationDao) {
        this.notificationDao = notificationDao;
    }

    public void notifyBuyer(int buyerId, String message) {
        notificationDao.notifyBuyer(buyerId, "INFO", message);
    }

    public void notifySeller(int sellerId, String message) {
        notificationDao.notifySeller(sellerId, "INFO", message);
    }
}
