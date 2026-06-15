package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;

public class SearchTest extends BaseTest {

    @Test
    public void testNavigateToProduct() {
        HomePage homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        ProductPage productPage = homePage.clickProduct();
        Assert.assertNotNull(productPage);
    }
}