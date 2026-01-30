package org.example.service;

import org.example.dao.ProductDao;
import org.example.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductService.class);

    private ProductDao productDao;

    public ProductService() {
        this.productDao = new ProductDao();
    }

    public ProductService(ProductDao productDao) {
        this.productDao = productDao;
    }



    public int addProduct(Product product) {
        logger.info(
                "Service: Adding product | sellerId={}, name={}",
                product.getSellerId(),
                product.getName()
        );
        return productDao.addProduct(product);
    }


    public List<Product> getAllProducts() {
        logger.info("Service: Fetching all active products");
        return productDao.getAllActiveProducts();
    }


    public Product getProductById(int productId) {
        logger.info("Service: Fetching product by id={}", productId);
        return productDao.getProductById(productId);
    }
}
