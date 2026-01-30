package org.example.controller;

import org.example.dao.OrderDao;
import org.example.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class OrderController {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderController.class);

    private OrderDao orderDao = new OrderDao();

    public int placeOrder(int buyerId, int sellerId, double totalAmount) {

        logger.info(
                "Placing order | buyerId={}, sellerId={}, totalAmount={}",
                buyerId, sellerId, totalAmount
        );

        int orderId = orderDao.createOrder(buyerId, sellerId, totalAmount);

        if (orderId > 0) {
            logger.info("Order placed successfully | orderId={}", orderId);
        } else {
            logger.error(
                    "Order placement failed | buyerId={}, sellerId={}",
                    buyerId, sellerId
            );
        }
        return orderId;
    }

    public void viewBuyerOrders(int buyerId) {
        logger.info("--- YOUR ORDER HISTORY ---");

        List<Order> orders = orderDao.getOrdersByBuyer(buyerId);

        if (orders.isEmpty()) {
            logger.info("No orders found.");
            return;
        }

        for (Order o : orders) {
            logger.info("Order #{} | Status: {} | Total: Rs.{} | Date: {}",
                    o.getOrderId(), o.getStatus(), o.getTotalAmount(), o.getPlacedAt());
        }
    }

    public void viewSellerOrders(int sellerId) {
        logger.info("--- ORDERS FOR YOUR PRODUCTS ---");

        List<Order> orders = orderDao.getOrdersBySeller(sellerId);

        if (orders.isEmpty()) {
            logger.info("No orders found.");
            return;
        }

        for (Order o : orders) {
            logger.info("Order #{} | Buyer: {} | Status: {} | Total: Rs.{} | Date: {}",
                    o.getOrderId(), o.getBuyerId(), o.getStatus(),
                    o.getTotalAmount(), o.getPlacedAt());
        }
    }
}
