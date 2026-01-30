package org.example.dao;

import org.example.model.Product;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductDaoTest {

    private static ProductDao productDao;

    @BeforeAll
    static void setUp() {
        productDao = new ProductDao();
    }

    @Test
    @Order(1)
    @DisplayName("Test ProductDao instantiation")
    void testProductDaoInstantiation() {
        assertNotNull(productDao, "ProductDao should be instantiated");
    }

    @Test
    @Order(2)
    @DisplayName("Test get product by non-existent ID")
    void testGetProductById_notFound() {
        Product result = productDao.getProductById(999999);
        assertNull(result, "Non-existent product should return null");
    }

    @Test
    @Order(3)
    @DisplayName("Test get all active products returns list")
    void testGetAllActiveProducts_returnsList() {
        List<Product> products = productDao.getAllActiveProducts();
        assertNotNull(products, "Product list should not be null");
    }

    @Test
    @Order(4)
    @DisplayName("Test get products by non-existent category")
    void testGetProductsByCategory_notFound() {
        List<Product> products = productDao.getProductsByCategory(999999);
        assertNotNull(products, "Product list should not be null");
    }

    @Test
    @Order(5)
    @DisplayName("Test get products by non-existent seller")
    void testGetProductsBySeller_notFound() {
        List<Product> products = productDao.getProductsBySeller(999999);
        assertNotNull(products, "Product list should not be null");
    }

    @Test
    @Order(6)
    @DisplayName("Test delete non-existent product")
    void testDeleteProduct_notFound() {
        boolean result = productDao.deleteProduct(999999, 999999);
        assertFalse(result, "Deleting non-existent product should return false");
    }
}
