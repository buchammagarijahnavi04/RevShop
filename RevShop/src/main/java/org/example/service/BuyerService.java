package org.example.service;

import org.example.dao.BuyerDao;
import org.example.model.Buyer;

public class BuyerService {

    private BuyerDao buyerDao;

    public BuyerService() {
        this.buyerDao = new BuyerDao();
    }

    public BuyerService(BuyerDao buyerDao) {
        this.buyerDao = buyerDao;
    }

    public boolean registerBuyer(Buyer buyer){
        buyer.setStatus("ACTIVE");
        return buyerDao.register(buyer);
    }

    public Buyer loginBuyer(String email, String passwordHash){
        return buyerDao.login(email, passwordHash);
    }
}
