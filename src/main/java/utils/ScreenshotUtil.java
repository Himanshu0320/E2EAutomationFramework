package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        
        String relativePath = "/screenshots/" + screenshotName + "_" + timestamp + ".png";
        String destinationPath = System.getProperty("user.dir") + relativePath;
        File destination = new File(destinationPath);
        
        try {
            FileHandler.copy(source, destination);
        } catch (IOException e) {
            System.err.println("Failed to capture execution artifact: " + e.getMessage());
        }
        
        // Returns historical workspace folder pointer for the Extent Report linkage
        return destinationPath;
    }
}