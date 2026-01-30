package org.example.dao;

import org.example.model.Buyer;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BuyerDaoTest {

    private static BuyerDao buyerDao;

    @BeforeAll
    static void setUp() {
        buyerDao = new BuyerDao();
    }

    @Test
    @Order(1)
    @DisplayName("Test BuyerDao instantiation")
    void testBuyerDaoInstantiation() {
        assertNotNull(buyerDao, "BuyerDao should be instantiated");
    }

    @Test
    @Order(2)
    @DisplayName("Test login with non-existent credentials")
    void testLogin_nonExistentCredentials() {
        Buyer result = buyerDao.login("nonexistent_xyz_999@test.com", "wrongpassword");
        assertNull(result, "Login with non-existent credentials should return null");
    }

    @Test
    @Order(3)
    @DisplayName("Test login with empty email")
    void testLogin_emptyEmail() {
        Buyer result = buyerDao.login("", "password");
        assertNull(result, "Login with empty email should return null");
    }

    @Test
    @Order(4)
    @DisplayName("Test login with empty password")
    void testLogin_emptyPassword() {
        Buyer result = buyerDao.login("test@test.com", "");
        assertNull(result, "Login with empty password should return null");
    }
}
