package org.example.service;

import org.example.dao.SellerDao;
import org.example.model.Seller;

public class SellerService {

    private SellerDao sellerDao;

    public SellerService() {
        this.sellerDao = new SellerDao();
    }

    public SellerService(SellerDao sellerDao) {
        this.sellerDao = sellerDao;
    }

    public boolean registerSeller(Seller seller) {
        seller.setStatus("ACTIVE");
        return sellerDao.register(seller);
    }

    public Seller loginSeller(String email, String passwordHash) {
        return sellerDao.login(email, passwordHash);
    }
}
