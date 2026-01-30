package org.example.dao;

import org.example.model.Seller;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SellerDaoTest {

    private static SellerDao sellerDao;

    @BeforeAll
    static void setUp() {
        sellerDao = new SellerDao();
    }

    @Test
    @Order(1)
    @DisplayName("Test SellerDao instantiation")
    void testSellerDaoInstantiation() {
        assertNotNull(sellerDao, "SellerDao should be instantiated");
    }

    @Test
    @Order(2)
    @DisplayName("Test login with non-existent credentials")
    void testLogin_nonExistentCredentials() {
        Seller result = sellerDao.login("nonexistent_seller_xyz_999@test.com", "wrongpassword");
        assertNull(result, "Login with non-existent credentials should return null");
    }

    @Test
    @Order(3)
    @DisplayName("Test login with empty email")
    void testLogin_emptyEmail() {
        Seller result = sellerDao.login("", "password");
        assertNull(result, "Login with empty email should return null");
    }

    @Test
    @Order(4)
    @DisplayName("Test login with empty password")
    void testLogin_emptyPassword() {
        Seller result = sellerDao.login("seller@test.com", "");
        assertNull(result, "Login with empty password should return null");
    }
}
