package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.Utils;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;
    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        prop = Utils.initProperties();
        String browserName = prop.getProperty("browser");
        driver = DriverFactory.initDriver(browserName);
        driver.get(prop.getProperty("url"));
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (DriverFactory.getDriver() != null) {
            DriverFactory.getDriver().quit();
        }
    }
}