package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By productTitle = By.xpath("//div[@class='inventory_item_name' and text()='Sauce Labs Backpack']");
    private final By pageHeader = By.className("title");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return getText(pageHeader);
    }

    public ProductPage clickProduct() {
        click(productTitle);
        return new ProductPage(driver);
    }
}