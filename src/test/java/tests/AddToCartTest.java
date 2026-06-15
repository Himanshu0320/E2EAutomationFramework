package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void testAddItemToCart() {
        HomePage homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        ProductPage productPage = homePage.clickProduct();
        productPage.addToCart();
        CartPage cartPage = productPage.goToCart();
        Assert.assertEquals(cartPage.getItemName(), "Sauce Labs Backpack");
    }
}