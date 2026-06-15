package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private final By addToCartBtn = By.id("add-to-cart");
    private final By cartContainer = By.id("shopping_cart_container");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        click(addToCartBtn);
    }

    public CartPage goToCart() {
        click(cartContainer);
        return new CartPage(driver);
    }
}