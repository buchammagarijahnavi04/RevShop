package org.example.service;

import org.example.dao.ProductDao;
import org.example.model.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductDao productDao;

    @InjectMocks
    private ProductService productService;

    @Test
    void testAddProduct_success() {
        Product product = new Product();
        product.setSellerId(1);
        product.setName("Test Product");
        product.setPrice(99.99);

        when(productDao.addProduct(product)).thenReturn(1);

        int result = productService.addProduct(product);

        assertEquals(1, result);
        verify(productDao).addProduct(product);
    }

    @Test
    void testAddProduct_failure() {
        Product product = new Product();
        product.setSellerId(1);
        product.setName("Test Product");

        when(productDao.addProduct(product)).thenReturn(-1);

        int result = productService.addProduct(product);

        assertEquals(-1, result);
        verify(productDao).addProduct(product);
    }

    @Test
    void testGetAllProducts_returnsProducts() {
        Product product1 = new Product();
        product1.setName("Product 1");
        Product product2 = new Product();
        product2.setName("Product 2");
        List<Product> products = Arrays.asList(product1, product2);

        when(productDao.getAllActiveProducts()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(productDao).getAllActiveProducts();
    }

    @Test
    void testGetAllProducts_emptyList() {
        when(productDao.getAllActiveProducts()).thenReturn(Collections.emptyList());

        List<Product> result = productService.getAllProducts();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productDao).getAllActiveProducts();
    }

    @Test
    void testGetProductById_found() {
        Product product = new Product();
        product.setProductId(1);
        product.setName("Test Product");

        when(productDao.getProductById(1)).thenReturn(product);

        Product result = productService.getProductById(1);

        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productDao).getProductById(1);
    }

    @Test
    void testGetProductById_notFound() {
        when(productDao.getProductById(999)).thenReturn(null);

        Product result = productService.getProductById(999);

        assertNull(result);
        verify(productDao).getProductById(999);
    }
}
