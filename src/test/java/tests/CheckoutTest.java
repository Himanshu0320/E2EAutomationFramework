package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {

    // Internal DataProvider replaces the Excel file matrix
    @DataProvider(name = "getCheckoutData")
    public Object[][] getData() {
        return new Object[][] {
            { "John", "Doe", "12345" },
            { "Jane", "Smith", "90210" }
        };
    }

    @Test(dataProvider = "getCheckoutData")
    public void testEndToEndCheckout(String fName, String lName, String zipCode) {
        HomePage homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        ProductPage productPage = homePage.clickProduct();
        productPage.addToCart();
        CartPage cartPage = productPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        
        checkoutPage.fillInformation(fName, lName, zipCode);
        checkoutPage.finishCheckout();
        
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Thank you for your order!");
    }
}