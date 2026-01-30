package org.example.service;

import org.example.dao.OrderDao;

public class OrderService {

    private OrderDao orderDao;

    public OrderService() {
        this.orderDao = new OrderDao();
    }

    public OrderService(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    public int placeOrder(int buyerId, int sellerId, double totalAmount) {
        return orderDao.createOrder(buyerId, sellerId, totalAmount);
    }
}
