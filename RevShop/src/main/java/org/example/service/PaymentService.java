package org.example.service;

import org.example.dao.PaymentDao;

import java.util.UUID;

public class PaymentService {

    private PaymentDao paymentDao;

    public PaymentService() {
        this.paymentDao = new PaymentDao();
    }

    public PaymentService(PaymentDao paymentDao) {
        this.paymentDao = paymentDao;
    }

    public boolean processPayment(int orderId, double amount) {
        String transactionRef = UUID.randomUUID().toString();
        return paymentDao.savePayment(orderId, amount, "UPI", transactionRef);
    }
}
