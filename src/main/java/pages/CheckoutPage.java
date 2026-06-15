package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By finishBtn = By.id("finish");
    private final By completionHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String fname, String lname, String zip) {
        sendKeys(firstName, fname);
        sendKeys(lastName, lname);
        sendKeys(postalCode, zip);
        click(continueBtn);
    }

    public void finishCheckout() {
        click(finishBtn);
    }

    public String getSuccessMessage() {
        return getText(completionHeader);
    }
}